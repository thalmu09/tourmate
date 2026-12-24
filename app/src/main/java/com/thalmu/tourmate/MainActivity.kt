package com.thalmu.tourmate

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.location.Location
import android.location.LocationManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF17233D)
private val Blue = Color(0xFF2457C5)
private val Muted = Color(0xFF65718A)
private val Page = Color(0xFFF5F7FC)
private val Green = Color(0xFF16845B)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                TourMateApp()
            }
        }
    }
}

@Composable
private fun TourMateApp() {
    val context = androidx.compose.ui.platform.LocalContext.current
    val preferences = remember {
        context.getSharedPreferences("tourmate_beta", Context.MODE_PRIVATE)
    }

    var name by remember { mutableStateOf(preferences.getString("name", "") ?: "") }
    var email by remember { mutableStateOf(preferences.getString("email", "") ?: "") }
    var groupName by remember { mutableStateOf(preferences.getString("groupName", "") ?: "") }
    var inviteCode by remember { mutableStateOf(preferences.getString("inviteCode", "") ?: "") }
    var sharing by remember { mutableStateOf(preferences.getBoolean("sharing", false)) }
    var locationSummary by remember {
        mutableStateOf(preferences.getString("locationSummary", "") ?: "")
    }
    var route by remember {
        mutableStateOf(if (name.isBlank()) "welcome" else if (groupName.isBlank()) "home" else "home")
    }
    var formName by remember { mutableStateOf("") }
    var formEmail by remember { mutableStateOf("") }
    var formCode by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }
    var infoMessage by remember { mutableStateOf("") }

    fun saveProfile(newName: String, newEmail: String) {
        name = newName.trim()
        email = newEmail.trim()
        preferences.edit()
            .putString("name", name)
            .putString("email", email)
            .apply()
        route = "home"
        errorMessage = ""
    }

    fun createGroup(newGroupName: String) {
        groupName = newGroupName.trim()
        inviteCode = (100000..999999).random().toString()
        preferences.edit()
            .putString("groupName", groupName)
            .putString("inviteCode", inviteCode)
            .putBoolean("sharing", false)
            .putString("locationSummary", "")
            .apply()
        sharing = false
        locationSummary = ""
        route = "group"
        errorMessage = ""
    }

    fun stopSharing() {
        sharing = false
        locationSummary = ""
        preferences.edit()
            .putBoolean("sharing", false)
            .putString("locationSummary", "")
            .apply()
        infoMessage = "Location sharing is off."
    }

    fun startLocalSharing() {
        val result = readLastKnownLocation(context)
        sharing = true
        locationSummary = result ?: "Permission granted. Waiting for a location fix."
        preferences.edit()
            .putBoolean("sharing", true)
            .putString("locationSummary", locationSummary)
            .apply()
        infoMessage = "Local sharing preview enabled. Nothing is sent to other devices yet."
    }

    val locationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val granted = permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
            permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        if (granted) {
            startLocalSharing()
        } else {
            infoMessage = "Location permission was not granted. You can still use the group demo."
        }
    }

    Surface(modifier = Modifier.fillMaxSize(), color = Page) {
        when (route) {
            "welcome" -> WelcomeScreen(
                onGetStarted = {
                    formName = ""
                    formEmail = ""
                    route = "register"
                },
                onSignIn = {
                    formName = name
                    formEmail = email
                    route = "signin"
                }
            )

            "register", "signin" -> AccountScreen(
                isRegister = route == "register",
                name = formName,
                email = formEmail,
                errorMessage = errorMessage,
                onNameChange = { formName = it },
                onEmailChange = { formEmail = it },
                onSubmit = {
                    if (formName.isBlank() || !formEmail.contains("@")) {
                        errorMessage = "Enter your name and a valid email address."
                    } else {
                        saveProfile(formName, formEmail)
                    }
                },
                onBack = {
                    errorMessage = ""
                    route = "welcome"
                }
            )

            "home" -> HomeScreen(
                name = name,
                groupName = groupName,
                inviteCode = inviteCode,
                onCreate = {
                    formName = ""
                    errorMessage = ""
                    route = "create"
                },
                onJoin = {
                    formCode = ""
                    errorMessage = ""
                    route = "join"
                },
                onOpenGroup = { route = "group" },
                onSignOut = {
                    preferences.edit().remove("name").remove("email").apply()
                    name = ""
                    email = ""
                    route = "welcome"
                }
            )

            "create" -> GroupNameScreen(
                title = "Create your group",
                description = "Give your trip a name. You will get a six-digit demo invite code.",
                value = formName,
                errorMessage = errorMessage,
                buttonLabel = "Create group",
                onValueChange = { formName = it },
                onSubmit = {
                    if (formName.trim().length < 3) {
                        errorMessage = "Group name must contain at least 3 characters."
                    } else {
                        createGroup(formName)
                    }
                },
                onBack = { route = "home" }
            )

            "join" -> JoinGroupScreen(
                code = formCode,
                errorMessage = errorMessage,
                onCodeChange = { formCode = it.filter(Char::isDigit).take(6) },
                onJoin = {
                    if (formCode.length != 6) {
                        errorMessage = "Enter a six-digit invite code."
                    } else if (formCode == inviteCode && groupName.isNotBlank()) {
                        route = "group"
                        errorMessage = ""
                    } else {
                        errorMessage = "This demo can only join a group created on this device. Shared invites need the online service."
                    }
                },
                onBack = { route = "home" }
            )

            "group" -> GroupScreen(
                name = name,
                groupName = groupName,
                inviteCode = inviteCode,
                sharing = sharing,
                locationSummary = locationSummary,
                infoMessage = infoMessage,
                onToggleSharing = {
                    if (sharing) {
                        stopSharing()
                    } else {
                        val fineGranted = context.checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED
                        val coarseGranted = context.checkSelfPermission(Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED
                        if (fineGranted || coarseGranted) {
                            startLocalSharing()
                        } else {
                            locationPermissionLauncher.launch(
                                arrayOf(
                                    Manifest.permission.ACCESS_FINE_LOCATION,
                                    Manifest.permission.ACCESS_COARSE_LOCATION
                                )
                            )
                        }
                    }
                },
                onBack = { route = "home" },
                onLeave = {
                    stopSharing()
                    groupName = ""
                    inviteCode = ""
                    preferences.edit()
                        .remove("groupName")
                        .remove("inviteCode")
                        .putBoolean("sharing", false)
                        .apply()
                    route = "home"
                }
            )

            else -> WelcomeScreen(
                onGetStarted = { route = "register" },
                onSignIn = { route = "signin" }
            )
        }
    }
}

@Composable
private fun WelcomeScreen(onGetStarted: () -> Unit, onSignIn: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFFE7EFFF), Page, Color.White)
                )
            )
            .padding(28.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            BrandMark()
            Spacer(Modifier.height(34.dp))
            Text(
                "Travel together.\nStay connected.",
                color = Navy,
                fontSize = 34.sp,
                lineHeight = 42.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(14.dp))
            Text(
                "Your group, your journey, all in one place.",
                color = Muted,
                fontSize = 16.sp,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(38.dp))
            PrimaryButton("Get started", onGetStarted)
            Spacer(Modifier.height(10.dp))
            TextButton(onClick = onSignIn) {
                Text("I already have a profile", color = Blue)
            }
            Spacer(Modifier.height(30.dp))
            BetaNotice()
        }
    }
}

@Composable
private fun BrandMark() {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .background(Blue, RoundedCornerShape(14.dp))
                .padding(horizontal = 13.dp, vertical = 9.dp)
        ) {
            Text("T", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.ExtraBold)
        }
        Spacer(Modifier.width(10.dp))
        Text("TOURMATE", color = Blue, fontSize = 17.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 2.sp)
    }
}

@Composable
private fun AccountScreen(
    isRegister: Boolean,
    name: String,
    email: String,
    errorMessage: String,
    onNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onSubmit: () -> Unit,
    onBack: () -> Unit
) {
    PageColumn {
        TextButton(onClick = onBack) { Text("← Back", color = Blue) }
        Spacer(Modifier.height(20.dp))
        Text(if (isRegister) "Create your profile" else "Welcome back", color = Navy, fontSize = 29.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text("This beta uses a local demo profile. Online account sign-in will be added with Firebase.", color = Muted)
        Spacer(Modifier.height(26.dp))
        OutlinedTextField(
            value = name,
            onValueChange = onNameChange,
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Your name") },
            singleLine = true
        )
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(
            value = email,
            onValueChange = onEmailChange,
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Email address") },
            singleLine = true
        )
        if (errorMessage.isNotBlank()) {
            Spacer(Modifier.height(10.dp))
            ErrorText(errorMessage)
        }
        Spacer(Modifier.height(24.dp))
        PrimaryButton(if (isRegister) "Create local profile" else "Continue", onSubmit)
        Spacer(Modifier.height(12.dp))
        BetaNotice()
    }
}

@Composable
private fun HomeScreen(
    name: String,
    groupName: String,
    inviteCode: String,
    onCreate: () -> Unit,
    onJoin: () -> Unit,
    onOpenGroup: () -> Unit,
    onSignOut: () -> Unit
) {
    PageColumn {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BrandMark()
            TextButton(onClick = onSignOut) { Text("Sign out", color = Muted) }
        }
        Spacer(Modifier.height(28.dp))
        Text("Hello, ${name.ifBlank { "traveller" }}!", color = Navy, fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(6.dp))
        Text("Ready for your next adventure?", color = Muted)
        Spacer(Modifier.height(24.dp))
        if (groupName.isNotBlank()) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(22.dp)
            ) {
                Column(Modifier.padding(20.dp)) {
                    Text("YOUR CURRENT TRIP", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                    Spacer(Modifier.height(8.dp))
                    Text(groupName, color = Navy, fontSize = 21.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(6.dp))
                    Text("Invite code: $inviteCode", color = Blue, fontWeight = FontWeight.SemiBold)
                    Spacer(Modifier.height(14.dp))
                    PrimaryButton("Open trip", onOpenGroup)
                }
            }
        } else {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE8EFFF)),
                shape = RoundedCornerShape(22.dp)
            ) {
                Column(Modifier.padding(20.dp)) {
                    Text("Your next adventure starts here", color = Navy, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    Text("Create a trip group or enter an invite code to continue.", color = Muted)
                }
            }
        }
        Spacer(Modifier.height(22.dp))
        PrimaryButton("＋  Create a trip group", onCreate)
        Spacer(Modifier.height(10.dp))
        OutlinedButton(
            onClick = onJoin,
            modifier = Modifier.fillMaxWidth().height(52.dp),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text("Join with invite code", color = Blue, fontWeight = FontWeight.SemiBold)
        }
        Spacer(Modifier.height(24.dp))
        BetaNotice()
    }
}

@Composable
private fun GroupNameScreen(
    title: String,
    description: String,
    value: String,
    errorMessage: String,
    buttonLabel: String,
    onValueChange: (String) -> Unit,
    onSubmit: () -> Unit,
    onBack: () -> Unit
) {
    PageColumn {
        TextButton(onClick = onBack) { Text("← Back", color = Blue) }
        Spacer(Modifier.height(20.dp))
        Text(title, color = Navy, fontSize = 29.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text(description, color = Muted)
        Spacer(Modifier.height(26.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Trip name") },
            placeholder = { Text("e.g. Pokhara Weekend") },
            singleLine = true
        )
        if (errorMessage.isNotBlank()) {
            Spacer(Modifier.height(10.dp))
            ErrorText(errorMessage)
        }
        Spacer(Modifier.height(24.dp))
        PrimaryButton(buttonLabel, onSubmit)
        Spacer(Modifier.height(20.dp))
        BetaNotice()
    }
}

@Composable
private fun JoinGroupScreen(
    code: String,
    errorMessage: String,
    onCodeChange: (String) -> Unit,
    onJoin: () -> Unit,
    onBack: () -> Unit
) {
    PageColumn {
        TextButton(onClick = onBack) { Text("← Back", color = Blue) }
        Spacer(Modifier.height(20.dp))
        Text("Join a trip", color = Navy, fontSize = 29.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text("Enter the six-digit invite code shared by your trip organiser.", color = Muted)
        Spacer(Modifier.height(26.dp))
        OutlinedTextField(
            value = code,
            onValueChange = onCodeChange,
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Invite code") },
            placeholder = { Text("123456") },
            singleLine = true
        )
        if (errorMessage.isNotBlank()) {
            Spacer(Modifier.height(10.dp))
            ErrorText(errorMessage)
        }
        Spacer(Modifier.height(24.dp))
        PrimaryButton("Join trip", onJoin)
        Spacer(Modifier.height(20.dp))
        BetaNotice()
    }
}

@Composable
private fun GroupScreen(
    name: String,
    groupName: String,
    inviteCode: String,
    sharing: Boolean,
    locationSummary: String,
    infoMessage: String,
    onToggleSharing: () -> Unit,
    onBack: () -> Unit,
    onLeave: () -> Unit
) {
    PageColumn {
        TextButton(onClick = onBack) { Text("← Dashboard", color = Blue) }
        Spacer(Modifier.height(14.dp))
        Text(groupName, color = Navy, fontSize = 29.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(6.dp))
        Text("Your trip space", color = Muted)
        Spacer(Modifier.height(20.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(20.dp)
        ) {
            Column(Modifier.padding(20.dp)) {
                Text("INVITE CODE", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                Spacer(Modifier.height(8.dp))
                Text(inviteCode, color = Blue, fontSize = 30.sp, fontWeight = FontWeight.Bold, letterSpacing = 4.sp)
                Spacer(Modifier.height(6.dp))
                Text("Share this code with your group. Online joining is not enabled in this preview.", color = Muted, fontSize = 13.sp)
            }
        }
        Spacer(Modifier.height(16.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(20.dp)
        ) {
            Column(Modifier.padding(20.dp)) {
                Text("GROUP MEMBERS", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                Spacer(Modifier.height(12.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier.background(Color(0xFFE8EFFF), CircleShape).padding(12.dp)
                    ) {
                        Text(name.take(1).uppercase().ifBlank { "T" }, color = Blue, fontWeight = FontWeight.Bold)
                    }
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text(name, color = Navy, fontWeight = FontWeight.SemiBold)
                        Text("You · Trip owner", color = Muted, fontSize = 12.sp)
                    }
                    Spacer(Modifier.weight(1f))
                    Text("1 member", color = Muted, fontSize = 12.sp)
                }
            }
        }
        Spacer(Modifier.height(16.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(20.dp)
        ) {
            Column(Modifier.padding(20.dp)) {
                Text("LOCATION SHARING", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                Spacer(Modifier.height(8.dp))
                Text(if (sharing) "Sharing preview is on" else "Your location is private", color = Navy, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(6.dp))
                Text(
                    if (sharing) locationSummary else "Location access is off until you choose to enable it.",
                    color = Muted,
                    fontSize = 13.sp
                )
                Spacer(Modifier.height(16.dp))
                Button(
                    onClick = onToggleSharing,
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = if (sharing) Color(0xFFB93D48) else Blue)
                ) {
                    Text(if (sharing) "Stop sharing" else "Enable location preview")
                }
                if (infoMessage.isNotBlank()) {
                    Spacer(Modifier.height(10.dp))
                    Text(infoMessage, color = Muted, fontSize = 12.sp)
                }
            }
        }
        Spacer(Modifier.height(16.dp))
        Text(
            "This beta reads the phone's last known location after permission is granted. It does not continuously track or transmit your location.",
            color = Muted,
            fontSize = 12.sp,
            lineHeight = 18.sp
        )
        Spacer(Modifier.height(20.dp))
        OutlinedButton(
            onClick = onLeave,
            modifier = Modifier.fillMaxWidth().height(50.dp),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text("Leave this trip", color = Color(0xFFB93D48))
        }
        Spacer(Modifier.height(16.dp))
        BetaNotice()
    }
}

@Composable
private fun PageColumn(content: @Composable () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 22.dp),
        verticalArrangement = Arrangement.Top
    ) {
        content()
    }
}

@Composable
private fun PrimaryButton(label: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().height(54.dp),
        shape = RoundedCornerShape(15.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Blue)
    ) {
        Text(label, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun BetaNotice() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF4DC)),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(Modifier.padding(14.dp)) {
            Text("BETA PREVIEW", color = Color(0xFF8A5A08), fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
            Spacer(Modifier.height(4.dp))
            Text(
                "Demo data stays on this phone. Firebase sync, shared group members and live maps are not connected yet.",
                color = Color(0xFF795B2B),
                fontSize = 12.sp,
                lineHeight = 17.sp
            )
        }
    }
}

@Composable
private fun ErrorText(message: String) {
    Text(message, color = Color(0xFFB3261E), fontSize = 13.sp)
}

private fun readLastKnownLocation(context: Context): String? {
    val fineGranted = context.checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED
    val coarseGranted = context.checkSelfPermission(Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED
    if (!fineGranted && !coarseGranted) return null

    return try {
        val manager = context.getSystemService(Context.LOCATION_SERVICE) as LocationManager
        val providers = manager.getProviders(true)
        val location: Location? = providers
            .mapNotNull { provider ->
                try {
                    manager.getLastKnownLocation(provider)
                } catch (_: SecurityException) {
                    null
                }
            }
            .maxByOrNull { it.time }

        location?.let {
            "Last known fix: %.5f, %.5f".format(it.latitude, it.longitude)
        }
    } catch (_: Exception) {
        null
    }
}

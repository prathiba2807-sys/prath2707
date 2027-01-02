package com.example.heritageguardai.ui.screens.auth

import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoFixHigh
import androidx.compose.material.icons.rounded.CenterFocusStrong
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.ViewInAr
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.heritageguardai.R
import com.example.heritageguardai.ui.components.EyebrowLabel
import com.example.heritageguardai.ui.components.HeritageCard
import com.example.heritageguardai.ui.components.HeritageTopBar
import com.example.heritageguardai.ui.components.HgPrimaryButton
import com.example.heritageguardai.ui.components.LiveMonumentBackground
import com.example.heritageguardai.ui.theme.HgStableDot
import com.example.heritageguardai.ui.components.HgSecondaryButton
import com.example.heritageguardai.ui.components.HgTextField
import com.example.heritageguardai.ui.theme.HgAlertDot
import com.example.heritageguardai.ui.theme.HgBorder
import com.example.heritageguardai.ui.theme.HgBronze
import com.example.heritageguardai.ui.theme.HgGold
import com.example.heritageguardai.ui.theme.HgInk
import com.example.heritageguardai.ui.theme.HgSandBackdrop
import com.example.heritageguardai.ui.theme.HgSlate
import com.example.heritageguardai.ui.theme.HgStableBg
import com.example.heritageguardai.ui.theme.HgStableText
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    onFinished: () -> Unit
) {
    var startMottoFade by remember { mutableStateOf(false) }

    val scaleAnim by animateFloatAsState(
        targetValue = 1f,
        animationSpec = tween(durationMillis = 1500, easing = androidx.compose.animation.core.FastOutSlowInEasing),
        label = "logoScale"
    )

    val alphaAnim by animateFloatAsState(
        targetValue = 1f,
        animationSpec = tween(durationMillis = 1500, easing = LinearEasing),
        label = "logoAlpha"
    )

    val mottoAlpha by animateFloatAsState(
        targetValue = if (startMottoFade) 1f else 0f,
        animationSpec = tween(durationMillis = 1000, easing = LinearEasing),
        label = "mottoAlpha"
    )

    LaunchedEffect(Unit) {
        // Step 1: Logo scale-in & display for 1.5s
        delay(1500)
        // Step 2 & 3: Fade in motto, keep visible for 5 seconds
        startMottoFade = true
        delay(5000)
        // Step 4: Finish / navigate
        onFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0B1426))
            .clickable(onClick = onFinished),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(horizontal = 24.dp)
        ) {
            // App Logo Emblem (without text)
            Box(
                modifier = Modifier
                    .size(110.dp)
                    .graphicsLayer(scaleX = scaleAnim, scaleY = scaleAnim, alpha = alphaAnim),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_heritage_logo),
                    contentDescription = "HeritageGuard AI Logo",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.fillMaxSize()
                )
            }
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "Preserving the Past, Predicting the Future",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Medium,
                    letterSpacing = 0.5.sp
                ),
                color = Color(0xFFF6F1E4),
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .graphicsLayer(alpha = mottoAlpha)
            )
        }
    }
}

@Composable
fun OnboardingSlideScreen(
    stepIndex: Int, // 0, 1, 2
    topTitle: String,
    eyebrow: String,
    headline: String,
    description: String,
    buttonLabel: String,
    icon: ImageVector,
    imageRes: Int,
    isolatedImage: Boolean = false,
    showCrackOverlay: Boolean = false,
    onBack: (() -> Unit)?,
    onSkip: () -> Unit,
    onContinue: () -> Unit
) {
    LiveMonumentBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Transparent)
        ) {
            HeritageTopBar(
                title = topTitle,
                onBack = onBack,
                trailingIcon = null
            )
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp)
            ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                EyebrowLabel(eyebrow)
                Text(
                    text = "Skip",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = HgBronze,
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .clickable(onClick = onSkip)
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(310.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(if (isolatedImage) HgSandBackdrop else HgInk)
                    .border(1.dp, HgBorder, RoundedCornerShape(18.dp))
            ) {
                Image(
                    painter = painterResource(id = imageRes),
                    contentDescription = headline,
                    contentScale = if (isolatedImage) ContentScale.Fit else ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(if (isolatedImage) 12.dp else 0.dp)
                )
                if (showCrackOverlay) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val crack = Path().apply {
                            moveTo(size.width * 0.49f, size.height * 0.24f)
                            lineTo(size.width * 0.47f, size.height * 0.34f)
                            lineTo(size.width * 0.51f, size.height * 0.42f)
                            lineTo(size.width * 0.49f, size.height * 0.52f)
                        }
                        drawPath(
                            path = crack,
                            color = HgAlertDot,
                            style = Stroke(width = 2.5.dp.toPx(), cap = StrokeCap.Round)
                        )
                        drawCircle(
                            color = HgAlertDot.copy(alpha = 0.25f),
                            radius = 22.dp.toPx(),
                            center = Offset(size.width * 0.49f, size.height * 0.38f)
                        )
                        drawCircle(
                            color = HgAlertDot,
                            radius = 4.dp.toPx(),
                            center = Offset(size.width * 0.49f, size.height * 0.38f)
                        )
                    }
                }
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(14.dp)
                        .size(42.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(HgGold),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = HgInk,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(22.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OnboardingDots(activeIndex = stepIndex, total = 3)
                Text(
                    text = "0${stepIndex + 1} / 03",
                    style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.8.sp),
                    color = HgSlate
                )
            }
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = headline,
                style = MaterialTheme.typography.displaySmall,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = description,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(28.dp))
            HgPrimaryButton(
                text = buttonLabel,
                icon = Icons.AutoMirrored.Rounded.ArrowForward,
                onClick = onContinue
            )
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
}

@Composable
fun OnboardingDots(activeIndex: Int, total: Int) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(total) { index ->
            val widthFraction by animateFloatAsState(
                targetValue = if (index == activeIndex) 22f else 6f,
                label = "dotWidth"
            )
            Box(
                modifier = Modifier
                    .height(6.dp)
                    .width(widthFraction.dp)
                    .clip(CircleShape)
                    .background(if (index == activeIndex) HgGold else HgBorder)
            )
        }
    }
}

@Composable
fun AuthBanner(icon: ImageVector) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(155.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(HgInk)
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_sculpture_relief),
            contentDescription = "Heritage relief",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Box(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(12.dp)
                .size(38.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(HgGold),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = HgInk,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
fun LoginScreen(
    onBack: () -> Unit,
    onSignInSuccess: () -> Unit,
    onCreateAccount: () -> Unit,
    onForgotPassword: () -> Unit
) {
    var email by remember { mutableStateOf("ananya.rao@example.com") }
    var password by remember { mutableStateOf("SecurePass123!") }
    var showPassword by remember { mutableStateOf(false) }
    var selectedRole by remember { mutableStateOf("Conservator") }
    var authMethod by remember { mutableStateOf(0) } // 0: Email, 1: Phone OTP, 2: Google, 3: Biometric
    var otpDigits by remember { mutableStateOf(listOf("4", "8", "2", "9", "1", "5")) }
    var isSuccess by remember { mutableStateOf(false) }

    // Gold dust animation state
    val infiniteTransition = rememberInfiniteTransition(label = "goldDust")
    val dustAnim by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1000f,
        animationSpec = infiniteRepeatable(
            animation = tween(12000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "dust"
    )

    // Password strength check
    val passwordStrength = remember(password) {
        when {
            password.length < 6 -> 0.2f
            password.any { it.isDigit() } && password.any { it.isUpperCase() } && password.length >= 8 -> 1f
            else -> 0.6f
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Full-screen temple image background with slow zoom / parallax & gold dust particles
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = R.drawable.img_thanjavur_temple),
                contentDescription = "Temple background",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Black.copy(alpha = 0.5f),
                                Color.Black.copy(alpha = 0.82f)
                            )
                        )
                    )
            )
            // Floating Gold Dust Particles
            Canvas(modifier = Modifier.fillMaxSize()) {
                val random = kotlin.random.Random(42)
                repeat(35) { i ->
                    val x = (random.nextFloat() * size.width + dustAnim * (i % 3 + 1) * 0.2f) % size.width
                    val y = (random.nextFloat() * size.height - dustAnim * (i % 2 + 1) * 0.5f + size.height) % size.height
                    val radius = (1.5f + (i % 3)) * 1.2.dp.toPx()
                    drawCircle(
                        color = HgGold.copy(alpha = 0.6f + (i % 4) * 0.1f),
                        radius = radius,
                        center = Offset(x, y)
                    )
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Top Bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(Color.Black.copy(alpha = 0.4f))
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = "Back",
                        tint = Color.White
                    )
                }
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = HgGold.copy(alpha = 0.2f),
                    border = BorderStroke(1.dp, HgGold.copy(alpha = 0.5f))
                ) {
                    Text(
                        text = "DEMO MODE · Firebase Auth Ready",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = HgGold,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            // Glass Login Card sliding up
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(16.dp, RoundedCornerShape(28.dp)),
                shape = RoundedCornerShape(28.dp),
                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.88f),
                border = BorderStroke(1.dp, HgGold.copy(alpha = 0.35f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp)
                ) {
                    // Animated Shield Logo
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(HgGold),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Shield,
                                contentDescription = null,
                                tint = HgInk,
                                modifier = Modifier.size(26.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        Column {
                            EyebrowLabel("HERITAGEGUARD AI")
                            Text(
                                text = "Secure Workspace Access",
                                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Role Picker: Conservator, Site Officer, Researcher
                    Text(
                        text = "Select Operational Role",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = HgBronze
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf("Conservator", "Site Officer", "Researcher").forEach { role ->
                            val isSelected = selectedRole == role
                            Surface(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable { selectedRole = role },
                                color = if (isSelected) HgGold else MaterialTheme.colorScheme.surfaceVariant,
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, if (isSelected) HgGold else HgBorder)
                            ) {
                                Text(
                                    text = role,
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = if (isSelected) HgInk else MaterialTheme.colorScheme.onSurfaceVariant,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.padding(vertical = 10.dp, horizontal = 4.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Auth Method Tabs: Email, Phone OTP, Google, Biometric
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        listOf("Email", "OTP", "Google", "Biometric").forEachIndexed { index, title ->
                            val isSelected = authMethod == index
                            TextButton(
                                onClick = { authMethod = index },
                                colors = ButtonDefaults.textButtonColors(
                                    contentColor = if (isSelected) HgGold else HgSlate
                                )
                            ) {
                                Text(
                                    text = title,
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                    )
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Dynamic Auth Content based on method
                    when (authMethod) {
                        0 -> {
                            OutlinedTextField(
                                value = email,
                                onValueChange = { email = it },
                                label = { Text("Email Address") },
                                placeholder = { Text("you@example.com") },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(14.dp),
                                singleLine = true
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            OutlinedTextField(
                                value = password,
                                onValueChange = { password = it },
                                label = { Text("Password") },
                                placeholder = { Text("Enter password") },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(14.dp),
                                singleLine = true,
                                visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
                                trailingIcon = {
                                    IconButton(onClick = { showPassword = !showPassword }) {
                                        Icon(
                                            imageVector = if (showPassword) Icons.Rounded.VisibilityOff else Icons.Rounded.Visibility,
                                            contentDescription = "Toggle password",
                                            tint = HgSlate
                                        )
                                    }
                                }
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            LinearProgressIndicator(
                                progress = { passwordStrength },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(6.dp)
                                    .clip(RoundedCornerShape(3.dp)),
                                color = if (passwordStrength > 0.8f) HgStableDot else HgGold,
                                trackColor = MaterialTheme.colorScheme.surfaceVariant
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = if (passwordStrength > 0.8f) "Strong password" else "Password strength: Moderate",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (passwordStrength > 0.8f) HgStableText else HgSlate
                            )
                        }
                        1 -> {
                            Text(
                                text = "Enter 6-Digit Verification Code sent to registered phone",
                                style = MaterialTheme.typography.bodySmall,
                                color = HgSlate
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                otpDigits.forEachIndexed { idx, digit ->
                                    Surface(
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(52.dp),
                                        shape = RoundedCornerShape(12.dp),
                                        color = MaterialTheme.colorScheme.surfaceVariant,
                                        border = BorderStroke(1.5.dp, HgGold)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(
                                                text = digit,
                                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                        }
                                    }
                                }
                            }
                        }
                        2 -> {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(100.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                OutlinedButton(
                                    onClick = { isSuccess = true; onSignInSuccess() },
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(14.dp),
                                    colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.onSurface)
                                ) {
                                    Icon(imageVector = Icons.Rounded.Shield, contentDescription = null, tint = HgGold)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("Continue with Google (Credential Manager)")
                                }
                            }
                        }
                        3 -> {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 12.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(64.dp)
                                        .clip(CircleShape)
                                        .background(HgGold.copy(alpha = 0.2f))
                                        .clickable { isSuccess = true; onSignInSuccess() },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.CenterFocusStrong,
                                        contentDescription = "Biometric",
                                        tint = HgGold,
                                        modifier = Modifier.size(36.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    text = "Tap to authenticate with Fingerprint / Face ID",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = HgSlate
                                )
                            }
                        }
                    }

                    if (authMethod != 2 && authMethod != 3) {
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(
                            onClick = {
                                isSuccess = true
                                onSignInSuccess()
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (isSuccess) HgStableDot else HgGold
                            )
                        ) {
                            if (isSuccess) {
                                Icon(imageVector = Icons.Rounded.CheckCircle, contentDescription = null, tint = Color.White)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Success! Authenticated as $selectedRole", color = Color.White)
                            } else {
                                Text("Sign In as $selectedRole", color = HgInk, fontWeight = FontWeight.Bold)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TextButton(onClick = onCreateAccount) {
                            Text("Create account", color = HgBronze, style = MaterialTheme.typography.labelMedium)
                        }
                        TextButton(onClick = { onSignInSuccess() }) {
                            Text("Continue as guest", color = HgSlate, style = MaterialTheme.typography.labelMedium)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun RegisterScreen(
    onBack: () -> Unit,
    onRegistered: () -> Unit,
    onSignInClick: () -> Unit
) {
    var fullName by remember { mutableStateOf("Ananya Rao") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(title = "Create an account", onBack = onBack, trailingIcon = null)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
        ) {
            Spacer(modifier = Modifier.height(6.dp))
            AuthBanner(icon = Icons.Rounded.CenterFocusStrong)
            Spacer(modifier = Modifier.height(20.dp))
            EyebrowLabel("HERITAGEGUARD AI")
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Create an account",
                style = MaterialTheme.typography.displaySmall,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Join the digital monument preservation workspace.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(18.dp))
            HgTextField(
                value = fullName,
                onValueChange = { fullName = it },
                label = "Full name",
                placeholder = "Ananya Rao"
            )
            Spacer(modifier = Modifier.height(12.dp))
            HgTextField(
                value = email,
                onValueChange = { email = it },
                label = "Email address",
                placeholder = "you@example.com"
            )
            Spacer(modifier = Modifier.height(12.dp))
            HgTextField(
                value = password,
                onValueChange = { password = it },
                label = "Password",
                placeholder = "Create a password",
                visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
                trailingIcon = {
                    IconButton(onClick = { showPassword = !showPassword }) {
                        Icon(
                            imageVector = if (showPassword) Icons.Rounded.VisibilityOff else Icons.Rounded.Visibility,
                            contentDescription = "Toggle password",
                            tint = HgSlate
                        )
                    }
                }
            )
            Spacer(modifier = Modifier.height(18.dp))
            HgPrimaryButton(text = "Create account", onClick = onRegistered)
            Spacer(modifier = Modifier.height(10.dp))
            HgSecondaryButton(text = "Back to sign in", onClick = onSignInClick)
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = "Prototype preview · No account data is stored remotely.",
                style = MaterialTheme.typography.bodySmall,
                color = HgSlate,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun ForgotPasswordScreen(
    onBack: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var sent by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(title = "Reset password", onBack = onBack, trailingIcon = null)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
        ) {
            Spacer(modifier = Modifier.height(6.dp))
            AuthBanner(icon = Icons.Rounded.AutoFixHigh)
            Spacer(modifier = Modifier.height(20.dp))
            EyebrowLabel("HERITAGEGUARD AI")
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Reset password",
                style = MaterialTheme.typography.displaySmall,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Enter your email to preview the recovery flow.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(20.dp))
            HgTextField(
                value = email,
                onValueChange = { email = it },
                label = "Email address",
                placeholder = "you@example.com"
            )
            Spacer(modifier = Modifier.height(18.dp))
            HgPrimaryButton(
                text = if (sent) "Recovery preview sent" else "Preview recovery",
                onClick = { sent = true }
            )
            if (sent) {
                Spacer(modifier = Modifier.height(14.dp))
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = HgStableBg,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            tint = HgStableText,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Preview complete: no email was actually sent in this offline frontend demo.",
                            style = MaterialTheme.typography.bodySmall,
                            color = HgStableText
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            HgSecondaryButton(text = "Back to sign in", onClick = onBack)
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

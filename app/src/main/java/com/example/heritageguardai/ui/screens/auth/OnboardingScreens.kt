package com.example.heritageguardai.ui.screens.auth

import androidx.compose.animation.core.animateFloatAsState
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
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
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
    LaunchedEffect(Unit) {
        delay(2200)
        onFinished()
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .clickable(onClick = onFinished)
            .padding(horizontal = 24.dp, vertical = 36.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(modifier = Modifier.weight(0.8f))
        Box(
            modifier = Modifier
                .size(58.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(HgGold),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Rounded.Shield,
                contentDescription = "HeritageGuard AI",
                tint = HgInk,
                modifier = Modifier.size(30.dp)
            )
        }
        Spacer(modifier = Modifier.height(18.dp))
        Text(
            text = "HERITAGEGUARD AI",
            style = MaterialTheme.typography.headlineMedium.copy(
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 1.6.sp
            ),
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "Preserving the Past · Protecting the Future",
            style = MaterialTheme.typography.bodySmall,
            color = HgSlate,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(28.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(HgSandBackdrop)
                .border(1.dp, HgBorder, RoundedCornerShape(20.dp)),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_sculpture_isolated),
                contentDescription = "Temple Guardian sandstone sculpture",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        }
        Spacer(modifier = Modifier.height(26.dp))
        OnboardingDots(activeIndex = 0, total = 3)
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = "Tap anywhere to continue",
            style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.6.sp),
            color = HgSlate
        )
        Spacer(modifier = Modifier.weight(1f))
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
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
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
    var password by remember { mutableStateOf("••••••••") }
    var showPassword by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(title = "Sign in", onBack = onBack, trailingIcon = null)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
        ) {
            Spacer(modifier = Modifier.height(6.dp))
            AuthBanner(icon = Icons.Rounded.Shield)
            Spacer(modifier = Modifier.height(20.dp))
            EyebrowLabel("HERITAGEGUARD AI")
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Welcome back",
                style = MaterialTheme.typography.displaySmall,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Preserving the Past · Protecting the Future",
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
            Spacer(modifier = Modifier.height(14.dp))
            HgTextField(
                value = password,
                onValueChange = { password = it },
                label = "Password",
                placeholder = "Enter password",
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
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                Text(
                    text = "Forgot password?",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = HgBronze,
                    modifier = Modifier
                        .clickable(onClick = onForgotPassword)
                        .padding(vertical = 4.dp)
                )
            }
            Spacer(modifier = Modifier.height(14.dp))
            HgPrimaryButton(text = "Sign in", onClick = onSignInSuccess)
            Spacer(modifier = Modifier.height(10.dp))
            HgSecondaryButton(text = "Create an account", onClick = onCreateAccount)
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = "Prototype preview · No account data is sent.",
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

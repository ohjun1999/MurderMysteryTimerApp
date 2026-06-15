package com.example.murdermysterytimerapp.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.example.murdermysterytimerapp.R

// ── Font family ───────────────────────────────────────────────────────────
val SpoqaHanSansNeo = FontFamily(
    Font(R.font.neo_regular, FontWeight.Normal),
    Font(R.font.neo_medium,  FontWeight.Medium),
    Font(R.font.neo_bold,    FontWeight.Bold)
)

// ── TRPTypography ─────────────────────────────────────────────────────────
object TRPTypography {
    // Headline 1 · 32sp / 38sp / -0.024em
    val Headline1Bold    = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Bold,   fontSize = 32.sp, lineHeight = 38.sp, letterSpacing = (-0.024).em)
    val Headline1Medium  = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Medium, fontSize = 32.sp, lineHeight = 38.sp, letterSpacing = (-0.024).em)
    val Headline1Regular = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Normal, fontSize = 32.sp, lineHeight = 38.sp, letterSpacing = (-0.024).em)

    // Headline 2 · 28sp / 36sp / -0.022em
    val Headline2Bold    = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Bold,   fontSize = 28.sp, lineHeight = 36.sp, letterSpacing = (-0.022).em)
    val Headline2Medium  = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Medium, fontSize = 28.sp, lineHeight = 36.sp, letterSpacing = (-0.022).em)
    val Headline2Regular = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Normal, fontSize = 28.sp, lineHeight = 36.sp, letterSpacing = (-0.022).em)

    // Headline 3 · 24sp / 34sp / -0.020em
    val Headline3Bold    = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Bold,   fontSize = 24.sp, lineHeight = 34.sp, letterSpacing = (-0.020).em)
    val Headline3Medium  = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Medium, fontSize = 24.sp, lineHeight = 34.sp, letterSpacing = (-0.020).em)
    val Headline3Regular = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Normal, fontSize = 24.sp, lineHeight = 34.sp, letterSpacing = (-0.020).em)

    // Title 1 · 20sp / 28sp / -0.020em
    val Title1Bold    = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Bold,   fontSize = 20.sp, lineHeight = 28.sp, letterSpacing = (-0.020).em)
    val Title1Medium  = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Medium, fontSize = 20.sp, lineHeight = 28.sp, letterSpacing = (-0.020).em)
    val Title1Regular = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Normal, fontSize = 20.sp, lineHeight = 28.sp, letterSpacing = (-0.020).em)

    // Title 2 · 18sp / 26sp / -0.018em
    val Title2Bold    = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Bold,   fontSize = 18.sp, lineHeight = 26.sp, letterSpacing = (-0.018).em)
    val Title2Medium  = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Medium, fontSize = 18.sp, lineHeight = 26.sp, letterSpacing = (-0.018).em)
    val Title2Regular = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Normal, fontSize = 18.sp, lineHeight = 26.sp, letterSpacing = (-0.018).em)

    // Body 1 Normal · 16sp / 24sp / -0.016em
    val Body1NormalBold    = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Bold,   fontSize = 16.sp, lineHeight = 24.sp, letterSpacing = (-0.016).em)
    val Body1NormalMedium  = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Medium, fontSize = 16.sp, lineHeight = 24.sp, letterSpacing = (-0.016).em)
    val Body1NormalRegular = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Normal, fontSize = 16.sp, lineHeight = 24.sp, letterSpacing = (-0.016).em)

    // Body 1 Reading · 16sp / 28sp / -0.010em
    val Body1ReadingBold    = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Bold,   fontSize = 16.sp, lineHeight = 28.sp, letterSpacing = (-0.010).em)
    val Body1ReadingMedium  = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Medium, fontSize = 16.sp, lineHeight = 28.sp, letterSpacing = (-0.010).em)
    val Body1ReadingRegular = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Normal, fontSize = 16.sp, lineHeight = 28.sp, letterSpacing = (-0.010).em)

    // Body 2 Normal · 15sp / 22sp / -0.006em
    val Body2NormalBold    = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Bold,   fontSize = 15.sp, lineHeight = 22.sp, letterSpacing = (-0.006).em)
    val Body2NormalMedium  = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Medium, fontSize = 15.sp, lineHeight = 22.sp, letterSpacing = (-0.006).em)
    val Body2NormalRegular = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Normal, fontSize = 15.sp, lineHeight = 22.sp, letterSpacing = (-0.006).em)

    // Body 2 Reading · 15sp / 26sp / -0.002em
    val Body2ReadingBold    = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Bold,   fontSize = 15.sp, lineHeight = 26.sp, letterSpacing = (-0.002).em)
    val Body2ReadingMedium  = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Medium, fontSize = 15.sp, lineHeight = 26.sp, letterSpacing = (-0.002).em)
    val Body2ReadingRegular = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Normal, fontSize = 15.sp, lineHeight = 26.sp, letterSpacing = (-0.002).em)

    // Label 1 Normal · 14sp / 20sp / -0.002em
    val Label1NormalBold    = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Bold,   fontSize = 14.sp, lineHeight = 20.sp, letterSpacing = (-0.002).em)
    val Label1NormalMedium  = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Medium, fontSize = 14.sp, lineHeight = 20.sp, letterSpacing = (-0.002).em)
    val Label1NormalRegular = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Normal, fontSize = 14.sp, lineHeight = 20.sp, letterSpacing = (-0.002).em)

    // Label 1 Reading · 14sp / 24sp / -0.004em
    val Label1ReadingBold    = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Bold,   fontSize = 14.sp, lineHeight = 24.sp, letterSpacing = (-0.004).em)
    val Label1ReadingMedium  = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Medium, fontSize = 14.sp, lineHeight = 24.sp, letterSpacing = (-0.004).em)
    val Label1ReadingRegular = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Normal, fontSize = 14.sp, lineHeight = 24.sp, letterSpacing = (-0.004).em)

    // Caption 1 · 12sp / 16sp / 0em
    val Caption1Bold    = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Bold,   fontSize = 12.sp, lineHeight = 16.sp, letterSpacing = 0.em)
    val Caption1Medium  = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Medium, fontSize = 12.sp, lineHeight = 16.sp, letterSpacing = 0.em)
    val Caption1Regular = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Normal, fontSize = 12.sp, lineHeight = 16.sp, letterSpacing = 0.em)

    // Caption 2 · 11sp / 14sp / +0.002em
    val Caption2Bold    = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Bold,   fontSize = 11.sp, lineHeight = 14.sp, letterSpacing = (0.002).em)
    val Caption2Medium  = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Medium, fontSize = 11.sp, lineHeight = 14.sp, letterSpacing = (0.002).em)
    val Caption2Regular = TextStyle(fontFamily = SpoqaHanSansNeo, fontWeight = FontWeight.Normal, fontSize = 11.sp, lineHeight = 14.sp, letterSpacing = (0.002).em)
}

// ── Material3 Typography (mapped from TRPTypography) ──────────────────────
val Typography = Typography(
    displayLarge  = TRPTypography.Headline1Bold,
    displayMedium = TRPTypography.Headline2Bold,
    displaySmall  = TRPTypography.Headline3Bold,
    headlineLarge  = TRPTypography.Headline1Medium,
    headlineMedium = TRPTypography.Headline2Medium,
    headlineSmall  = TRPTypography.Headline3Medium,
    titleLarge  = TRPTypography.Title1Bold,
    titleMedium = TRPTypography.Title2Medium,
    titleSmall  = TRPTypography.Title2Regular,
    bodyLarge  = TRPTypography.Body1NormalRegular,
    bodyMedium = TRPTypography.Body2NormalRegular,
    bodySmall  = TRPTypography.Body2NormalRegular,
    labelLarge  = TRPTypography.Label1NormalMedium,
    labelMedium = TRPTypography.Label1NormalRegular,
    labelSmall  = TRPTypography.Caption1Regular
)
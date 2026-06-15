package com.example.murdermysterytimerapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { SplashScreen() }
        lifecycleScope.launch {
            delay(3000)
            startActivity(Intent(this@SplashActivity, MainActivity::class.java))
            finish()
        }
    }
}

@Composable
private fun SplashScreen() {
    val bgColor    = Color(0xFF1A1A2E)
    val accentRed  = Color(0xFFE94560)
    val gold       = Color(0xFFC8A96E)
    val textGray   = Color(0xFF8892A0)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(bgColor)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // ── 시계 + 돋보기 벡터 + "?" 오버레이 ──
            Box(modifier = Modifier.size(260.dp)) {
                Image(
                    painter = painterResource(R.drawable.ic_launcher_foreground),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize()
                )
                // 돋보기 렌즈 중심 ≈ viewport (185,175)/300 * 260dp → (160dp, 152dp)
                // 텍스트 크기 ~28sp 이므로 중앙 정렬용 offset 보정
                Text(
                    text = "?",
                    color = gold,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Serif,
                    modifier = Modifier.offset(x = 148.dp, y = 136.dp)
                )
            }

            Spacer(Modifier.height(16.dp))

            // ── 구분선 ──
            HorizontalDivider(
                modifier = Modifier.padding(horizontal = 40.dp),
                color = accentRed,
                thickness = 1.dp
            )

            Spacer(Modifier.height(20.dp))

            // ── MYSTERY ──
            Text(
                text = "MYSTERY",
                color = Color.White,
                fontSize = 38.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 6.sp,
                fontFamily = FontFamily.Serif
            )

            // ── TIMER ──
            Text(
                text = "TIMER",
                color = accentRed,
                fontSize = 52.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 6.sp,
                fontFamily = FontFamily.Serif
            )

            Spacer(Modifier.height(10.dp))

            // ── 서브타이틀 ──
            Text(
                text = "MURDER MYSTERY PHASE MANAGER",
                color = textGray,
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 2.sp
            )

            Spacer(Modifier.height(20.dp))

            // ── 구분선 ──
            HorizontalDivider(
                modifier = Modifier.padding(horizontal = 40.dp),
                color = accentRed,
                thickness = 1.dp
            )

            Spacer(Modifier.height(32.dp))

            // ── 3개 도트 ──
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(Modifier.size(12.dp).clip(CircleShape).background(accentRed))
                Box(Modifier.size(12.dp).clip(CircleShape).background(accentRed.copy(alpha = 0.55f)))
                Box(Modifier.size(12.dp).clip(CircleShape).background(accentRed.copy(alpha = 0.25f)))
            }
        }

        // ── 버전 ──
        Text(
            text = "v1.0.0",
            color = textGray,
            fontSize = 12.sp,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 36.dp)
        )
    }
}

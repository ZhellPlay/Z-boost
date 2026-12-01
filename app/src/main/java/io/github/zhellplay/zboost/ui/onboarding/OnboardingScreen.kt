package io.github.zhellplay.zboost.ui.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.github.zhellplay.zboost.core.designsystem.theme.ZBoostColors
import io.github.zhellplay.zboost.core.designsystem.theme.ZBoostRadius
import io.github.zhellplay.zboost.core.designsystem.theme.ZBoostTextStyles
import kotlinx.coroutines.launch

@Composable
fun OnboardingScreen(
    onFinished: () -> Unit
) {
    val pagerState = rememberPagerState(pageCount = { 3 })
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ZBoostColors.BgBase)
            .padding(24.dp)
    ) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.weight(1f)
        ) { page ->
            when (page) {
                0 -> ValuePropPage(
                    onSetup = {
                        scope.launch { pagerState.animateScrollToPage(1) }
                    }
                )
                1 -> PermissionPage(
                    onSkip = {
                        scope.launch { pagerState.animateScrollToPage(2) }
                    },
                    onNext = {
                        scope.launch { pagerState.animateScrollToPage(2) }
                    }
                )
                2 -> ReadyPage(onOpen = onFinished)
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            repeat(3) { index ->
                Box(
                    modifier = Modifier
                        .padding(4.dp)
                        .size(if (pagerState.currentPage == index) 8.dp else 6.dp)
                        .background(
                            if (pagerState.currentPage == index) ZBoostColors.AccentVolt
                            else ZBoostColors.BorderStrong,
                            RoundedCornerShape(4.dp)
                        )
                )
            }
        }
    }
}

@Composable
private fun ValuePropPage(onSetup: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = "Z·BOOST",
            style = ZBoostTextStyles.Display,
            color = ZBoostColors.TextPrimary
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Instrument untuk game. Bukan aplikasi biasa.",
            style = ZBoostTextStyles.H1,
            color = ZBoostColors.TextPrimary
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "Boost tanpa root. Deteksi otomatis. Agent Mey siap bantu.",
            style = ZBoostTextStyles.Body,
            color = ZBoostColors.TextSecondary
        )
        Spacer(modifier = Modifier.height(48.dp))
        Button(
            onClick = onSetup,
            colors = ButtonDefaults.buttonColors(
                containerColor = ZBoostColors.AccentVolt,
                contentColor = ZBoostColors.BgBase
            ),
            shape = RoundedCornerShape(ZBoostRadius.Button),
            modifier = Modifier.fillMaxWidth().height(48.dp)
        ) {
            Text(
                text = "SET UP — 90 SECONDS",
                style = ZBoostTextStyles.Label
            )
        }
    }
}

@Composable
private fun PermissionPage(
    onSkip: () -> Unit,
    onNext: () -> Unit
) {
    val permissions = listOf(
        "Usage Access" to "Deteksi game yang sedang berjalan",
        "Display Over Apps" to "HUD overlay di atas game",
        "DND Access" to "Mode Jangan Ganggu saat boost",
        "Write Settings" to "Kunci refresh rate & brightness"
    )
    Column(modifier = Modifier.fillMaxSize()) {
        Text(
            text = "Izin yang dibutuhkan",
            style = ZBoostTextStyles.H1,
            color = ZBoostColors.TextPrimary
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Setiap izin bisa di-skip. Fitur terkait akan nonaktif.",
            style = ZBoostTextStyles.Body,
            color = ZBoostColors.TextSecondary
        )
        Spacer(modifier = Modifier.height(24.dp))
        permissions.forEach { (title, desc) ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
                    .border(1.dp, ZBoostColors.BorderSubtle, RoundedCornerShape(ZBoostRadius.Card))
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(title, style = ZBoostTextStyles.H2, color = ZBoostColors.TextPrimary)
                    Text(desc, style = ZBoostTextStyles.Body, color = ZBoostColors.TextSecondary)
                }
                TextButton(onClick = { }) {
                    Text("GRANT", style = ZBoostTextStyles.Label, color = ZBoostColors.AccentVolt)
                }
            }
        }
        Spacer(modifier = Modifier.weight(1f))
        TextButton(onClick = onSkip, modifier = Modifier.fillMaxWidth()) {
            Text("SKIP", style = ZBoostTextStyles.Label, color = ZBoostColors.TextTertiary)
        }
        Button(
            onClick = onNext,
            colors = ButtonDefaults.buttonColors(
                containerColor = ZBoostColors.AccentVolt,
                contentColor = ZBoostColors.BgBase
            ),
            shape = RoundedCornerShape(ZBoostRadius.Button),
            modifier = Modifier.fillMaxWidth().height(48.dp)
        ) {
            Text("LANJUT", style = ZBoostTextStyles.Label)
        }
    }
}

@Composable
private fun ReadyPage(onOpen: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "✓ 0 of 4 granted",
            style = ZBoostTextStyles.H1,
            color = ZBoostColors.TextPrimary
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "Kamu bisa grant izin kapan saja dari Settings.",
            style = ZBoostTextStyles.Body,
            color = ZBoostColors.TextSecondary
        )
        Spacer(modifier = Modifier.height(48.dp))
        Button(
            onClick = onOpen,
            colors = ButtonDefaults.buttonColors(
                containerColor = ZBoostColors.AccentVolt,
                contentColor = ZBoostColors.BgBase
            ),
            shape = RoundedCornerShape(ZBoostRadius.Button),
            modifier = Modifier.fillMaxWidth().height(48.dp)
        ) {
            Text("OPEN DASHBOARD", style = ZBoostTextStyles.Label)
        }
    }
}

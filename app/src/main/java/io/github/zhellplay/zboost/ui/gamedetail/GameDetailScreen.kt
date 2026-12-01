package io.github.zhellplay.zboost.ui.gamedetail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.github.zhellplay.zboost.core.designsystem.theme.ZBoostColors
import io.github.zhellplay.zboost.core.designsystem.theme.ZBoostTextStyles

@Composable
fun GameDetailScreen(
    packageName: String,
    onBack: () -> Unit = {}
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(ZBoostColors.BgBase)
            .padding(16.dp)
    ) {
        item {
            Text(
                text = packageName.ifEmpty { "Game Detail" },
                style = ZBoostTextStyles.H1,
                color = ZBoostColors.TextPrimary
            )
            Spacer(modifier = Modifier.height(24.dp))
            Text("PROFILE", style = ZBoostTextStyles.Label, color = ZBoostColors.TextTertiary)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Battery / Balanced / Max", style = ZBoostTextStyles.Body, color = ZBoostColors.TextSecondary)
            Spacer(modifier = Modifier.height(24.dp))
            Text("DISPLAY", style = ZBoostTextStyles.Label, color = ZBoostColors.TextTertiary)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Lock refresh rate · Lock brightness · Hide notifications", style = ZBoostTextStyles.Body, color = ZBoostColors.TextSecondary)
            Spacer(modifier = Modifier.height(24.dp))
            Text("PERFORMANCE", style = ZBoostTextStyles.Label, color = ZBoostColors.TextTertiary)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Free RAM · Freeze background · Pause Google services", style = ZBoostTextStyles.Body, color = ZBoostColors.TextSecondary)
            Spacer(modifier = Modifier.height(24.dp))
            Text("NETWORK", style = ZBoostTextStyles.Label, color = ZBoostColors.TextTertiary)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Local VPN priority · Disable background scan", style = ZBoostTextStyles.Body, color = ZBoostColors.TextSecondary)
            Spacer(modifier = Modifier.height(24.dp))
            Text("OVERLAY", style = ZBoostTextStyles.Label, color = ZBoostColors.TextTertiary)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Show HUD · Position", style = ZBoostTextStyles.Body, color = ZBoostColors.TextSecondary)
        }
    }
}

package io.github.zhellplay.zboost.ui.settings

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
fun SettingsScreen(
    onBack: () -> Unit = {},
    onAutoKillClick: () -> Unit = {}
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(ZBoostColors.BgBase)
            .padding(16.dp)
    ) {
        item {
            Text(
                text = "SETTINGS",
                style = ZBoostTextStyles.H1,
                color = ZBoostColors.TextPrimary
            )
            Spacer(modifier = Modifier.height(24.dp))
        }
        item {
            SectionHeader("PERMISSIONS")
            SettingRow("Usage Access", "Missing")
            SettingRow("Display Over Apps", "Missing")
            SettingRow("DND Access", "Missing")
            SettingRow("Write Settings", "Missing")
            Spacer(modifier = Modifier.height(24.dp))
        }
        item {
            SectionHeader("MEY")
            SettingRow("Provider", "KeylessAI")
            SettingRow("Model", "auto")
            SettingRow("Language", "id")
            Spacer(modifier = Modifier.height(24.dp))
        }
        item {
            SectionHeader("BOOSTING")
            SettingRow("Auto-detect", "Off")
            SettingRow("Default profile", "Balanced")
            Spacer(modifier = Modifier.height(24.dp))
        }
        item {
            SectionHeader("AUTO-KILL")
            SettingRow("Auto-kill background", "Off")
            Spacer(modifier = Modifier.height(24.dp))
        }
        item {
            SectionHeader("ABOUT")
            SettingRow("Version", "1.0.0")
            SettingRow("License", "Apache 2.0")
        }
    }
}

@Composable
private fun SectionHeader(title: String) {
    Text(
        text = title,
        style = ZBoostTextStyles.Label,
        color = ZBoostColors.TextTertiary,
        modifier = Modifier.padding(bottom = 8.dp)
    )
}

@Composable
private fun SettingRow(title: String, value: String) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Text(title, style = ZBoostTextStyles.Body, color = ZBoostColors.TextPrimary)
        Text(value, style = ZBoostTextStyles.Data, color = ZBoostColors.TextSecondary)
    }
}

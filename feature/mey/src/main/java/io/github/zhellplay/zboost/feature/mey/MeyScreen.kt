package io.github.zhellplay.zboost.feature.mey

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.github.zhellplay.zboost.core.designsystem.theme.ZBoostColors
import io.github.zhellplay.zboost.core.designsystem.theme.ZBoostRadius
import io.github.zhellplay.zboost.core.designsystem.theme.ZBoostTextStyles

@Composable
fun MeyScreen() {
    var query by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ZBoostColors.BgBase)
            .padding(16.dp)
    ) {
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text("Tanya Mey…", style = ZBoostTextStyles.Body, color = ZBoostColors.TextTertiary)
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = ZBoostColors.AccentVolt,
                unfocusedBorderColor = ZBoostColors.BorderSubtle,
                focusedTextColor = ZBoostColors.TextPrimary,
                unfocusedTextColor = ZBoostColors.TextPrimary,
                cursorColor = ZBoostColors.AccentVolt,
                focusedContainerColor = ZBoostColors.BgSurface,
                unfocusedContainerColor = ZBoostColors.BgSurface
            ),
            shape = RoundedCornerShape(ZBoostRadius.Chip),
            singleLine = true
        )
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "SUGGESTIONS",
            style = ZBoostTextStyles.Label,
            color = ZBoostColors.TextTertiary
        )
        Spacer(modifier = Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf("Why is FPS low", "Optimize ML", "Free up RAM", "Check network").forEach { chip ->
                Box(
                    modifier = Modifier
                        .border(1.dp, ZBoostColors.BorderSubtle, RoundedCornerShape(ZBoostRadius.Chip))
                        .padding(horizontal = 12.dp, vertical = 8.dp)
                ) {
                    Text(chip, style = ZBoostTextStyles.Label, color = ZBoostColors.TextSecondary)
                }
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "HISTORY",
            style = ZBoostTextStyles.Label,
            color = ZBoostColors.TextTertiary
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "Belum ada riwayat",
            style = ZBoostTextStyles.Body,
            color = ZBoostColors.TextSecondary
        )
    }
}

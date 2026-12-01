package io.github.zhellplay.zboost.feature.home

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.github.zhellplay.zboost.core.designsystem.theme.ZBoostColors
import io.github.zhellplay.zboost.core.designsystem.theme.ZBoostRadius
import io.github.zhellplay.zboost.core.designsystem.theme.ZBoostTextStyles

@Composable
fun HomeScreen(
    onSettingsClick: () -> Unit = {},
    onGameClick: (String) -> Unit = {}
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(ZBoostColors.BgBase)
            .padding(16.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Z·BOOST",
                    style = ZBoostTextStyles.Label,
                    color = ZBoostColors.TextPrimary
                )
                IconButton(onClick = onSettingsClick) {
                    Icon(
                        imageVector = Icons.Default.Settings,
                        contentDescription = null,
                        tint = ZBoostColors.TextSecondary
                    )
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                VitalCard(label = "RAM", value = "—", modifier = Modifier.weight(1f))
                VitalCard(label = "TEMP", value = "—", modifier = Modifier.weight(1f))
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                VitalCard(label = "PING", value = "—", modifier = Modifier.weight(1f))
                VitalCard(label = "BATTERY", value = "—", modifier = Modifier.weight(1f))
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
        item {
            Text(
                text = "RECENT",
                style = ZBoostTextStyles.Label,
                color = ZBoostColors.TextTertiary
            )
            Spacer(modifier = Modifier.height(12.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp)
                    .border(
                        1.dp,
                        ZBoostColors.BorderSubtle,
                        RoundedCornerShape(ZBoostRadius.Card)
                    )
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Ask Mey what to optimize",
                    style = ZBoostTextStyles.Body,
                    color = ZBoostColors.TextTertiary
                )
            }
        }
    }
}

@Composable
private fun VitalCard(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .background(ZBoostColors.BgSurface, RoundedCornerShape(ZBoostRadius.Card))
            .border(1.dp, ZBoostColors.BorderSubtle, RoundedCornerShape(ZBoostRadius.Card))
            .padding(16.dp)
    ) {
        Text(
            text = label,
            style = ZBoostTextStyles.Label,
            color = ZBoostColors.TextTertiary
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = value,
            style = ZBoostTextStyles.Display.copy(fontSize = androidx.compose.ui.unit.TextUnit.Unspecified),
            color = ZBoostColors.TextPrimary
        )
        Spacer(modifier = Modifier.height(8.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(2.dp)
                .background(ZBoostColors.BorderStrong)
        )
    }
}

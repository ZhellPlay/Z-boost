package io.github.zhellplay.zboost

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import dagger.hilt.android.AndroidEntryPoint
import io.github.zhellplay.zboost.core.designsystem.theme.ZBoostColors
import io.github.zhellplay.zboost.core.designsystem.theme.ZBoostTheme
import io.github.zhellplay.zboost.navigation.ZBoostNavHost

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ZBoostTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = ZBoostColors.BgBase
                ) {
                    ZBoostNavHost()
                }
            }
        }
    }
}

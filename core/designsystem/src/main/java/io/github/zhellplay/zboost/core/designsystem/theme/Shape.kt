package io.github.zhellplay.zboost.core.designsystem.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

val ZBoostShapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(10.dp),
    large = RoundedCornerShape(12.dp),
    extraLarge = RoundedCornerShape(20.dp)
)

object ZBoostRadius {
    val Badge = 4.dp
    val Chip = 8.dp
    val Card = 10.dp
    val Button = 10.dp
    val Sheet = 20.dp
}

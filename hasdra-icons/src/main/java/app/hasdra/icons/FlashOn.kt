package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.FlashOn: ImageVector
    get() {
        if (_FlashOn != null) {
            return _FlashOn!!
        }
        _FlashOn = ImageVector.Builder(
            name = "FlashOn",
            defaultWidth = 387.88.dp,
            defaultHeight = 512.dp,
            viewportWidth = 387.88f,
            viewportHeight = 512f
        ).apply {
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(385.42f, 168.02f)
                curveToRelative(-3.94f, -7.89f, -12f, -12.87f, -20.81f, -12.87f)
                horizontalLineToRelative(-117.5f)
                lineToRelative(60.74f, -121.47f)
                curveToRelative(3.61f, -7.21f, 3.22f, -15.78f, -1.02f, -22.64f)
                curveToRelative(-4.24f, -6.86f, -11.73f, -11.04f, -19.8f, -11.04f)
                horizontalLineToRelative(-139.64f)
                curveToRelative(-8.81f, 0f, -16.87f, 4.98f, -20.81f, 12.86f)
                lineTo(2.46f, 261.11f)
                curveToRelative(-3.61f, 7.21f, -3.22f, 15.78f, 1.01f, 22.64f)
                curveToRelative(4.25f, 6.86f, 11.74f, 11.04f, 19.8f, 11.04f)
                horizontalLineToRelative(126.36f)
                lineToRelative(-40.51f, 189.06f)
                curveToRelative(-2.29f, 10.69f, 3.17f, 21.53f, 13.11f, 26.05f)
                curveToRelative(3.11f, 1.42f, 6.39f, 2.1f, 9.64f, 2.1f)
                curveToRelative(7.15f, 0f, 14.12f, -3.3f, 18.63f, -9.31f)
                lineToRelative(232.72f, -310.3f)
                curveTo(388.51f, 185.34f, 389.36f, 175.9f, 385.42f, 168.02f)
                close()
            }
        }.build()

        return _FlashOn!!
    }

@Suppress("ObjectPropertyName")
private var _FlashOn: ImageVector? = null

package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.PlayArrow: ImageVector
    get() {
        if (_PlayArrow != null) {
            return _PlayArrow!!
        }
        _PlayArrow = ImageVector.Builder(
            name = "PlayArrow",
            defaultWidth = 437.9.dp,
            defaultHeight = 505.77.dp,
            viewportWidth = 437.9f,
            viewportHeight = 505.77f
        ).apply {
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(417.83f, 226.95f)
                lineToRelative(-140.05f, -98.3f)
                curveToRelative(-16.96f, -11.91f, -40.3f, 0.23f, -40.3f, 20.95f)
                verticalLineToRelative(220.97f)
                curveToRelative(0f, 20.09f, 22.09f, 32.35f, 39.14f, 21.72f)
                lineToRelative(139.06f, -86.69f)
                curveTo(444.36f, 287.72f, 445.49f, 246.36f, 417.83f, 226.95f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.5f,
                strokeAlpha = 0.5f
            ) {
                moveTo(164.54f, 48.91f)
                lineTo(107.27f, 8.71f)
                curveToRelative(-31.51f, -22.11f, -74.87f, 0.43f, -74.87f, 38.93f)
                verticalLineToRelative(98.32f)
                horizontalLineToRelative(0f)
                curveToRelative(-17.89f, 0f, -32.4f, 14.5f, -32.4f, 32.4f)
                verticalLineToRelative(177.34f)
                curveToRelative(0f, 17.9f, 14.51f, 32.4f, 32.4f, 32.4f)
                horizontalLineToRelative(0f)
                verticalLineToRelative(70.04f)
                curveToRelative(0f, 37.32f, 41.04f, 60.1f, 72.71f, 40.35f)
                lineToRelative(55.86f, -34.82f)
                curveToRelative(22.98f, -14.32f, 36.94f, -39.49f, 36.94f, -66.57f)
                verticalLineTo(113.11f)
                curveTo(197.91f, 87.55f, 185.46f, 63.59f, 164.54f, 48.91f)
                close()
            }
        }.build()

        return _PlayArrow!!
    }

@Suppress("ObjectPropertyName")
private var _PlayArrow: ImageVector? = null

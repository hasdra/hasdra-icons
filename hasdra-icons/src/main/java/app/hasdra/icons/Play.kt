package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Play: ImageVector
    get() {
        if (_Play != null) {
            return _Play!!
        }
        _Play = ImageVector.Builder(
            name = "Play",
            defaultWidth = 405.5.dp,
            defaultHeight = 505.77.dp,
            viewportWidth = 405.5f,
            viewportHeight = 505.77f
        ).apply {
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(205.08f, 149.6f)
                verticalLineToRelative(220.97f)
                curveToRelative(0f, 20.09f, 22.09f, 32.35f, 39.14f, 21.72f)
                lineToRelative(139.06f, -86.69f)
                curveToRelative(28.68f, -17.88f, 29.81f, -59.24f, 2.15f, -78.65f)
                lineToRelative(-140.05f, -98.3f)
                curveTo(228.42f, 116.74f, 205.08f, 128.88f, 205.08f, 149.6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.4f,
                strokeAlpha = 0.4f
            ) {
                moveTo(132.14f, 48.91f)
                lineTo(74.87f, 8.71f)
                curveTo(43.36f, -13.4f, 0f, 9.14f, 0f, 47.64f)
                verticalLineToRelative(410.5f)
                curveToRelative(0f, 37.32f, 41.04f, 60.1f, 72.71f, 40.35f)
                lineToRelative(55.86f, -34.82f)
                curveToRelative(22.98f, -14.32f, 36.94f, -39.49f, 36.94f, -66.57f)
                verticalLineTo(113.11f)
                curveTo(165.51f, 87.55f, 153.06f, 63.59f, 132.14f, 48.91f)
                close()
            }
        }.build()

        return _Play!!
    }

@Suppress("ObjectPropertyName")
private var _Play: ImageVector? = null

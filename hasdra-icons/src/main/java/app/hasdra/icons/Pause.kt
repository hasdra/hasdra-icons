package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Pause: ImageVector
    get() {
        if (_Pause != null) {
            return _Pause!!
        }
        _Pause = ImageVector.Builder(
            name = "Pause",
            defaultWidth = 374.61.dp,
            defaultHeight = 462.58.dp,
            viewportWidth = 374.61f,
            viewportHeight = 462.58f
        ).apply {
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(120.85f, 44.73f)
                lineTo(68.48f, 7.97f)
                curveTo(39.66f, -12.26f, 0f, 8.36f, 0f, 43.57f)
                verticalLineToRelative(375.44f)
                curveToRelative(0f, 34.14f, 37.53f, 54.97f, 66.5f, 36.91f)
                lineToRelative(51.09f, -31.85f)
                curveToRelative(21.02f, -13.1f, 33.79f, -36.11f, 33.79f, -60.88f)
                verticalLineTo(103.45f)
                curveTo(151.38f, 80.07f, 139.99f, 58.16f, 120.85f, 44.73f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(253.75f, 44.73f)
                lineToRelative(52.38f, -36.76f)
                curveToRelative(28.82f, -20.23f, 68.48f, 0.39f, 68.48f, 35.6f)
                verticalLineToRelative(375.44f)
                curveToRelative(0f, 34.14f, -37.54f, 54.97f, -66.51f, 36.91f)
                lineToRelative(-51.08f, -31.85f)
                curveToRelative(-21.02f, -13.1f, -33.79f, -36.11f, -33.79f, -60.88f)
                verticalLineTo(103.45f)
                curveTo(223.23f, 80.07f, 234.62f, 58.16f, 253.75f, 44.73f)
                close()
            }
        }.build()

        return _Pause!!
    }

@Suppress("ObjectPropertyName")
private var _Pause: ImageVector? = null

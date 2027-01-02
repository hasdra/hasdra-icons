package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.CameraAlt: ImageVector
    get() {
        if (_CameraAlt != null) {
            return _CameraAlt!!
        }
        _CameraAlt = ImageVector.Builder(
            name = "CameraAlt",
            defaultWidth = 595.47.dp,
            defaultHeight = 476.38.dp,
            viewportWidth = 595.47f,
            viewportHeight = 476.38f
        ).apply {
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(446.61f, 163.76f)
                lineToRelative(19.6f, -9.8f)
                curveToRelative(57.93f, -28.97f, 86.9f, -43.45f, 108.08f, -30.36f)
                curveToRelative(21.18f, 13.09f, 21.18f, 45.48f, 21.18f, 110.25f)
                verticalLineToRelative(8.69f)
                curveToRelative(0f, 64.78f, 0f, 97.16f, -21.18f, 110.25f)
                curveToRelative(-21.18f, 13.09f, -50.15f, -1.39f, -108.08f, -30.36f)
                lineToRelative(-19.6f, -9.8f)
                verticalLineTo(163.76f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.5f,
                strokeAlpha = 0.5f,
                pathFillType = PathFillType.EvenOdd
            ) {
                moveTo(27.03f, 43.54f)
                curveTo(0f, 76.48f, 0f, 125.42f, 0f, 223.3f)
                verticalLineToRelative(29.78f)
                curveToRelative(0f, 97.88f, 0f, 146.82f, 27.03f, 179.76f)
                curveToRelative(4.95f, 6.03f, 10.48f, 11.56f, 16.51f, 16.5f)
                curveToRelative(32.94f, 27.04f, 81.88f, 27.04f, 179.76f, 27.04f)
                reflectiveCurveToRelative(146.82f, 0f, 179.76f, -27.04f)
                curveToRelative(6.03f, -4.94f, 11.56f, -10.47f, 16.51f, -16.5f)
                curveToRelative(27.04f, -32.94f, 27.04f, -81.88f, 27.04f, -179.76f)
                verticalLineToRelative(-29.78f)
                curveToRelative(0f, -97.88f, 0f, -146.82f, -27.04f, -179.76f)
                curveToRelative(-4.95f, -6.03f, -10.48f, -11.56f, -16.51f, -16.51f)
                curveTo(370.12f, 0f, 321.18f, 0f, 223.3f, 0f)
                reflectiveCurveTo(76.48f, 0f, 43.54f, 27.03f)
                curveTo(37.51f, 31.98f, 31.98f, 37.51f, 27.03f, 43.54f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(357.28f, 133.98f)
                curveToRelative(0f, 24.67f, -19.99f, 44.66f, -44.66f, 44.66f)
                reflectiveCurveToRelative(-44.66f, -19.99f, -44.66f, -44.66f)
                reflectiveCurveToRelative(20f, -44.66f, 44.66f, -44.66f)
                reflectiveCurveTo(357.28f, 109.32f, 357.28f, 133.98f)
                close()
            }
        }.build()

        return _CameraAlt!!
    }

@Suppress("ObjectPropertyName")
private var _CameraAlt: ImageVector? = null

package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Clear: ImageVector
    get() {
        if (_Clear != null) {
            return _Clear!!
        }
        _Clear = ImageVector.Builder(
            name = "Clear",
            defaultWidth = 199.98671.dp,
            defaultHeight = 200.dp,
            viewportWidth = 451.33f,
            viewportHeight = 451.36f
        ).apply {
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(429.48f, 451.36f)
                horizontalLineToRelative(-158.9f)
                curveToRelative(-9.48f, 0f, -16.93f, -7.67f, -16.93f, -16.93f)
                reflectiveCurveToRelative(7.67f, -16.93f, 16.93f, -16.93f)
                horizontalLineToRelative(158.9f)
                curveToRelative(9.48f, 0f, 16.93f, 7.67f, 16.93f, 16.93f)
                reflectiveCurveToRelative(-7.45f, 16.93f, -16.93f, 16.93f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.4f,
                strokeAlpha = 0.4f
            ) {
                moveTo(302.63f, 323.61f)
                lineToRelative(-107.21f, 107.21f)
                curveToRelative(-25.05f, 25.05f, -65.23f, 26.41f, -91.86f, 4.06f)
                curveToRelative(-1.58f, -1.35f, -2.93f, -2.71f, -4.29f, -4.06f)
                lineToRelative(-19.64f, -19.64f)
                lineToRelative(-40.4f, -40.4f)
                lineToRelative(-19.41f, -19.41f)
                curveToRelative(-1.58f, -1.58f, -2.93f, -3.16f, -4.29f, -4.74f)
                curveToRelative(-22.12f, -26.63f, -20.54f, -66.36f, 4.29f, -91.19f)
                lineToRelative(83.29f, -83.06f)
                lineToRelative(23.92f, -23.92f)
                lineToRelative(175.6f, 175.15f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(431.52f, 194.95f)
                lineToRelative(-128.88f, 128.65f)
                lineTo(127.05f, 148.46f)
                lineTo(255.93f, 19.81f)
                curveToRelative(26.41f, -26.41f, 69.74f, -26.41f, 96.15f, 0f)
                lineToRelative(79.45f, 79.22f)
                curveToRelative(26.41f, 26.41f, 26.41f, 69.52f, 0f, 95.92f)
                close()
            }
        }.build()

        return _Clear!!
    }

@Suppress("ObjectPropertyName")
private var _Clear: ImageVector? = null

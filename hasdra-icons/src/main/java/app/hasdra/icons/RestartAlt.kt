package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.RestartAlt: ImageVector
    get() {
        if (_RestartAlt != null) {
            return _RestartAlt!!
        }
        _RestartAlt = ImageVector.Builder(
            name = "RestartAlt",
            defaultWidth = 503.21.dp,
            defaultHeight = 519.82.dp,
            viewportWidth = 503.21f,
            viewportHeight = 519.82f
        ).apply {
            path(
                stroke = SolidColor(Color(0xFF292D32)),
                strokeLineWidth = 78f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(39f, 480.82f)
                lineTo(464.21f, 480.82f)
            }
            path(
                fillAlpha = 0.4f,
                stroke = SolidColor(Color(0xFF292D32)),
                strokeAlpha = 0.4f,
                strokeLineWidth = 80f,
                strokeLineCap = StrokeCap.Round
            ) {
                moveTo(256.91f, 113.89f)
                curveToRelative(70.62f, 0f, 127.86f, 57.25f, 127.86f, 127.86f)
                reflectiveCurveToRelative(-57.24f, 127.87f, -127.86f, 127.87f)
                curveToRelative(-44.14f, 0f, -83.05f, -22.37f, -106.03f, -56.38f)
                curveToRelative(-13.78f, -20.4f, -21.83f, -45.01f, -21.83f, -71.49f)
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(236.58f, 221.84f)
                lineToRelative(-110.23f, -92.56f)
                curveToRelative(-10.63f, -8.93f, -10.53f, -25.33f, 0.23f, -34.12f)
                lineTo(236.8f, 5.05f)
                curveToRelative(14.47f, -11.83f, 36.18f, -1.54f, 36.18f, 17.15f)
                verticalLineToRelative(182.67f)
                curveTo(272.98f, 223.7f, 250.99f, 233.95f, 236.58f, 221.84f)
                close()
            }
        }.build()

        return _RestartAlt!!
    }

@Suppress("ObjectPropertyName")
private var _RestartAlt: ImageVector? = null

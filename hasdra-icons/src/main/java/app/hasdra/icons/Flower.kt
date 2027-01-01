package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Flower: ImageVector
    get() {
        if (_Flower != null) {
            return _Flower!!
        }
        _Flower = ImageVector.Builder(
            name = "Flower",
            defaultWidth = 171.42798.dp,
            defaultHeight = 200.dp,
            viewportWidth = 413.75f,
            viewportHeight = 482.71f
        ).apply {
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.4f,
                strokeAlpha = 0.4f
            ) {
                moveTo(206.88f, 482.71f)
                curveToRelative(114.24f, 0f, 206.88f, -92.63f, 206.88f, -206.88f)
                curveToRelative(-114.24f, 0f, -206.88f, 92.63f, -206.88f, 206.88f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(321.12f, 160.9f)
                curveToRelative(19.31f, -9.19f, 32.87f, -28.73f, 32.87f, -51.72f)
                curveToRelative(0f, -31.72f, -25.74f, -57.47f, -57.47f, -57.47f)
                curveToRelative(-12.18f, 0f, -23.22f, 3.68f, -32.64f, 10.11f)
                lineToRelative(0.46f, -4.37f)
                curveToRelative(0f, -31.72f, -25.74f, -57.47f, -57.47f, -57.47f)
                reflectiveCurveToRelative(-57.47f, 25.74f, -57.47f, 57.47f)
                lineToRelative(0.46f, 4.37f)
                curveToRelative(-9.19f, -6.44f, -20.46f, -10.11f, -32.64f, -10.11f)
                curveToRelative(-31.72f, 0f, -57.47f, 25.74f, -57.47f, 57.47f)
                curveToRelative(0f, 22.99f, 13.56f, 42.52f, 32.87f, 51.72f)
                curveToRelative(-19.31f, 9.19f, -32.87f, 28.73f, -32.87f, 51.72f)
                curveToRelative(0f, 31.72f, 25.74f, 57.47f, 57.47f, 57.47f)
                curveToRelative(12.18f, 0f, 23.22f, -3.68f, 32.64f, -10.11f)
                lineToRelative(-0.46f, 4.37f)
                curveToRelative(0f, 31.72f, 25.74f, 57.47f, 57.47f, 57.47f)
                reflectiveCurveToRelative(57.47f, -25.74f, 57.47f, -57.47f)
                lineToRelative(-0.46f, -4.37f)
                curveToRelative(9.19f, 6.44f, 20.46f, 10.11f, 32.64f, 10.11f)
                curveToRelative(31.72f, 0f, 57.47f, -25.74f, 57.47f, -57.47f)
                curveToRelative(0f, -22.99f, -13.56f, -42.52f, -32.87f, -51.72f)
                close()
                moveTo(206.88f, 218.37f)
                curveToRelative(-31.72f, 0f, -57.47f, -25.74f, -57.47f, -57.47f)
                reflectiveCurveToRelative(25.74f, -57.47f, 57.47f, -57.47f)
                reflectiveCurveToRelative(57.47f, 25.74f, 57.47f, 57.47f)
                reflectiveCurveToRelative(-25.74f, 57.47f, -57.47f, 57.47f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.4f,
                strokeAlpha = 0.4f
            ) {
                moveTo(0f, 275.83f)
                curveToRelative(0f, 114.24f, 92.63f, 206.88f, 206.88f, 206.88f)
                curveToRelative(0f, -114.24f, -92.63f, -206.88f, -206.88f, -206.88f)
                close()
            }
        }.build()

        return _Flower!!
    }

@Suppress("ObjectPropertyName")
private var _Flower: ImageVector? = null

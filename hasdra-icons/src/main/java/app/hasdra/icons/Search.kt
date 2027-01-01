package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Search: ImageVector
    get() {
        if (_Search != null) {
            return _Search!!
        }
        _Search = ImageVector.Builder(
            name = "Search",
            defaultWidth = 191.80704.dp,
            defaultHeight = 200.dp,
            viewportWidth = 452.07f,
            viewportHeight = 471.38f
        ).apply {
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(163.88f, 56f)
                curveToRelative(28.82f, 0f, 55.91f, 11.22f, 76.28f, 31.6f)
                curveToRelative(20.38f, 20.38f, 31.6f, 47.47f, 31.6f, 76.28f)
                reflectiveCurveToRelative(-11.22f, 55.91f, -31.6f, 76.28f)
                curveToRelative(-20.38f, 20.38f, -47.47f, 31.6f, -76.28f, 31.6f)
                reflectiveCurveToRelative(-55.91f, -11.22f, -76.28f, -31.6f)
                curveToRelative(-20.38f, -20.38f, -31.6f, -47.47f, -31.6f, -76.28f)
                reflectiveCurveToRelative(11.22f, -55.91f, 31.6f, -76.28f)
                curveToRelative(20.38f, -20.38f, 47.47f, -31.6f, 76.28f, -31.6f)
                moveTo(163.88f, 0f)
                curveTo(73.37f, 0f, 0f, 73.37f, 0f, 163.88f)
                reflectiveCurveToRelative(73.37f, 163.88f, 163.88f, 163.88f)
                reflectiveCurveToRelative(163.88f, -73.37f, 163.88f, -163.88f)
                reflectiveCurveTo(254.39f, 0f, 163.88f, 0f)
                horizontalLineToRelative(0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.4f,
                strokeAlpha = 0.4f
            ) {
                moveTo(439.31f, 392.19f)
                lineToRelative(-68.59f, -72.95f)
                curveToRelative(-10.74f, -11.43f, -25.86f, -16.27f, -40.31f, -14.41f)
                lineToRelative(-46.06f, -48.99f)
                curveToRelative(-11.2f, 14.65f, -25.02f, 27.2f, -40.75f, 36.95f)
                lineToRelative(46.74f, 49.71f)
                curveToRelative(-2.76f, 14.31f, 1.15f, 29.69f, 11.89f, 41.12f)
                lineToRelative(68.59f, 72.95f)
                curveToRelative(9.25f, 9.84f, 21.73f, 14.81f, 34.25f, 14.81f)
                curveToRelative(11.54f, 0f, 23.11f, -4.23f, 32.18f, -12.76f)
                curveToRelative(18.91f, -17.78f, 19.83f, -47.53f, 2.05f, -66.44f)
                close()
            }
        }.build()

        return _Search!!
    }

@Suppress("ObjectPropertyName")
private var _Search: ImageVector? = null

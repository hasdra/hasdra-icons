package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Setting: ImageVector
    get() {
        if (_Setting != null) {
            return _Setting!!
        }
        _Setting = ImageVector.Builder(
            name = "Setting",
            defaultWidth = 200.dp,
            defaultHeight = 200.dp,
            viewportWidth = 507.34f,
            viewportHeight = 478.63f
        ).apply {
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.4f,
                strokeAlpha = 0.4f
            ) {
                moveTo(0f, 261.63f)
                verticalLineToRelative(-44.62f)
                curveToRelative(0f, -26.37f, 21.55f, -48.17f, 48.17f, -48.17f)
                curveToRelative(45.89f, 0f, 64.65f, -32.45f, 41.58f, -72.26f)
                curveToRelative(-13.18f, -22.82f, -5.32f, -52.48f, 17.75f, -65.67f)
                lineToRelative(43.86f, -25.1f)
                curveToRelative(20.03f, -11.92f, 45.89f, -4.82f, 57.81f, 15.21f)
                lineToRelative(2.79f, 4.82f)
                curveToRelative(22.82f, 39.81f, 60.34f, 39.81f, 83.42f, 0f)
                lineToRelative(2.79f, -4.82f)
                curveToRelative(11.92f, -20.03f, 37.78f, -27.13f, 57.81f, -15.21f)
                lineToRelative(43.86f, 25.1f)
                curveToRelative(23.07f, 13.18f, 30.93f, 42.85f, 17.75f, 65.67f)
                curveToRelative(-23.07f, 39.81f, -4.31f, 72.26f, 41.58f, 72.26f)
                curveToRelative(26.37f, 0f, 48.17f, 21.55f, 48.17f, 48.17f)
                verticalLineToRelative(44.62f)
                curveToRelative(0f, 26.37f, -21.55f, 48.17f, -48.17f, 48.17f)
                curveToRelative(-45.89f, 0f, -64.65f, 32.45f, -41.58f, 72.26f)
                curveToRelative(13.18f, 23.07f, 5.32f, 52.48f, -17.75f, 65.67f)
                lineToRelative(-43.86f, 25.1f)
                curveToRelative(-20.03f, 11.92f, -45.89f, 4.82f, -57.81f, -15.21f)
                lineToRelative(-2.79f, -4.82f)
                curveToRelative(-22.82f, -39.81f, -60.34f, -39.81f, -83.42f, 0f)
                lineToRelative(-2.79f, 4.82f)
                curveToRelative(-11.92f, 20.03f, -37.78f, 27.13f, -57.81f, 15.21f)
                lineToRelative(-43.86f, -25.1f)
                curveToRelative(-23.07f, -13.18f, -30.93f, -42.85f, -17.75f, -65.67f)
                curveToRelative(23.07f, -39.81f, 4.31f, -72.26f, -41.58f, -72.26f)
                curveToRelative(-26.62f, 0f, -48.17f, -21.8f, -48.17f, -48.17f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(253.54f, 321.72f)
                curveToRelative(45.51f, 0f, 82.4f, -36.89f, 82.4f, -82.4f)
                reflectiveCurveToRelative(-36.89f, -82.4f, -82.4f, -82.4f)
                reflectiveCurveToRelative(-82.4f, 36.89f, -82.4f, 82.4f)
                reflectiveCurveToRelative(36.89f, 82.4f, 82.4f, 82.4f)
                close()
            }
        }.build()

        return _Setting!!
    }

@Suppress("ObjectPropertyName")
private var _Setting: ImageVector? = null

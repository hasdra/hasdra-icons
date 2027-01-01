package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Download: ImageVector
    get() {
        if (_Download != null) {
            return _Download!!
        }
        _Download = ImageVector.Builder(
            name = "Download",
            defaultWidth = 189.99873.dp,
            defaultHeight = 200.dp,
            viewportWidth = 452.33f,
            viewportHeight = 476.14f
        ).apply {
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.4f,
                strokeAlpha = 0.4f
            ) {
                moveTo(428.52f, 194.98f)
                horizontalLineToRelative(-68.8f)
                curveToRelative(-56.42f, 0f, -102.37f, -45.95f, -102.37f, -102.37f)
                verticalLineTo(23.81f)
                curveToRelative(0f, -13.09f, -10.71f, -23.81f, -23.81f, -23.81f)
                horizontalLineToRelative(-100.94f)
                curveTo(59.28f, 0f, 0f, 47.61f, 0f, 132.6f)
                verticalLineToRelative(210.93f)
                curveToRelative(0f, 84.99f, 59.28f, 132.6f, 132.6f, 132.6f)
                horizontalLineToRelative(187.12f)
                curveToRelative(73.33f, 0f, 132.6f, -47.61f, 132.6f, -132.6f)
                verticalLineToRelative(-124.75f)
                curveToRelative(0f, -13.09f, -10.71f, -23.81f, -23.81f, -23.81f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(316.62f, 5f)
                curveToRelative(-9.76f, -9.76f, -26.66f, -3.09f, -26.66f, 10.48f)
                verticalLineToRelative(83.09f)
                curveToRelative(0f, 34.76f, 29.52f, 63.56f, 65.47f, 63.56f)
                curveToRelative(22.62f, 0.24f, 54.04f, 0.24f, 80.94f, 0.24f)
                curveToRelative(13.57f, 0f, 20.71f, -15.95f, 11.19f, -25.47f)
                curveToRelative(-34.28f, -34.52f, -95.7f, -96.66f, -130.94f, -131.89f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(191.33f, 409.79f)
                lineToRelative(32.67f, -32.67f)
                horizontalLineToRelative(0f)
                reflectiveCurveToRelative(53.23f, -53.24f, 53.23f, -53.24f)
                curveToRelative(11.11f, -11.28f, 3.15f, -30.52f, -12.77f, -30.52f)
                horizontalLineToRelative(-103.3f)
                reflectiveCurveToRelative(-0.02f, 0f, -0.02f, 0f)
                horizontalLineToRelative(-93.02f)
                curveToRelative(-15.92f, 0f, -23.88f, 19.24f, -12.6f, 30.52f)
                lineToRelative(85.91f, 85.91f)
                curveToRelative(13.77f, 13.77f, 36.15f, 13.77f, 49.92f, 0f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(189.34f, 247.33f)
                lineToRelative(-0f, 46.03f)
                lineToRelative(-56.43f, 0f)
                lineToRelative(-0f, -46.03f)
                curveToRelative(-0f, -14.82f, 12.04f, -26.86f, 26.86f, -26.86f)
                lineToRelative(2.71f, 0f)
                curveToRelative(14.82f, 0f, 26.86f, 12.04f, 26.86f, 26.86f)
                close()
            }
        }.build()

        return _Download!!
    }

@Suppress("ObjectPropertyName")
private var _Download: ImageVector? = null

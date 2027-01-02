package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.OpenInNew: ImageVector
    get() {
        if (_OpenInNew != null) {
            return _OpenInNew!!
        }
        _OpenInNew = ImageVector.Builder(
            name = "OpenInNew",
            defaultWidth = 452.33.dp,
            defaultHeight = 476.14.dp,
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
                curveToRelative(0f, -13.1f, -10.71f, -23.81f, -23.81f, -23.81f)
                horizontalLineToRelative(-100.94f)
                curveTo(59.28f, 0f, 0f, 47.61f, 0f, 132.6f)
                verticalLineToRelative(210.93f)
                curveToRelative(0f, 84.99f, 59.28f, 132.61f, 132.6f, 132.61f)
                horizontalLineToRelative(187.13f)
                curveToRelative(73.32f, 0f, 132.6f, -47.62f, 132.6f, -132.61f)
                verticalLineToRelative(-124.75f)
                curveTo(452.33f, 205.69f, 441.62f, 194.98f, 428.52f, 194.98f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(316.62f, 5f)
                curveToRelative(-9.76f, -9.76f, -26.66f, -3.1f, -26.66f, 10.47f)
                verticalLineToRelative(83.09f)
                curveToRelative(0f, 34.76f, 29.52f, 63.56f, 65.47f, 63.56f)
                curveToRelative(22.62f, 0.24f, 54.04f, 0.24f, 80.94f, 0.24f)
                curveToRelative(13.57f, 0f, 20.71f, -15.95f, 11.19f, -25.47f)
                curveTo(413.28f, 102.37f, 351.86f, 40.23f, 316.62f, 5f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(141.28f, 230.79f)
                lineToRelative(-32.68f, 32.68f)
                horizontalLineToRelative(0.01f)
                reflectiveCurveToRelative(-53.22f, 53.23f, -53.22f, 53.23f)
                curveToRelative(-11.12f, 11.28f, -3.15f, 30.52f, 12.77f, 30.52f)
                horizontalLineToRelative(103.3f)
                reflectiveCurveToRelative(0.02f, 0f, 0.02f, 0f)
                horizontalLineToRelative(93.02f)
                curveToRelative(15.92f, 0f, 23.88f, -19.24f, 12.61f, -30.52f)
                lineToRelative(-85.91f, -85.91f)
                curveTo(177.43f, 217.03f, 155.04f, 217.03f, 141.28f, 230.79f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(143.26f, 393.26f)
                lineToRelative(0f, -46.04f)
                lineToRelative(56.43f, -0f)
                lineToRelative(0f, 46.04f)
                curveToRelative(0f, 14.82f, -12.03f, 26.86f, -26.86f, 26.86f)
                lineToRelative(-2.71f, -0f)
                curveTo(155.3f, 420.12f, 143.26f, 408.08f, 143.26f, 393.26f)
                close()
            }
        }.build()

        return _OpenInNew!!
    }

@Suppress("ObjectPropertyName")
private var _OpenInNew: ImageVector? = null

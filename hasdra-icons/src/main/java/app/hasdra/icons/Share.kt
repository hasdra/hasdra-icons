package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Share: ImageVector
    get() {
        if (_Share != null) {
            return _Share!!
        }
        _Share = ImageVector.Builder(
            name = "Share",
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
                moveTo(91.98f, 245.68f)
                lineToRelative(103.17f, -34.43f)
                curveToRelative(46.33f, -15.44f, 71.5f, 9.84f, 56.17f, 56.16f)
                lineToRelative(-34.43f, 103.18f)
                curveToRelative(-23.11f, 69.43f, -61.09f, 69.43f, -84.19f, 0f)
                lineToRelative(-10.18f, -30.66f)
                lineToRelative(-30.66f, -10.18f)
                curveTo(22.54f, 306.76f, 22.54f, 268.9f, 91.98f, 245.68f)
                close()
            }
        }.build()

        return _Share!!
    }

@Suppress("ObjectPropertyName")
private var _Share: ImageVector? = null

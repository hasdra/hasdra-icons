package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Done: ImageVector
    get() {
        if (_Done != null) {
            return _Done!!
        }
        _Done = ImageVector.Builder(
            name = "Done",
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
            path(
                stroke = SolidColor(Color(0xFF292D32)),
                strokeLineWidth = 67f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(77.56f, 337.47f)
                lineToRelative(68.36f, 64.58f)
                lineToRelative(128.42f, -154.4f)
            }
        }.build()

        return _Done!!
    }

@Suppress("ObjectPropertyName")
private var _Done: ImageVector? = null

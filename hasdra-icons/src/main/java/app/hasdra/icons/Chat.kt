package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Chat: ImageVector
    get() {
        if (_Chat != null) {
            return _Chat!!
        }
        _Chat = ImageVector.Builder(
            name = "Chat",
            defaultWidth = 507.79.dp,
            defaultHeight = 490.4.dp,
            viewportWidth = 507.79f,
            viewportHeight = 490.4f
        ).apply {
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.4f,
                strokeAlpha = 0.4f
            ) {
                moveTo(427.47f, 189.66f)
                verticalLineToRelative(107.01f)
                curveToRelative(0f, 6.95f, -0.27f, 13.64f, -1.07f, 20.06f)
                curveToRelative(-6.15f, 72.22f, -48.69f, 108.07f, -127.06f, 108.07f)
                horizontalLineToRelative(-10.7f)
                curveToRelative(-6.69f, 0f, -13.11f, 3.21f, -17.12f, 8.56f)
                lineToRelative(-32.1f, 42.8f)
                curveToRelative(-14.18f, 18.99f, -37.19f, 18.99f, -51.37f, 0f)
                lineToRelative(-32.1f, -42.8f)
                curveToRelative(-3.47f, -4.55f, -11.23f, -8.56f, -17.12f, -8.56f)
                horizontalLineToRelative(-10.7f)
                curveToRelative(-85.33f, 0f, -128.13f, -21.13f, -128.13f, -128.13f)
                verticalLineToRelative(-107.01f)
                curveToRelative(0f, -78.37f, 36.11f, -120.91f, 108.07f, -127.06f)
                curveToRelative(6.42f, -0.8f, 13.11f, -1.07f, 20.06f, -1.07f)
                horizontalLineToRelative(171.21f)
                quadTo(427.34f, 61.53f, 427.47f, 189.66f)
                close()
            }
            path(
                stroke = SolidColor(Color(0xFF292D32)),
                strokeLineWidth = 57f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(98.36f, 172.36f)
                lineTo(230.41f, 172.36f)
            }
            path(
                stroke = SolidColor(Color(0xFF292D32)),
                strokeLineWidth = 57f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(98.36f, 334.39f)
                lineTo(230.41f, 334.39f)
            }
            path(
                stroke = SolidColor(Color(0xFF292D32)),
                strokeLineWidth = 57f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(197.06f, 253.9f)
                lineTo(329.11f, 253.9f)
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(379.66f, 0f)
                horizontalLineToRelative(-171.2f)
                quadToRelative(-91.06f, 0f, -117.34f, 64.87f)
                curveToRelative(5.42f, -0.99f, 11.05f, -1.77f, 16.95f, -2.27f)
                curveToRelative(6.42f, -0.8f, 13.11f, -1.07f, 20.06f, -1.07f)
                horizontalLineToRelative(171.21f)
                quadToRelative(128f, 0f, 128.13f, 128.13f)
                verticalLineToRelative(107.01f)
                curveToRelative(0f, 6.95f, -0.27f, 13.64f, -1.07f, 20.06f)
                quadToRelative(-2.07f, 24.36f, -9.68f, 43.19f)
                quadToRelative(90.94f, -16.64f, 91.07f, -124.78f)
                verticalLineToRelative(-107.01f)
                quadTo(507.79f, 0.13f, 379.66f, 0f)
                close()
            }
        }.build()

        return _Chat!!
    }

@Suppress("ObjectPropertyName")
private var _Chat: ImageVector? = null

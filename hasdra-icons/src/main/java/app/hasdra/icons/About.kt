package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.About: ImageVector
    get() {
        if (_About != null) {
            return _About!!
        }
        _About = ImageVector.Builder(
            name = "About",
            defaultWidth = 200.dp,
            defaultHeight = 228.9949.dp,
            viewportWidth = 413.59f,
            viewportHeight = 473.55f
        ).apply {
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.4f,
                strokeAlpha = 0.4f
            ) {
                moveTo(413.59f, 163.36f)
                verticalLineToRelative(195.3f)
                curveToRelative(0f, 68.93f, -34.47f, 114.89f, -114.89f, 114.89f)
                horizontalLineTo(114.89f)
                curveTo(34.47f, 473.55f, 0f, 427.59f, 0f, 358.66f)
                verticalLineToRelative(-195.3f)
                curveTo(0f, 94.43f, 34.47f, 48.47f, 114.89f, 48.47f)
                horizontalLineToRelative(183.82f)
                curveToRelative(80.42f, 0f, 114.89f, 45.95f, 114.89f, 114.89f)
                close()
            }
            path(
                stroke = SolidColor(Color(0xFF292D32)),
                strokeLineWidth = 55f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(93.87f, 243.3f)
                lineTo(319.72f, 243.3f)
            }
            path(
                stroke = SolidColor(Color(0xFF292D32)),
                strokeLineWidth = 55f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(93.87f, 331.64f)
                lineTo(176.39f, 331.64f)
            }
            path(
                stroke = SolidColor(Color(0xFF292D32)),
                strokeLineWidth = 55f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(134.04f, 27.5f)
                lineTo(134.04f, 79.5f)
            }
            path(
                stroke = SolidColor(Color(0xFF292D32)),
                strokeLineWidth = 55f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(279.55f, 27.5f)
                lineTo(279.55f, 79.5f)
            }
        }.build()

        return _About!!
    }

@Suppress("ObjectPropertyName")
private var _About: ImageVector? = null

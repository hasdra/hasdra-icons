package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Touch: ImageVector
    get() {
        if (_Touch != null) {
            return _Touch!!
        }
        _Touch = ImageVector.Builder(
            name = "Touch",
            defaultWidth = 430.61.dp,
            defaultHeight = 516.72.dp,
            viewportWidth = 430.61f,
            viewportHeight = 516.72f
        ).apply {
            path(
                stroke = SolidColor(Color(0xFF292D32)),
                strokeLineWidth = 60f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(228.66f, 30f)
                reflectiveCurveToRelative(5.59f, 54.15f, 61.68f, 70.82f)
                reflectiveCurveToRelative(83.74f, 15.16f, 99.66f, 93.98f)
            }
            path(
                stroke = SolidColor(Color(0xFF292D32)),
                strokeLineWidth = 60f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(30f, 376.06f)
                reflectiveCurveToRelative(42.06f, 8.72f, 80.72f, 28.05f)
                curveToRelative(22.16f, 11.08f, 42.44f, 61.49f, 74.27f, 82.61f)
            }
            path(
                stroke = SolidColor(Color(0xFF292D32)),
                strokeLineWidth = 60f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(142.56f, 68.13f)
                reflectiveCurveToRelative(-3.67f, 84.63f, 67.06f, 107.72f)
                curveToRelative(35.37f, 11.55f, 72.66f, -1.49f, 99.71f, 43.2f)
                curveToRelative(22.74f, 37.57f, 8.29f, 88.87f, 91.28f, 94.36f)
            }
            path(
                stroke = SolidColor(Color(0xFF292D32)),
                strokeLineWidth = 60f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(32.13f, 266.83f)
                reflectiveCurveToRelative(10.88f, 38.4f, 81.62f, 61.49f)
                curveToRelative(35.36f, 11.54f, 51.39f, 3.05f, 78.44f, 47.74f)
                curveToRelative(22.74f, 37.57f, 76.17f, 92.28f, 159.16f, 97.77f)
            }
            path(
                stroke = SolidColor(Color(0xFF292D32)),
                strokeLineWidth = 60f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(64.57f, 125.51f)
                reflectiveCurveToRelative(-3.67f, 84.63f, 67.06f, 107.72f)
                curveToRelative(35.37f, 11.55f, 72.66f, -1.49f, 99.71f, 43.2f)
                curveToRelative(12.12f, 20.02f, 33.38f, 63.9f, 70.74f, 89.66f)
                curveToRelative(32.75f, 22.58f, 82.13f, 27.37f, 91.33f, 42.06f)
            }
            path(
                stroke = SolidColor(Color(0xFF292D32)),
                strokeLineWidth = 60f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(45.2f, 457.36f)
                lineTo(62.63f, 473.83f)
            }
        }.build()

        return _Touch!!
    }

@Suppress("ObjectPropertyName")
private var _Touch: ImageVector? = null

package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Recurso53: ImageVector
    get() {
        if (_Recurso53 != null) {
            return _Recurso53!!
        }
        _Recurso53 = ImageVector.Builder(
            name = "Recurso53",
            defaultWidth = 505.63.dp,
            defaultHeight = 505.63.dp,
            viewportWidth = 505.63f,
            viewportHeight = 505.63f
        ).apply {
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.4f,
                strokeAlpha = 0.4f
            ) {
                moveTo(121.48f, 0f)
                lineTo(384.15f, 0f)
                arcTo(121.48f, 121.48f, 0f, isMoreThanHalf = false, isPositiveArc = true, 505.63f, 121.48f)
                lineTo(505.63f, 384.15f)
                arcTo(121.48f, 121.48f, 0f, isMoreThanHalf = false, isPositiveArc = true, 384.15f, 505.63f)
                lineTo(121.48f, 505.63f)
                arcTo(121.48f, 121.48f, 0f, isMoreThanHalf = false, isPositiveArc = true, 0f, 384.15f)
                lineTo(0f, 121.48f)
                arcTo(121.48f, 121.48f, 0f, isMoreThanHalf = false, isPositiveArc = true, 121.48f, 0f)
                close()
            }
            path(
                stroke = SolidColor(Color(0xFF292D32)),
                strokeLineWidth = 63f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(122.77f, 392.79f)
                lineTo(382.86f, 392.79f)
            }
            path(
                stroke = SolidColor(Color(0xFF292D32)),
                strokeLineWidth = 52f,
                strokeLineCap = StrokeCap.Round
            ) {
                moveTo(256.18f, 135.54f)
                curveToRelative(44.79f, 0f, 81.1f, 36.31f, 81.1f, 81.1f)
                reflectiveCurveToRelative(-36.31f, 81.1f, -81.1f, 81.1f)
                curveToRelative(-28f, 0f, -52.68f, -14.18f, -67.25f, -35.75f)
                curveToRelative(-8.74f, -12.95f, -13.85f, -28.55f, -13.85f, -45.35f)
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(243.28f, 204.01f)
                lineToRelative(-69.91f, -58.71f)
                curveToRelative(-6.75f, -5.66f, -6.68f, -16.06f, 0.14f, -21.64f)
                lineToRelative(69.91f, -57.15f)
                curveToRelative(9.18f, -7.51f, 22.95f, -0.98f, 22.95f, 10.88f)
                verticalLineToRelative(115.86f)
                curveTo(266.37f, 205.19f, 252.43f, 211.69f, 243.28f, 204.01f)
                close()
            }
        }.build()

        return _Recurso53!!
    }

@Suppress("ObjectPropertyName")
private var _Recurso53: ImageVector? = null

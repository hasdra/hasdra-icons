package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.ViewList: ImageVector
    get() {
        if (_ViewList != null) {
            return _ViewList!!
        }
        _ViewList = ImageVector.Builder(
            name = "ViewList",
            defaultWidth = 476.14.dp,
            defaultHeight = 476.14.dp,
            viewportWidth = 476.14f,
            viewportHeight = 476.14f
        ).apply {
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.4f,
                strokeAlpha = 0.4f
            ) {
                moveTo(337.82f, 0f)
                horizontalLineToRelative(-199.5f)
                curveTo(51.66f, 0f, 0f, 51.66f, 0f, 138.32f)
                verticalLineToRelative(199.5f)
                curveToRelative(0f, 86.66f, 51.66f, 138.32f, 138.32f, 138.32f)
                horizontalLineToRelative(199.5f)
                curveToRelative(86.66f, 0f, 138.32f, -51.66f, 138.32f, -138.32f)
                verticalLineToRelative(-199.5f)
                curveTo(476.14f, 51.66f, 424.48f, 0f, 337.82f, 0f)
                close()
            }
            path(
                stroke = SolidColor(Color(0xFF292D32)),
                strokeLineWidth = 54f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(243.9f, 140.48f)
                lineTo(362.51f, 140.48f)
            }
            path(
                stroke = SolidColor(Color(0xFF292D32)),
                strokeLineWidth = 54f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(113.63f, 348.9f)
                lineTo(362.51f, 348.9f)
            }
            path(
                stroke = SolidColor(Color(0xFF292D32)),
                strokeLineWidth = 54f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(113.63f, 251.89f)
                lineTo(362.51f, 251.89f)
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(131.86f, 140.48f)
                moveToRelative(-51.25f, 0f)
                arcToRelative(51.25f, 51.25f, 0f, isMoreThanHalf = true, isPositiveArc = true, 102.5f, 0f)
                arcToRelative(51.25f, 51.25f, 0f, isMoreThanHalf = true, isPositiveArc = true, -102.5f, 0f)
            }
        }.build()

        return _ViewList!!
    }

@Suppress("ObjectPropertyName")
private var _ViewList: ImageVector? = null

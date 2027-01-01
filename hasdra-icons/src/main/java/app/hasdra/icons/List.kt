package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.List: ImageVector
    get() {
        if (_List != null) {
            return _List!!
        }
        _List = ImageVector.Builder(
            name = "List",
            defaultWidth = 200.dp,
            defaultHeight = 200.dp,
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
                moveTo(244.13f, 136.06f)
                lineTo(362.74f, 136.06f)
            }
            path(
                stroke = SolidColor(Color(0xFF292D32)),
                strokeLineWidth = 54f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(244.13f, 335.08f)
                lineTo(362.74f, 335.08f)
            }
            path(
                stroke = SolidColor(Color(0xFF292D32)),
                strokeLineWidth = 54f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(244.13f, 238.07f)
                lineTo(362.74f, 238.07f)
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(131.86f, 136.06f)
                moveToRelative(-41.68f, 0f)
                arcToRelative(41.68f, 41.68f, 0f, isMoreThanHalf = true, isPositiveArc = true, 83.36f, 0f)
                arcToRelative(41.68f, 41.68f, 0f, isMoreThanHalf = true, isPositiveArc = true, -83.36f, 0f)
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(131.86f, 238.07f)
                moveToRelative(-41.68f, 0f)
                arcToRelative(41.68f, 41.68f, 0f, isMoreThanHalf = true, isPositiveArc = true, 83.36f, 0f)
                arcToRelative(41.68f, 41.68f, 0f, isMoreThanHalf = true, isPositiveArc = true, -83.36f, 0f)
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(131.86f, 340.07f)
                moveToRelative(-41.68f, 0f)
                arcToRelative(41.68f, 41.68f, 0f, isMoreThanHalf = true, isPositiveArc = true, 83.36f, 0f)
                arcToRelative(41.68f, 41.68f, 0f, isMoreThanHalf = true, isPositiveArc = true, -83.36f, 0f)
            }
        }.build()

        return _List!!
    }

@Suppress("ObjectPropertyName")
private var _List: ImageVector? = null

package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Colorize: ImageVector
    get() {
        if (_Colorize != null) {
            return _Colorize!!
        }
        _Colorize = ImageVector.Builder(
            name = "Colorize",
            defaultWidth = 506.4.dp,
            defaultHeight = 511.53.dp,
            viewportWidth = 506.4f,
            viewportHeight = 511.53f
        ).apply {
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(54.6f, 349.13f)
                lineTo(106.76f, 349.13f)
                arcTo(54.6f, 54.6f, 0f, isMoreThanHalf = false, isPositiveArc = true, 161.36f, 403.73f)
                lineTo(161.36f, 455.89f)
                arcTo(54.6f, 54.6f, 0f, isMoreThanHalf = false, isPositiveArc = true, 106.76f, 510.49f)
                lineTo(54.6f, 510.49f)
                arcTo(54.6f, 54.6f, 0f, isMoreThanHalf = false, isPositiveArc = true, 0f, 455.89f)
                lineTo(0f, 403.73f)
                arcTo(54.6f, 54.6f, 0f, isMoreThanHalf = false, isPositiveArc = true, 54.6f, 349.13f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.4f,
                strokeAlpha = 0.4f
            ) {
                moveTo(35.3f, 0f)
                lineTo(126.06f, 0f)
                arcTo(35.3f, 35.3f, 0f, isMoreThanHalf = false, isPositiveArc = true, 161.36f, 35.3f)
                lineTo(161.36f, 269.36f)
                arcTo(35.3f, 35.3f, 0f, isMoreThanHalf = false, isPositiveArc = true, 126.06f, 304.66f)
                lineTo(35.3f, 304.66f)
                arcTo(35.3f, 35.3f, 0f, isMoreThanHalf = false, isPositiveArc = true, 0f, 269.36f)
                lineTo(0f, 35.3f)
                arcTo(35.3f, 35.3f, 0f, isMoreThanHalf = false, isPositiveArc = true, 35.3f, 0f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(506.4f, 385.46f)
                lineTo(506.4f, 476.22f)
                arcTo(35.3f, 35.3f, 0f, isMoreThanHalf = false, isPositiveArc = true, 471.1f, 511.52f)
                lineTo(237.04f, 511.52f)
                arcTo(35.3f, 35.3f, 0f, isMoreThanHalf = false, isPositiveArc = true, 201.74f, 476.22f)
                lineTo(201.74f, 385.46f)
                arcTo(35.3f, 35.3f, 0f, isMoreThanHalf = false, isPositiveArc = true, 237.04f, 350.16f)
                lineTo(471.1f, 350.16f)
                arcTo(35.3f, 35.3f, 0f, isMoreThanHalf = false, isPositiveArc = true, 506.4f, 385.46f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.4f,
                strokeAlpha = 0.4f
            ) {
                moveTo(506.4f, 178.59f)
                lineTo(506.4f, 269.35f)
                arcTo(35.3f, 35.3f, 0f, isMoreThanHalf = false, isPositiveArc = true, 471.1f, 304.65f)
                lineTo(237.04f, 304.65f)
                arcTo(35.3f, 35.3f, 0f, isMoreThanHalf = false, isPositiveArc = true, 201.74f, 269.35f)
                lineTo(201.74f, 178.59f)
                arcTo(35.3f, 35.3f, 0f, isMoreThanHalf = false, isPositiveArc = true, 237.04f, 143.29f)
                lineTo(471.1f, 143.29f)
                arcTo(35.3f, 35.3f, 0f, isMoreThanHalf = false, isPositiveArc = true, 506.4f, 178.59f)
                close()
            }
        }.build()

        return _Colorize!!
    }

@Suppress("ObjectPropertyName")
private var _Colorize: ImageVector? = null

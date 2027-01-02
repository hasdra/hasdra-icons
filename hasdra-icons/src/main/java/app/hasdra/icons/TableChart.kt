package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.TableChart: ImageVector
    get() {
        if (_TableChart != null) {
            return _TableChart!!
        }
        _TableChart = ImageVector.Builder(
            name = "TableChart",
            defaultWidth = 480.04.dp,
            defaultHeight = 481.25.dp,
            viewportWidth = 480.04f,
            viewportHeight = 481.25f
        ).apply {
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.4f,
                strokeAlpha = 0.4f
            ) {
                moveTo(480.04f, 130.07f)
                verticalLineToRelative(221.11f)
                curveToRelative(0f, 78.04f, -40f, 130.07f, -133.34f, 130.07f)
                horizontalLineToRelative(-213.35f)
                curveToRelative(-93.35f, 0f, -133.35f, -52.03f, -133.35f, -130.07f)
                verticalLineToRelative(-221.11f)
                curveToRelative(0f, -78.04f, 40f, -130.07f, 133.35f, -130.07f)
                horizontalLineToRelative(213.35f)
                curveTo(440.04f, 0f, 480.04f, 52.03f, 480.04f, 130.07f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(152.84f, 73.51f)
                lineTo(152.84f, 73.51f)
                arcTo(28.42f, 28.42f, 0f, isMoreThanHalf = false, isPositiveArc = true, 181.26f, 101.93f)
                lineTo(181.26f, 379.32f)
                arcTo(28.42f, 28.42f, 0f, isMoreThanHalf = false, isPositiveArc = true, 152.84f, 407.74f)
                lineTo(152.84f, 407.74f)
                arcTo(28.42f, 28.42f, 0f, isMoreThanHalf = false, isPositiveArc = true, 124.42f, 379.32f)
                lineTo(124.42f, 101.93f)
                arcTo(28.42f, 28.42f, 0f, isMoreThanHalf = false, isPositiveArc = true, 152.84f, 73.51f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(327.21f, 73.51f)
                lineTo(327.21f, 73.51f)
                arcTo(28.42f, 28.42f, 0f, isMoreThanHalf = false, isPositiveArc = true, 355.63f, 101.93f)
                lineTo(355.63f, 379.32f)
                arcTo(28.42f, 28.42f, 0f, isMoreThanHalf = false, isPositiveArc = true, 327.21f, 407.74f)
                lineTo(327.21f, 407.74f)
                arcTo(28.42f, 28.42f, 0f, isMoreThanHalf = false, isPositiveArc = true, 298.79f, 379.32f)
                lineTo(298.79f, 101.93f)
                arcTo(28.42f, 28.42f, 0f, isMoreThanHalf = false, isPositiveArc = true, 327.21f, 73.51f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(72.9f, 327.81f)
                lineTo(72.9f, 327.81f)
                arcTo(28.42f, 28.42f, 0f, isMoreThanHalf = false, isPositiveArc = true, 101.32f, 299.39f)
                lineTo(378.71f, 299.39f)
                arcTo(28.42f, 28.42f, 0f, isMoreThanHalf = false, isPositiveArc = true, 407.13f, 327.81f)
                lineTo(407.13f, 327.81f)
                arcTo(28.42f, 28.42f, 0f, isMoreThanHalf = false, isPositiveArc = true, 378.71f, 356.23f)
                lineTo(101.32f, 356.23f)
                arcTo(28.42f, 28.42f, 0f, isMoreThanHalf = false, isPositiveArc = true, 72.9f, 327.81f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(72.91f, 153.44f)
                lineTo(72.91f, 153.44f)
                arcTo(28.42f, 28.42f, 135f, isMoreThanHalf = false, isPositiveArc = true, 101.33f, 125.02f)
                lineTo(378.72f, 125.02f)
                arcTo(28.42f, 28.42f, 0f, isMoreThanHalf = false, isPositiveArc = true, 407.14f, 153.44f)
                lineTo(407.14f, 153.44f)
                arcTo(28.42f, 28.42f, 0f, isMoreThanHalf = false, isPositiveArc = true, 378.72f, 181.86f)
                lineTo(101.33f, 181.86f)
                arcTo(28.42f, 28.42f, 45f, isMoreThanHalf = false, isPositiveArc = true, 72.91f, 153.44f)
                close()
            }
        }.build()

        return _TableChart!!
    }

@Suppress("ObjectPropertyName")
private var _TableChart: ImageVector? = null

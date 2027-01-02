package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Check: ImageVector
    get() {
        if (_Check != null) {
            return _Check!!
        }
        _Check = ImageVector.Builder(
            name = "Check",
            defaultWidth = 498.16.dp,
            defaultHeight = 512.dp,
            viewportWidth = 498.16f,
            viewportHeight = 512f
        ).apply {
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.4f,
                strokeAlpha = 0.4f
            ) {
                moveTo(498.16f, 138.38f)
                verticalLineToRelative(235.24f)
                curveToRelative(0f, 83.03f, -41.51f, 138.38f, -138.38f, 138.38f)
                horizontalLineToRelative(-221.4f)
                curveTo(41.51f, 512f, 0f, 456.65f, 0f, 373.62f)
                verticalLineToRelative(-235.24f)
                curveTo(0f, 55.35f, 41.51f, 0f, 138.38f, 0f)
                horizontalLineToRelative(221.4f)
                curveTo(456.65f, 0f, 498.16f, 55.35f, 498.16f, 138.38f)
                close()
            }
            path(
                stroke = SolidColor(Color(0xFF292D32)),
                strokeLineWidth = 67f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(103.31f, 266.44f)
                lineToRelative(82.15f, 77.61f)
                curveToRelative(10.36f, 9.79f, 26.83f, 8.8f, 35.95f, -2.16f)
                lineToRelative(173.44f, -208.52f)
            }
        }.build()

        return _Check!!
    }

@Suppress("ObjectPropertyName")
private var _Check: ImageVector? = null

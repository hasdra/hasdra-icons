package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.OpenInNew1: ImageVector
    get() {
        if (_OpenInNew1 != null) {
            return _OpenInNew1!!
        }
        _OpenInNew1 = ImageVector.Builder(
            name = "OpenInNew1",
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
                strokeLineWidth = 60f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(348.78f, 191.35f)
                curveToRelative(15.55f, 20.77f, 24.75f, 46.56f, 24.75f, 74.5f)
                curveToRelative(0f, 68.74f, -55.72f, 124.46f, -124.45f, 124.46f)
                reflectiveCurveToRelative(-124.45f, -55.72f, -124.45f, -124.46f)
                curveToRelative(0f, -27.14f, 8.69f, -52.25f, 23.43f, -72.7f)
            }
            path(
                stroke = SolidColor(Color(0xFF292D32)),
                strokeLineWidth = 60f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(249.08f, 234.62f)
                lineTo(249.08f, 121.69f)
            }
        }.build()

        return _OpenInNew1!!
    }

@Suppress("ObjectPropertyName")
private var _OpenInNew1: ImageVector? = null

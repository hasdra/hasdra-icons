package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.ArrowTop: ImageVector
    get() {
        if (_ArrowTop != null) {
            return _ArrowTop!!
        }
        _ArrowTop = ImageVector.Builder(
            name = "ArrowTop",
            defaultWidth = 200.dp,
            defaultHeight = 109.18423.dp,
            viewportWidth = 459.81f,
            viewportHeight = 251.02f
        ).apply {
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.4f,
                strokeAlpha = 0.4f
            ) {
                moveTo(115.64f, 85.15f)
                lineToRelative(124.48f, 165.87f)
                horizontalLineToRelative(184.26f)
                curveToRelative(31.53f, 0f, 47.3f, -38.1f, 24.96f, -60.44f)
                lineTo(279.2f, 20.45f)
                curveToRelative(-27.26f, -27.26f, -71.6f, -27.26f, -98.86f, 0f)
                lineToRelative(-64.7f, 64.7f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(35.53f, 251.02f)
                horizontalLineToRelative(204.62f)
                lineTo(115.68f, 85.15f)
                lineTo(10.24f, 190.58f)
                curveToRelative(-22.01f, 22.34f, -6.24f, 60.44f, 25.29f, 60.44f)
                close()
            }
        }.build()

        return _ArrowTop!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTop: ImageVector? = null

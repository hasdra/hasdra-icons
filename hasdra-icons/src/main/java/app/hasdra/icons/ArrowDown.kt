package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.ArrowDown: ImageVector
    get() {
        if (_ArrowDown != null) {
            return _ArrowDown!!
        }
        _ArrowDown = ImageVector.Builder(
            name = "ArrowDown",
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
                moveTo(344.17f, 165.87f)
                lineTo(219.69f, 0f)
                horizontalLineTo(35.43f)
                curveTo(3.9f, 0f, -11.86f, 38.1f, 10.47f, 60.44f)
                lineToRelative(170.13f, 170.14f)
                curveToRelative(27.26f, 27.26f, 71.6f, 27.26f, 98.86f, 0f)
                lineToRelative(64.7f, -64.7f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(424.27f, 0f)
                horizontalLineToRelative(-204.62f)
                lineToRelative(124.48f, 165.87f)
                lineToRelative(105.43f, -105.43f)
                curveToRelative(22.01f, -22.34f, 6.24f, -60.44f, -25.29f, -60.44f)
                close()
            }
        }.build()

        return _ArrowDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDown: ImageVector? = null

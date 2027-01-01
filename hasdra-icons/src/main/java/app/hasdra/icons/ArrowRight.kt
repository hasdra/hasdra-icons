package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.ArrowRight: ImageVector
    get() {
        if (_ArrowRight != null) {
            return _ArrowRight!!
        }
        _ArrowRight = ImageVector.Builder(
            name = "ArrowRight",
            defaultWidth = 171.97539.dp,
            defaultHeight = 200.dp,
            viewportWidth = 395.38f,
            viewportHeight = 459.81f
        ).apply {
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.4f,
                strokeAlpha = 0.4f
            ) {
                moveTo(374.93f, 180.34f)
                lineToRelative(-64.7f, -64.7f)
                lineToRelative(-0.02f, 0.02f)
                lineTo(204.8f, 10.24f)
                curveToRelative(-22.34f, -22.01f, -60.43f, -6.24f, -60.43f, 25.29f)
                verticalLineToRelative(388.84f)
                curveToRelative(0f, 31.53f, 38.1f, 47.3f, 60.43f, 24.96f)
                lineToRelative(170.14f, -170.13f)
                curveToRelative(27.26f, -27.26f, 27.26f, -71.6f, 0f, -98.86f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(38.56f, 184.28f)
                horizontalLineToRelative(105.8f)
                verticalLineToRelative(111.75f)
                horizontalLineTo(38.56f)
                curveToRelative(-21.28f, 0f, -38.56f, -17.28f, -38.56f, -38.56f)
                verticalLineToRelative(-34.62f)
                curveToRelative(0f, -21.28f, 17.28f, -38.56f, 38.56f, -38.56f)
                close()
            }
        }.build()

        return _ArrowRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRight: ImageVector? = null

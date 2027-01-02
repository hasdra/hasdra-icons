package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Save: ImageVector
    get() {
        if (_Save != null) {
            return _Save!!
        }
        _Save = ImageVector.Builder(
            name = "Save",
            defaultWidth = 496.38.dp,
            defaultHeight = 483.52.dp,
            viewportWidth = 496.38f,
            viewportHeight = 483.52f
        ).apply {
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.5f,
                strokeAlpha = 0.5f
            ) {
                moveTo(316.79f, 0f)
                horizontalLineTo(48.45f)
                curveTo(21.69f, 0f, 0f, 21.69f, 0f, 48.45f)
                verticalLineToRelative(386.62f)
                curveToRelative(0f, 26.76f, 21.69f, 48.45f, 48.45f, 48.45f)
                horizontalLineToRelative(399.47f)
                curveToRelative(26.76f, 0f, 48.46f, -21.69f, 48.46f, -48.45f)
                verticalLineToRelative(-255.48f)
                curveToRelative(0f, -17.98f, -7.14f, -35.22f, -19.86f, -47.93f)
                lineToRelative(-111.8f, -111.8f)
                curveTo(352.01f, 7.14f, 334.76f, 0f, 316.79f, 0f)
                horizontalLineTo(316.79f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(394.08f, 350.92f)
                verticalLineToRelative(132.59f)
                horizontalLineTo(102.5f)
                verticalLineToRelative(-132.59f)
                curveToRelative(0f, -20.67f, 16.77f, -37.45f, 37.44f, -37.45f)
                horizontalLineToRelative(216.69f)
                curveTo(377.29f, 313.47f, 394.08f, 330.25f, 394.08f, 350.92f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(101f, 136.64f)
                verticalLineToRelative(-66.12f)
                quadToRelative(0f, -28.2f, 28.2f, -28.2f)
                horizontalLineToRelative(78.59f)
                quadToRelative(28.2f, 0f, 28.2f, 28.2f)
                verticalLineToRelative(66.12f)
                quadToRelative(0f, 28.2f, -28.2f, 28.2f)
                horizontalLineToRelative(-78.59f)
                quadTo(101f, 164.84f, 101f, 136.64f)
                close()
            }
        }.build()

        return _Save!!
    }

@Suppress("ObjectPropertyName")
private var _Save: ImageVector? = null

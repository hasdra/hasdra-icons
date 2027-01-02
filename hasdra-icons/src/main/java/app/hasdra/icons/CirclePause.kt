package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.CirclePause: ImageVector
    get() {
        if (_CirclePause != null) {
            return _CirclePause!!
        }
        _CirclePause = ImageVector.Builder(
            name = "CirclePause",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f
        ).apply {
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.5f,
                strokeAlpha = 0.5f
            ) {
                moveTo(256f, 256f)
                moveToRelative(-256f, 0f)
                arcToRelative(256f, 256f, 0f, isMoreThanHalf = true, isPositiveArc = true, 512f, 0f)
                arcToRelative(256f, 256f, 0f, isMoreThanHalf = true, isPositiveArc = true, -512f, 0f)
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(215.61f, 131.24f)
                lineToRelative(-35.03f, -24.58f)
                curveToRelative(-19.27f, -13.53f, -45.79f, 0.26f, -45.79f, 23.8f)
                verticalLineToRelative(251.08f)
                curveToRelative(0f, 22.83f, 25.1f, 36.76f, 44.47f, 24.68f)
                lineToRelative(34.17f, -21.3f)
                curveToRelative(14.05f, -8.76f, 22.59f, -24.15f, 22.59f, -40.71f)
                verticalLineToRelative(-173.7f)
                curveTo(236.02f, 154.88f, 228.4f, 140.22f, 215.61f, 131.24f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(304.49f, 131.24f)
                lineToRelative(35.02f, -24.58f)
                curveToRelative(19.27f, -13.53f, 45.79f, 0.26f, 45.79f, 23.8f)
                verticalLineToRelative(251.08f)
                curveToRelative(0f, 22.83f, -25.09f, 36.76f, -44.47f, 24.68f)
                lineToRelative(-34.16f, -21.3f)
                curveToRelative(-14.06f, -8.76f, -22.6f, -24.15f, -22.6f, -40.71f)
                verticalLineToRelative(-173.7f)
                curveTo(284.07f, 154.88f, 291.69f, 140.22f, 304.49f, 131.24f)
                close()
            }
        }.build()

        return _CirclePause!!
    }

@Suppress("ObjectPropertyName")
private var _CirclePause: ImageVector? = null

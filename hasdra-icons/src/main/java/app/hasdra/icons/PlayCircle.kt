package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.PlayCircle: ImageVector
    get() {
        if (_PlayCircle != null) {
            return _PlayCircle!!
        }
        _PlayCircle = ImageVector.Builder(
            name = "PlayCircle",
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
                moveTo(288.28f, 187.69f)
                verticalLineToRelative(146.15f)
                curveToRelative(0f, 13.29f, 14.61f, 21.4f, 25.89f, 14.37f)
                lineToRelative(91.97f, -57.34f)
                curveToRelative(18.98f, -11.83f, 19.72f, -39.18f, 1.42f, -52.03f)
                lineToRelative(-92.62f, -65.01f)
                curveTo(303.72f, 165.96f, 288.28f, 173.98f, 288.28f, 187.69f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(240.03f, 121.09f)
                lineToRelative(-37.87f, -26.59f)
                curveToRelative(-20.84f, -14.63f, -49.52f, 0.28f, -49.52f, 25.75f)
                verticalLineToRelative(271.51f)
                curveToRelative(0f, 24.69f, 27.14f, 39.75f, 48.09f, 26.69f)
                lineToRelative(36.94f, -23.03f)
                curveToRelative(15.2f, -9.48f, 24.44f, -26.12f, 24.44f, -44.03f)
                verticalLineToRelative(-187.84f)
                curveTo(262.11f, 146.65f, 253.87f, 130.8f, 240.03f, 121.09f)
                close()
            }
        }.build()

        return _PlayCircle!!
    }

@Suppress("ObjectPropertyName")
private var _PlayCircle: ImageVector? = null

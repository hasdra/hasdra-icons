package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.AutoAwesome: ImageVector
    get() {
        if (_AutoAwesome != null) {
            return _AutoAwesome!!
        }
        _AutoAwesome = ImageVector.Builder(
            name = "AutoAwesome",
            defaultWidth = 480.48.dp,
            defaultHeight = 508.99.dp,
            viewportWidth = 480.48f,
            viewportHeight = 508.99f
        ).apply {
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.4f,
                strokeAlpha = 0.4f
            ) {
                moveTo(366.24f, 205f)
                curveToRelative(-52.09f, 0f, -94.31f, -42.22f, -94.31f, -94.3f)
                verticalLineTo(44.19f)
                curveToRelative(0f, -22.63f, -18.34f, -40.97f, -40.96f, -40.97f)
                horizontalLineToRelative(-102.38f)
                curveTo(57.57f, 3.22f, 0f, 60.79f, 0f, 131.81f)
                verticalLineToRelative(248.58f)
                curveToRelative(0f, 71.02f, 57.57f, 128.6f, 128.59f, 128.6f)
                horizontalLineToRelative(223.3f)
                curveToRelative(71.02f, 0f, 128.59f, -57.58f, 128.59f, -128.6f)
                verticalLineToRelative(-134.42f)
                curveToRelative(0f, -22.63f, -18.34f, -40.97f, -40.97f, -40.97f)
                horizontalLineTo(366.24f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(336.33f, 4.93f)
                curveToRelative(-10.37f, -10.37f, -28.33f, -3.29f, -28.33f, 11.12f)
                verticalLineToRelative(88.26f)
                curveToRelative(0f, 36.92f, 31.36f, 67.52f, 69.55f, 67.52f)
                curveToRelative(24.02f, 0.25f, 57.4f, 0.25f, 85.98f, 0.25f)
                curveToRelative(14.41f, 0f, 22f, -16.94f, 11.88f, -27.05f)
                curveTo(439f, 108.36f, 373.75f, 42.35f, 336.33f, 4.93f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(73.12f, 420.85f)
                horizontalLineToRelative(202.32f)
                curveToRelative(18.4f, 0f, 29.62f, -20.22f, 19.89f, -35.83f)
                lineToRelative(-95.17f, -152.66f)
                curveToRelative(-8.88f, -14.25f, -29.42f, -14.81f, -39.07f, -1.07f)
                lineToRelative(-107.15f, 152.66f)
                curveTo(43.04f, 399.48f, 54.15f, 420.85f, 73.12f, 420.85f)
                close()
            }
        }.build()

        return _AutoAwesome!!
    }

@Suppress("ObjectPropertyName")
private var _AutoAwesome: ImageVector? = null

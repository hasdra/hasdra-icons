package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Info: ImageVector
    get() {
        if (_Info != null) {
            return _Info!!
        }
        _Info = ImageVector.Builder(
            name = "Info",
            defaultWidth = 480.48.dp,
            defaultHeight = 508.99.dp,
            viewportWidth = 480.48f,
            viewportHeight = 508.99f
        ).apply {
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
                moveTo(120.51f, 443.82f)
                quadToRelative(-3.27f, -0.98f, -4.41f, -3.59f)
                reflectiveQuadToRelative(-1.14f, -8.5f)
                verticalLineToRelative(-29.07f)
                quadToRelative(0f, -7.18f, 3.26f, -10.13f)
                quadToRelative(3.27f, -2.93f, 11.11f, -2.93f)
                horizontalLineToRelative(37.24f)
                quadToRelative(6.86f, 0f, 9.8f, 0.81f)
                quadToRelative(2.94f, 0.82f, 3.92f, 3.43f)
                quadToRelative(0.98f, 2.62f, 0.98f, 8.82f)
                verticalLineToRelative(29.07f)
                quadToRelative(0f, 5.88f, -1.14f, 8.5f)
                quadToRelative(-1.15f, 2.61f, -4.41f, 3.59f)
                quadToRelative(-3.27f, 0.98f, -9.8f, 0.98f)
                horizontalLineToRelative(-35.61f)
                quadTo(123.77f, 444.8f, 120.51f, 443.82f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(113.54f, 350.89f)
                lineToRelative(-31.79f, -158.12f)
                curveToRelative(-1.89f, -9.39f, 5.29f, -18.16f, 14.86f, -18.16f)
                horizontalLineToRelative(115.86f)
                curveToRelative(10.01f, 0f, 17.27f, 9.53f, 14.62f, 19.18f)
                lineToRelative(-43.46f, 158.13f)
                curveToRelative(-1.81f, 6.58f, -7.79f, 11.14f, -14.62f, 11.14f)
                horizontalLineToRelative(-40.6f)
                curveTo(121.19f, 363.06f, 114.97f, 357.97f, 113.54f, 350.89f)
                close()
            }
        }.build()

        return _Info!!
    }

@Suppress("ObjectPropertyName")
private var _Info: ImageVector? = null

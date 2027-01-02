package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.LocalShipping: ImageVector
    get() {
        if (_LocalShipping != null) {
            return _LocalShipping!!
        }
        _LocalShipping = ImageVector.Builder(
            name = "LocalShipping",
            defaultWidth = 451.45.dp,
            defaultHeight = 472.15.dp,
            viewportWidth = 451.45f,
            viewportHeight = 472.15f
        ).apply {
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(144.97f, 440.96f)
                curveToRelative(39.62f, 20.8f, 59.44f, 31.19f, 80.75f, 31.19f)
                verticalLineToRelative(-225.72f)
                lineTo(14.4f, 135.21f)
                quadToRelative(-0.47f, 0.75f, -0.92f, 1.51f)
                curveTo(0f, 159.62f, 0f, 188.12f, 0f, 245.11f)
                verticalLineToRelative(2.64f)
                curveToRelative(0f, 56.99f, 0f, 85.49f, 13.48f, 108.39f)
                curveToRelative(13.49f, 22.9f, 37.77f, 35.64f, 86.34f, 61.13f)
                lineTo(144.97f, 440.96f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.45f,
                strokeAlpha = 0.45f
            ) {
                moveTo(351.62f, 75.59f)
                lineToRelative(-45.15f, -23.69f)
                curveToRelative(-39.62f, -20.8f, -59.44f, -31.2f, -80.75f, -31.2f)
                reflectiveCurveToRelative(-41.13f, 10.4f, -80.76f, 31.2f)
                lineToRelative(-45.15f, 23.69f)
                curveToRelative(-47.48f, 24.92f, -71.75f, 37.65f, -85.42f, 59.61f)
                lineToRelative(211.33f, 111.23f)
                lineToRelative(211.32f, -111.23f)
                curveTo(423.38f, 113.24f, 399.1f, 100.51f, 351.62f, 75.59f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.3f,
                strokeAlpha = 0.3f
            ) {
                moveTo(437.96f, 136.72f)
                quadToRelative(-0.45f, -0.76f, -0.91f, -1.51f)
                lineToRelative(-211.33f, 111.22f)
                verticalLineToRelative(225.72f)
                curveToRelative(21.32f, 0f, 41.13f, -10.39f, 80.76f, -31.19f)
                lineToRelative(45.15f, -23.69f)
                curveToRelative(48.57f, -25.49f, 72.85f, -38.23f, 86.33f, -61.13f)
                curveToRelative(13.49f, -22.9f, 13.49f, -51.4f, 13.49f, -108.39f)
                verticalLineToRelative(-2.64f)
                curveTo(451.45f, 188.12f, 451.45f, 159.62f, 437.96f, 136.72f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(335.19f, 0f)
                curveToRelative(-30.9f, 0f, -55.94f, 25.04f, -55.94f, 55.94f)
                curveToRelative(0f, 37.29f, 37.29f, 81.85f, 41.76f, 86.7f)
                curveToRelative(6.7f, 7.82f, 18.47f, 8.74f, 26.29f, 2.05f)
                quadToRelative(1.11f, -0.94f, 2.06f, -2.05f)
                curveToRelative(4.47f, -4.85f, 41.76f, -49.41f, 41.76f, -86.7f)
                curveTo(391.12f, 25.04f, 366.08f, 0f, 335.19f, 0f)
                close()
            }
        }.build()

        return _LocalShipping!!
    }

@Suppress("ObjectPropertyName")
private var _LocalShipping: ImageVector? = null

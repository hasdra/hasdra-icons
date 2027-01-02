package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Brush: ImageVector
    get() {
        if (_Brush != null) {
            return _Brush!!
        }
        _Brush = ImageVector.Builder(
            name = "Brush",
            defaultWidth = 458.22.dp,
            defaultHeight = 482.41.dp,
            viewportWidth = 458.22f,
            viewportHeight = 482.41f
        ).apply {
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(168.84f, 422.11f)
                verticalLineToRelative(-36.18f)
                horizontalLineTo(48.24f)
                curveToRelative(-13.27f, 0f, -25.33f, -5.31f, -34.01f, -14.24f)
                curveToRelative(-8.92f, -8.68f, -14.23f, -20.74f, -14.23f, -34f)
                curveToRelative(0f, -24.85f, 19.3f, -45.59f, 43.66f, -48f)
                curveToRelative(1.45f, -0.25f, 2.89f, -0.25f, 4.58f, -0.25f)
                horizontalLineToRelative(361.81f)
                curveToRelative(1.68f, 0f, 3.13f, 0f, 4.58f, 0.25f)
                curveToRelative(11.58f, 0.96f, 21.71f, 6.03f, 29.43f, 13.99f)
                curveToRelative(9.89f, 9.64f, 15.19f, 23.39f, 13.99f, 38.35f)
                curveToRelative(-2.17f, 25.32f, -25.09f, 43.9f, -50.66f, 43.9f)
                horizontalLineToRelative(-117.95f)
                verticalLineToRelative(36.18f)
                curveToRelative(0f, 33.28f, -27.01f, 60.3f, -60.3f, 60.3f)
                reflectiveCurveTo(168.84f, 455.39f, 168.84f, 422.11f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.4f,
                strokeAlpha = 0.4f
            ) {
                moveTo(354.34f, 0f)
                horizontalLineToRelative(-95.03f)
                curveToRelative(-6.76f, 0f, -12.06f, 5.31f, -12.06f, 12.06f)
                verticalLineToRelative(36.18f)
                curveToRelative(0f, 9.89f, -8.2f, 18.09f, -18.09f, 18.09f)
                curveToRelative(-2.17f, 0f, -4.1f, -0.48f, -6.03f, -1.2f)
                curveToRelative(-7f, -2.42f, -12.06f, -9.17f, -12.06f, -16.89f)
                verticalLineTo(12.06f)
                curveToRelative(0f, -6.75f, -5.31f, -12.06f, -12.06f, -12.06f)
                horizontalLineToRelative(-36.42f)
                curveToRelative(-6.76f, 0f, -12.06f, 5.31f, -12.06f, 12.06f)
                verticalLineToRelative(108.54f)
                curveToRelative(0f, 9.89f, -8.21f, 18.09f, -18.1f, 18.09f)
                reflectiveCurveToRelative(-18.09f, -8.2f, -18.09f, -18.09f)
                verticalLineTo(12.06f)
                curveToRelative(0f, -6.51f, -4.82f, -11.58f, -11.33f, -12.06f)
                horizontalLineToRelative(-0.73f)
                curveTo(60.31f, 0.96f, 27.75f, 37.39f, 32.09f, 79.6f)
                lineToRelative(8.93f, 162.81f)
                curveToRelative(0.72f, 12.78f, 11.34f, 22.91f, 24.12f, 22.91f)
                horizontalLineToRelative(328.04f)
                curveToRelative(12.78f, 0f, 23.39f, -10.13f, 24.12f, -22.91f)
                lineToRelative(8.92f, -162.81f)
                curveTo(430.56f, 36.9f, 397.04f, 0f, 354.34f, 0f)
                close()
            }
        }.build()

        return _Brush!!
    }

@Suppress("ObjectPropertyName")
private var _Brush: ImageVector? = null

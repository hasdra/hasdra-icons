package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Palette: ImageVector
    get() {
        if (_Palette != null) {
            return _Palette!!
        }
        _Palette = ImageVector.Builder(
            name = "Palette",
            defaultWidth = 509.42.dp,
            defaultHeight = 512.dp,
            viewportWidth = 509.42f,
            viewportHeight = 512f
        ).apply {
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(128f, 409.6f)
                curveToRelative(0f, 14.14f, -11.46f, 25.6f, -25.6f, 25.6f)
                reflectiveCurveToRelative(-25.6f, -11.46f, -25.6f, -25.6f)
                reflectiveCurveToRelative(11.46f, -25.6f, 25.6f, -25.6f)
                reflectiveCurveTo(128f, 395.46f, 128f, 409.6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.7f,
                strokeAlpha = 0.7f
            ) {
                moveTo(185.54f, 469.39f)
                lineToRelative(101.74f, -101.74f)
                lineToRelative(149.45f, -155.89f)
                curveToRelative(38.97f, -40.64f, 38.29f, -104.97f, -1.52f, -144.78f)
                curveToRelative(-40.41f, -40.41f, -105.93f, -40.41f, -146.34f, 0f)
                lineToRelative(-84.07f, 84.06f)
                verticalLineToRelative(258.56f)
                curveTo(204.8f, 431.92f, 197.66f, 452.57f, 185.54f, 469.39f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.4f,
                strokeAlpha = 0.4f
            ) {
                moveTo(204.8f, 102.4f)
                verticalLineToRelative(307.2f)
                curveToRelative(0f, 56.55f, -45.85f, 102.4f, -102.4f, 102.4f)
                reflectiveCurveTo(0f, 466.15f, 0f, 409.6f)
                verticalLineTo(102.4f)
                curveTo(0f, 45.85f, 45.85f, 0f, 102.4f, 0f)
                reflectiveCurveTo(204.8f, 45.85f, 204.8f, 102.4f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(407.02f, 307.2f)
                horizontalLineToRelative(-62.36f)
                lineToRelative(-159.12f, 162.19f)
                verticalLineToRelative(-0.04f)
                curveToRelative(-18.6f, 25.82f, -48.89f, 42.65f, -83.14f, 42.65f)
                horizontalLineToRelative(304.62f)
                curveToRelative(56.56f, 0f, 102.4f, -45.85f, 102.4f, -102.4f)
                reflectiveCurveTo(463.58f, 307.2f, 407.02f, 307.2f)
                close()
            }
        }.build()

        return _Palette!!
    }

@Suppress("ObjectPropertyName")
private var _Palette: ImageVector? = null

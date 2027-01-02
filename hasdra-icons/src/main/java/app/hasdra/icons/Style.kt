package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Style: ImageVector
    get() {
        if (_Style != null) {
            return _Style!!
        }
        _Style = ImageVector.Builder(
            name = "Style",
            defaultWidth = 457.91.dp,
            defaultHeight = 481.25.dp,
            viewportWidth = 457.91f,
            viewportHeight = 481.25f
        ).apply {
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.4f,
                strokeAlpha = 0.4f
            ) {
                moveTo(361.26f, 177.69f)
                verticalLineToRelative(191.13f)
                curveToRelative(0f, 67.46f, -30.1f, 112.43f, -100.35f, 112.43f)
                horizontalLineTo(100.35f)
                curveToRelative(-70.24f, 0f, -100.35f, -44.97f, -100.35f, -112.43f)
                verticalLineToRelative(-191.13f)
                curveToRelative(0f, -67.45f, 30.11f, -112.42f, 100.35f, -112.42f)
                horizontalLineToRelative(160.56f)
                curveTo(331.16f, 65.27f, 361.26f, 110.24f, 361.26f, 177.69f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(443.24f, 247.27f)
                lineToRelative(-78.05f, -174.46f)
                curveToRelative(-27.55f, -61.58f, -73.39f, -90.33f, -137.51f, -61.65f)
                lineTo(81.11f, 76.73f)
                curveTo(16.99f, 105.42f, 7.88f, 158.77f, 35.42f, 220.34f)
                lineToRelative(78.06f, 174.47f)
                curveToRelative(27.55f, 61.57f, 73.39f, 90.33f, 137.51f, 61.64f)
                lineToRelative(146.57f, -65.57f)
                curveTo(461.68f, 362.19f, 470.79f, 308.85f, 443.24f, 247.27f)
                close()
                moveTo(87.98f, 187.79f)
                curveToRelative(-20.65f, 0f, -37.39f, -16.74f, -37.39f, -37.4f)
                reflectiveCurveToRelative(16.74f, -37.39f, 37.39f, -37.39f)
                reflectiveCurveToRelative(37.39f, 16.74f, 37.39f, 37.39f)
                reflectiveCurveTo(108.63f, 187.79f, 87.98f, 187.79f)
                close()
            }
        }.build()

        return _Style!!
    }

@Suppress("ObjectPropertyName")
private var _Style: ImageVector? = null

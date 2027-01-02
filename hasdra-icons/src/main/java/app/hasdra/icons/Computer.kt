package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Computer: ImageVector
    get() {
        if (_Computer != null) {
            return _Computer!!
        }
        _Computer = ImageVector.Builder(
            name = "Computer",
            defaultWidth = 418.54.dp,
            defaultHeight = 362.73.dp,
            viewportWidth = 418.54f,
            viewportHeight = 362.73f
        ).apply {
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.5f,
                strokeAlpha = 0.5f
            ) {
                moveTo(376.68f, 0f)
                horizontalLineTo(41.85f)
                curveTo(18.83f, 0f, 0f, 18.83f, 0f, 41.85f)
                verticalLineToRelative(195.32f)
                curveToRelative(0f, 23.02f, 18.83f, 41.85f, 41.85f, 41.85f)
                horizontalLineToRelative(334.83f)
                curveToRelative(23.02f, 0f, 41.86f, -18.83f, 41.86f, -41.85f)
                verticalLineTo(41.85f)
                curveTo(418.54f, 18.83f, 399.7f, 0f, 376.68f, 0f)
                close()
                moveTo(237.17f, 237.17f)
                horizontalLineToRelative(-55.8f)
                curveToRelative(-7.71f, 0f, -13.95f, -6.25f, -13.95f, -13.95f)
                reflectiveCurveToRelative(6.24f, -13.95f, 13.95f, -13.95f)
                horizontalLineToRelative(55.8f)
                curveToRelative(7.71f, 0f, 13.95f, 6.25f, 13.95f, 13.95f)
                reflectiveCurveTo(244.88f, 237.17f, 237.17f, 237.17f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(237.17f, 292.98f)
                horizontalLineToRelative(-13.95f)
                verticalLineToRelative(-13.96f)
                horizontalLineToRelative(-27.9f)
                verticalLineToRelative(13.96f)
                horizontalLineToRelative(-13.95f)
                curveToRelative(-30.84f, 0f, -55.81f, 24.97f, -55.81f, 55.8f)
                curveToRelative(0f, 7.67f, 6.28f, 13.95f, 13.95f, 13.95f)
                horizontalLineToRelative(139.52f)
                curveToRelative(7.67f, 0f, 13.95f, -6.28f, 13.95f, -13.95f)
                curveTo(292.98f, 317.95f, 268f, 292.98f, 237.17f, 292.98f)
                close()
            }
        }.build()

        return _Computer!!
    }

@Suppress("ObjectPropertyName")
private var _Computer: ImageVector? = null

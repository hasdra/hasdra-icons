package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Delete: ImageVector
    get() {
        if (_Delete != null) {
            return _Delete!!
        }
        _Delete = ImageVector.Builder(
            name = "Delete",
            defaultWidth = 302.71.dp,
            defaultHeight = 316.01.dp,
            viewportWidth = 302.71f,
            viewportHeight = 316.01f
        ).apply {
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(274.84f, 70.1f)
                curveToRelative(-8.46f, -9.32f, -22.76f, -9.32f, -51.34f, -9.32f)
                horizontalLineTo(78.91f)
                curveToRelative(-28.58f, 0f, -42.88f, 0f, -51.34f, 9.32f)
                curveToRelative(-8.47f, 9.32f, -7.53f, 24.02f, -5.66f, 53.44f)
                lineToRelative(4.98f, 78.11f)
                curveToRelative(3.45f, 54.21f, 5.18f, 81.31f, 22.05f, 97.83f)
                curveToRelative(16.87f, 16.53f, 42.82f, 16.53f, 94.72f, 16.53f)
                horizontalLineToRelative(15.09f)
                curveToRelative(51.9f, 0f, 77.85f, 0f, 94.72f, -16.53f)
                curveToRelative(16.88f, -16.52f, 18.6f, -43.62f, 22.05f, -97.83f)
                lineToRelative(4.98f, -78.11f)
                curveTo(282.37f, 94.12f, 283.31f, 79.42f, 274.84f, 70.1f)
                close()
                moveTo(115.3f, 247.29f)
                curveToRelative(-7.69f, 0.81f, -14.55f, -5.1f, -15.31f, -13.19f)
                lineToRelative(-9.33f, -98.16f)
                curveToRelative(-0.77f, -8.09f, 4.84f, -15.31f, 12.53f, -16.12f)
                curveToRelative(7.68f, -0.81f, 14.54f, 5.1f, 15.31f, 13.19f)
                lineToRelative(9.32f, 98.16f)
                curveTo(128.59f, 239.26f, 122.98f, 246.48f, 115.3f, 247.29f)
                close()
                moveTo(211.75f, 135.94f)
                lineToRelative(-9.32f, 98.16f)
                curveToRelative(-0.77f, 8.09f, -7.63f, 14f, -15.31f, 13.19f)
                curveToRelative(-7.69f, -0.81f, -13.3f, -8.03f, -12.53f, -16.12f)
                lineToRelative(9.33f, -98.16f)
                curveToRelative(0.76f, -8.09f, 7.62f, -14f, 15.31f, -13.19f)
                curveTo(206.91f, 120.63f, 212.52f, 127.85f, 211.75f, 135.94f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(286.42f, 14.4f)
                horizontalLineToRelative(-76.56f)
                curveToRelative(-0.5f, -8.03f, -7.15f, -14.4f, -15.3f, -14.4f)
                horizontalLineToRelative(-86.4f)
                curveToRelative(-8.16f, 0f, -14.81f, 6.37f, -15.3f, 14.4f)
                horizontalLineTo(16.29f)
                curveToRelative(-8.99f, 0f, -16.29f, 7.3f, -16.29f, 16.29f)
                reflectiveCurveToRelative(7.3f, 16.3f, 16.29f, 16.3f)
                horizontalLineToRelative(270.13f)
                curveToRelative(9f, 0f, 16.29f, -7.3f, 16.29f, -16.3f)
                reflectiveCurveTo(295.42f, 14.4f, 286.42f, 14.4f)
                close()
            }
        }.build()

        return _Delete!!
    }

@Suppress("ObjectPropertyName")
private var _Delete: ImageVector? = null

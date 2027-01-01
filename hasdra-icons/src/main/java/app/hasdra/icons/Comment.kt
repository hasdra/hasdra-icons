package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Comment: ImageVector
    get() {
        if (_Comment != null) {
            return _Comment!!
        }
        _Comment = ImageVector.Builder(
            name = "Comment",
            defaultWidth = 199.46722.dp,
            defaultHeight = 200.dp,
            viewportWidth = 516.66f,
            viewportHeight = 518.04f
        ).apply {
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.4f,
                strokeAlpha = 0.4f
            ) {
                moveTo(413.24f, 227.31f)
                verticalLineToRelative(103.44f)
                curveToRelative(0f, 6.72f, -0.26f, 13.19f, -1.03f, 19.39f)
                curveToRelative(-5.95f, 69.82f, -47.06f, 104.47f, -122.83f, 104.47f)
                horizontalLineToRelative(-10.34f)
                curveToRelative(-6.46f, 0f, -12.67f, 3.1f, -16.55f, 8.28f)
                lineToRelative(-31.03f, 41.38f)
                curveToRelative(-13.71f, 18.36f, -35.95f, 18.36f, -49.65f, 0f)
                lineToRelative(-31.03f, -41.38f)
                curveToRelative(-3.36f, -4.4f, -10.86f, -8.28f, -16.55f, -8.28f)
                horizontalLineToRelative(-10.34f)
                curveToRelative(-82.49f, 0f, -123.87f, -20.43f, -123.87f, -123.87f)
                verticalLineToRelative(-103.44f)
                curveToRelative(0f, -75.77f, 34.91f, -116.89f, 104.47f, -122.83f)
                curveToRelative(6.21f, -0.78f, 12.67f, -1.03f, 19.39f, -1.03f)
                horizontalLineToRelative(165.5f)
                curveToRelative(82.49f, 0f, 123.87f, 41.38f, 123.87f, 123.87f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(208.02f, 323.76f)
                curveToRelative(-22.01f, 0f, -39.3f, -17.69f, -39.3f, -39.3f)
                reflectiveCurveToRelative(17.69f, -39.3f, 39.3f, -39.3f)
                reflectiveCurveToRelative(39.3f, 17.69f, 39.3f, 39.3f)
                reflectiveCurveToRelative(-17.29f, 39.3f, -39.3f, 39.3f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(316.83f, 323.76f)
                curveToRelative(-22.01f, 0f, -39.3f, -17.69f, -39.3f, -39.3f)
                reflectiveCurveToRelative(17.69f, -39.3f, 39.3f, -39.3f)
                reflectiveCurveToRelative(39.3f, 17.69f, 39.3f, 39.3f)
                reflectiveCurveToRelative(-17.69f, 39.3f, -39.3f, 39.3f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(98.7f, 323.76f)
                curveToRelative(-22.01f, 0f, -39.3f, -17.69f, -39.3f, -39.3f)
                reflectiveCurveToRelative(17.69f, -39.3f, 39.3f, -39.3f)
                reflectiveCurveToRelative(39.3f, 17.69f, 39.3f, 39.3f)
                reflectiveCurveToRelative(-17.69f, 39.3f, -39.3f, 39.3f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(516.66f, 123.87f)
                verticalLineToRelative(103.44f)
                curveToRelative(0f, 76.03f, -34.91f, 116.89f, -104.47f, 122.83f)
                curveToRelative(0.78f, -6.21f, 1.03f, -12.67f, 1.03f, -19.39f)
                verticalLineToRelative(-103.44f)
                curveToRelative(0f, -82.49f, -41.38f, -123.87f, -123.87f, -123.87f)
                horizontalLineTo(123.84f)
                curveToRelative(-6.72f, 0f, -13.19f, 0.26f, -19.39f, 1.03f)
                curveTo(110.4f, 34.91f, 151.51f, 0f, 227.29f, 0f)
                horizontalLineToRelative(165.5f)
                curveToRelative(82.49f, 0f, 123.87f, 41.38f, 123.87f, 123.87f)
                close()
            }
        }.build()

        return _Comment!!
    }

@Suppress("ObjectPropertyName")
private var _Comment: ImageVector? = null

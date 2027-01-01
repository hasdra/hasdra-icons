package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Go: ImageVector
    get() {
        if (_Go != null) {
            return _Go!!
        }
        _Go = ImageVector.Builder(
            name = "Go",
            defaultWidth = 164.4459.dp,
            defaultHeight = 200.dp,
            viewportWidth = 400.36f,
            viewportHeight = 486.92f
        ).apply {
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.4f,
                strokeAlpha = 0.4f,
                pathFillType = PathFillType.EvenOdd
            ) {
                moveTo(350.31f, 68.3f)
                curveToRelative(26.38f, 0f, 48f, 20.42f, 49.91f, 46.31f)
                lineToRelative(0.14f, 3.73f)
                verticalLineToRelative(250.22f)
                curveToRelative(0f, 26.38f, -20.41f, 48f, -46.31f, 49.91f)
                lineToRelative(-3.73f, 0.14f)
                horizontalLineToRelative(-25.02f)
                verticalLineTo(68.3f)
                horizontalLineToRelative(25.02f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF292D32)),
                pathFillType = PathFillType.EvenOdd
            ) {
                moveTo(256.56f, 0.52f)
                lineTo(41.82f, 36.31f)
                curveTo(17.69f, 40.33f, 0f, 61.21f, 0f, 85.67f)
                verticalLineToRelative(315.57f)
                curveToRelative(0f, 24.46f, 17.69f, 45.34f, 41.82f, 49.36f)
                lineToRelative(214.75f, 35.79f)
                curveToRelative(22.88f, 3.81f, 43.7f, -13.83f, 43.7f, -37.02f)
                verticalLineTo(37.54f)
                curveToRelative(0f, -23.19f, -20.83f, -40.84f, -43.7f, -37.02f)
                close()
                moveTo(187.67f, 280.99f)
                curveToRelative(-20.73f, 0f, -37.53f, -16.8f, -37.53f, -37.53f)
                reflectiveCurveToRelative(16.8f, -37.53f, 37.53f, -37.53f)
                reflectiveCurveToRelative(37.53f, 16.8f, 37.53f, 37.53f)
                reflectiveCurveToRelative(-16.8f, 37.53f, -37.53f, 37.53f)
                close()
            }
        }.build()

        return _Go!!
    }

@Suppress("ObjectPropertyName")
private var _Go: ImageVector? = null

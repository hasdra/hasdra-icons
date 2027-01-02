package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Premium: ImageVector
    get() {
        if (_Premium != null) {
            return _Premium!!
        }
        _Premium = ImageVector.Builder(
            name = "Premium",
            defaultWidth = 511.1.dp,
            defaultHeight = 511.1.dp,
            viewportWidth = 511.1f,
            viewportHeight = 511.1f
        ).apply {
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.5f,
                strokeAlpha = 0.5f,
                pathFillType = PathFillType.EvenOdd
            ) {
                moveTo(60.07f, 357.77f)
                horizontalLineToRelative(390.96f)
                curveToRelative(25.04f, 0f, 45.97f, -19.02f, 48.34f, -43.94f)
                quadToRelative(0.85f, -8.9f, 1.74f, -18.37f)
                lineToRelative(5.86f, -62.24f)
                curveToRelative(4.6f, -48.87f, 6.9f, -73.31f, -1.46f, -83.41f)
                curveToRelative(-4.53f, -5.47f, -10.68f, -8.82f, -17.25f, -9.39f)
                curveToRelative(-12.16f, -1.07f, -27.43f, 16.31f, -57.96f, 51.07f)
                curveToRelative(-15.79f, 17.97f, -23.68f, 26.96f, -32.49f, 28.35f)
                curveToRelative(-4.88f, 0.77f, -9.86f, -0.02f, -14.36f, -2.29f)
                curveToRelative(-8.13f, -4.09f, -13.56f, -15.2f, -24.4f, -37.42f)
                lineToRelative(-57.16f, -117.14f)
                curveTo(281.39f, 21f, 271.14f, 0f, 255.55f, 0f)
                reflectiveCurveToRelative(-25.84f, 21f, -46.33f, 62.99f)
                lineToRelative(-57.17f, 117.14f)
                curveToRelative(-10.84f, 22.22f, -16.26f, 33.33f, -24.4f, 37.42f)
                curveToRelative(-4.5f, 2.27f, -9.47f, 3.06f, -14.35f, 2.29f)
                curveToRelative(-8.81f, -1.39f, -16.71f, -10.38f, -32.5f, -28.35f)
                curveToRelative(-30.53f, -34.76f, -45.8f, -52.14f, -57.95f, -51.07f)
                curveToRelative(-6.58f, 0.57f, -12.73f, 3.92f, -17.25f, 9.39f)
                curveToRelative(-8.37f, 10.1f, -6.07f, 34.54f, -1.46f, 83.41f)
                lineToRelative(5.85f, 62.24f)
                quadToRelative(0.89f, 9.47f, 1.74f, 18.37f)
                curveTo(14.1f, 338.75f, 35.03f, 357.77f, 60.07f, 357.77f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(290.3f, 511.1f)
                curveToRelative(90.59f, 0f, 135.89f, 0f, 166.11f, -30.91f)
                curveToRelative(18.76f, -19.2f, 27.74f, -29.83f, 34.16f, -65.68f)
                curveToRelative(2.92f, -16.32f, -9.64f, -31.32f, -26.22f, -31.32f)
                horizontalLineTo(46.75f)
                curveToRelative(-16.58f, 0f, -29.14f, 15f, -26.22f, 31.32f)
                curveToRelative(6.42f, 35.85f, 15.39f, 46.48f, 34.15f, 65.68f)
                curveToRelative(30.23f, 30.91f, 75.52f, 30.91f, 166.11f, 30.91f)
                horizontalLineTo(290.3f)
                close()
            }
        }.build()

        return _Premium!!
    }

@Suppress("ObjectPropertyName")
private var _Premium: ImageVector? = null

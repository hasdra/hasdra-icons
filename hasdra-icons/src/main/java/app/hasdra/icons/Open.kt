package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Open: ImageVector
    get() {
        if (_Open != null) {
            return _Open!!
        }
        _Open = ImageVector.Builder(
            name = "Open",
            defaultWidth = 189.99959.dp,
            defaultHeight = 200.dp,
            viewportWidth = 453.89f,
            viewportHeight = 477.78f
        ).apply {
            path(
                fill = SolidColor(Color(0xFF292D32)),
                pathFillType = PathFillType.EvenOdd
            ) {
                moveTo(8.55f, 257.49f)
                curveToRelative(-14.58f, 22.49f, -8.56f, 53.76f, 3.47f, 116.3f)
                curveToRelative(8.66f, 45.02f, 12.99f, 67.53f, 28f, 82.47f)
                curveToRelative(3.89f, 3.88f, 8.25f, 7.31f, 12.98f, 10.24f)
                curveToRelative(18.24f, 11.28f, 42.45f, 11.28f, 90.87f, 11.28f)
                horizontalLineToRelative(166.16f)
                curveToRelative(48.42f, 0f, 72.63f, 0f, 90.87f, -11.28f)
                curveToRelative(4.73f, -2.93f, 9.09f, -6.36f, 12.98f, -10.24f)
                curveToRelative(15f, -14.94f, 19.34f, -37.45f, 28f, -82.47f)
                curveToRelative(12.03f, -62.54f, 18.05f, -93.81f, 3.47f, -116.3f)
                curveToRelative(-3.72f, -5.74f, -8.31f, -10.93f, -13.62f, -15.42f)
                curveToRelative(-20.81f, -17.58f, -54.44f, -17.58f, -121.7f, -17.58f)
                horizontalLineToRelative(-166.16f)
                curveToRelative(-67.26f, 0f, -100.89f, 0f, -121.7f, 17.58f)
                curveToRelative(-5.31f, 4.49f, -9.9f, 9.68f, -13.62f, 15.42f)
                close()
                moveTo(159.94f, 362.65f)
                curveToRelative(0f, -9.54f, 8.18f, -17.27f, 18.27f, -17.27f)
                horizontalLineToRelative(97.46f)
                curveToRelative(10.09f, 0f, 18.27f, 7.73f, 18.27f, 17.27f)
                reflectiveCurveToRelative(-8.18f, 17.27f, -18.27f, 17.27f)
                horizontalLineToRelative(-97.46f)
                curveToRelative(-10.09f, 0f, -18.27f, -7.73f, -18.27f, -17.27f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.5f,
                strokeAlpha = 0.5f
            ) {
                moveTo(13.76f, 250.47f)
                curveToRelative(2.54f, -3.01f, 5.35f, -5.82f, 8.4f, -8.39f)
                curveToRelative(20.81f, -17.58f, 54.44f, -17.58f, 121.7f, -17.58f)
                horizontalLineToRelative(166.16f)
                curveToRelative(67.26f, 0f, 100.89f, 0f, 121.7f, 17.58f)
                curveToRelative(3.06f, 2.58f, 5.87f, 5.4f, 8.42f, 8.42f)
                verticalLineToRelative(-65.21f)
                curveToRelative(0f, -21.71f, 0f, -39.73f, -2.04f, -54.09f)
                curveToRelative(-2.15f, -15.16f, -6.84f, -28.59f, -18.05f, -39.63f)
                curveToRelative(-1.83f, -1.8f, -3.76f, -3.51f, -5.78f, -5.12f)
                curveToRelative(-12.23f, -9.74f, -26.88f, -13.73f, -43.47f, -15.58f)
                curveToRelative(-15.98f, -1.78f, -36.12f, -1.78f, -60.8f, -1.78f)
                horizontalLineToRelative(-8.43f)
                curveToRelative(-23.46f, 0f, -31.87f, -0.14f, -39.49f, -2.06f)
                curveToRelative(-4.48f, -1.13f, -8.77f, -2.71f, -12.8f, -4.7f)
                curveToRelative(-6.79f, -3.35f, -12.71f, -8.39f, -29.32f, -23.11f)
                lineToRelative(-11.33f, -10.03f)
                curveToRelative(-4.76f, -4.21f, -8f, -7.09f, -11.48f, -9.64f)
                curveTo(182.23f, 8.57f, 164.06f, 1.94f, 145.04f, 0.37f)
                curveTo(140.61f, 0f, 136.09f, 0f, 129.32f, 0f)
                horizontalLineToRelative(-2.78f)
                curveToRelative(-15.3f, 0f, -25.41f, 0f, -34.18f, 1.46f)
                curveTo(54.03f, 7.87f, 23.03f, 34.67f, 15.48f, 70.13f)
                curveToRelative(-1.72f, 8.07f, -1.72f, 17.31f, -1.71f, 30.64f)
                verticalLineToRelative(149.69f)
                close()
            }
        }.build()

        return _Open!!
    }

@Suppress("ObjectPropertyName")
private var _Open: ImageVector? = null

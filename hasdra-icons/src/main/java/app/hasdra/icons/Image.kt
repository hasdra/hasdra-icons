package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Image: ImageVector
    get() {
        if (_Image != null) {
            return _Image!!
        }
        _Image = ImageVector.Builder(
            name = "Image",
            defaultWidth = 511.99.dp,
            defaultHeight = 511.99.dp,
            viewportWidth = 511.99f,
            viewportHeight = 511.99f
        ).apply {
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.5f,
                strokeAlpha = 0.5f
            ) {
                moveTo(511.99f, 273.86f)
                curveToRelative(-0.03f, 37.62f, -0.32f, 69.6f, -2.46f, 95.83f)
                curveToRelative(-2.48f, 30.45f, -7.56f, 55.89f, -18.94f, 77.02f)
                curveToRelative(-5.02f, 9.32f, -11.19f, 17.67f, -18.69f, 25.18f)
                curveToRelative(-21.31f, 21.31f, -48.46f, 30.96f, -82.87f, 35.59f)
                curveToRelative(-33.61f, 4.51f, -76.69f, 4.51f, -131.66f, 4.51f)
                horizontalLineToRelative(-2.74f)
                curveToRelative(-54.97f, 0f, -98.05f, 0f, -131.66f, -4.51f)
                curveToRelative(-34.41f, -4.63f, -61.56f, -14.28f, -82.86f, -35.59f)
                curveToRelative(-18.9f, -18.89f, -28.65f, -42.4f, -33.84f, -71.57f)
                curveTo(1.18f, 371.66f, 0.24f, 336.02f, 0.05f, 291.75f)
                quadTo(-0.02f, 274.86f, 0f, 256.02f)
                verticalLineToRelative(-1.39f)
                curveToRelative(0f, -54.97f, 0f, -98.05f, 4.52f, -131.67f)
                curveToRelative(4.62f, -34.4f, 14.28f, -61.55f, 35.59f, -82.86f)
                curveTo(61.41f, 18.79f, 88.56f, 9.14f, 122.97f, 4.51f)
                curveTo(152.86f, 0.49f, 191.32f, 0.05f, 238.13f, 0f)
                curveToRelative(9.86f, -0.01f, 17.87f, 7.99f, 17.87f, 17.85f)
                reflectiveCurveToRelative(-8.01f, 17.86f, -17.87f, 17.87f)
                curveToRelative(-47.47f, 0.05f, -82.8f, 0.48f, -110.4f, 4.19f)
                curveToRelative(-30.45f, 4.1f, -48.8f, 11.88f, -62.37f, 25.45f)
                curveToRelative(-13.56f, 13.56f, -21.35f, 31.92f, -25.44f, 62.36f)
                curveToRelative(-4.16f, 30.96f, -4.2f, 71.64f, -4.2f, 128.27f)
                quadToRelative(0f, 10.38f, 0f, 20.08f)
                lineToRelative(23.85f, -20.85f)
                curveToRelative(21.7f, -18.99f, 54.41f, -17.9f, 74.8f, 2.48f)
                lineToRelative(102.15f, 102.16f)
                curveToRelative(16.37f, 16.37f, 42.13f, 18.6f, 61.07f, 5.29f)
                lineToRelative(7.1f, -4.99f)
                curveToRelative(27.25f, -19.15f, 64.11f, -16.93f, 88.87f, 5.35f)
                lineToRelative(67.4f, 60.66f)
                curveToRelative(6.79f, -14.25f, 10.82f, -32.97f, 12.97f, -59.38f)
                curveToRelative(2.03f, -24.88f, 2.3f, -55.1f, 2.34f, -92.93f)
                curveToRelative(0.01f, -9.86f, 8.01f, -17.87f, 17.87f, -17.87f)
                reflectiveCurveTo(512.01f, 263.99f, 511.99f, 273.86f)
                close()
            }
            path(
                stroke = SolidColor(Color(0xFF292D32)),
                strokeLineWidth = 34f,
                strokeLineCap = StrokeCap.Round,
                pathFillType = PathFillType.EvenOdd
            ) {
                moveTo(290.72f, 17.93f)
                lineToRelative(109.16f, 3.18f)
                curveToRelative(47.03f, 1.37f, 85.08f, 38.72f, 87.32f, 85.72f)
                lineToRelative(5.63f, 117.93f)
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(361.96f, 141.02f)
                moveToRelative(-52.29f, 0f)
                arcToRelative(52.29f, 52.29f, 0f, isMoreThanHalf = true, isPositiveArc = true, 104.58f, 0f)
                arcToRelative(52.29f, 52.29f, 0f, isMoreThanHalf = true, isPositiveArc = true, -104.58f, 0f)
            }
        }.build()

        return _Image!!
    }

@Suppress("ObjectPropertyName")
private var _Image: ImageVector? = null

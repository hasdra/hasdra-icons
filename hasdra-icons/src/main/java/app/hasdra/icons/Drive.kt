package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Drive: ImageVector
    get() {
        if (_Drive != null) {
            return _Drive!!
        }
        _Drive = ImageVector.Builder(
            name = "Drive",
            defaultWidth = 492.69.dp,
            defaultHeight = 492.69.dp,
            viewportWidth = 492.69f,
            viewportHeight = 492.69f
        ).apply {
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(95.24f, 258.63f)
                curveToRelative(3.21f, 0f, 3.22f, -5f, 0f, -5f)
                reflectiveCurveTo(92.01f, 258.63f, 95.24f, 258.63f)
                horizontalLineTo(95.24f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.5f,
                strokeAlpha = 0.5f
            ) {
                moveTo(53.45f, 207.94f)
                lineToRelative(37.8f, 38.41f)
                lineToRelative(2.72f, 2.72f)
                lineToRelative(2.19f, -2.18f)
                curveToRelative(12.06f, -21.43f, 35.62f, -45f, 70.68f, -80.06f)
                curveToRelative(34.68f, -34.68f, 58.11f, -58.1f, 79.36f, -70.28f)
                lineToRelative(-41.56f, -42.23f)
                curveTo(169f, 18.11f, 151.19f, 0f, 129.05f, 0f)
                reflectiveCurveToRelative(-39.96f, 18.11f, -75.6f, 54.32f)
                curveTo(17.82f, 90.53f, 0f, 108.63f, 0f, 131.13f)
                reflectiveCurveTo(17.82f, 171.73f, 53.45f, 207.94f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF292D32)),
                pathFillType = PathFillType.EvenOdd
            ) {
                moveTo(492.69f, 299.12f)
                curveToRelative(0f, 33.21f, -26.72f, 59.94f, -80.18f, 113.39f)
                curveToRelative(-53.45f, 53.45f, -80.18f, 80.18f, -113.39f, 80.18f)
                reflectiveCurveToRelative(-59.93f, -26.73f, -113.39f, -80.18f)
                lineToRelative(-18.89f, -18.9f)
                curveToRelative(-53.46f, -53.45f, -80.18f, -80.18f, -80.18f, -113.39f)
                reflectiveCurveToRelative(26.72f, -59.94f, 80.18f, -113.39f)
                curveToRelative(53.45f, -53.45f, 80.18f, -80.18f, 113.39f, -80.18f)
                reflectiveCurveToRelative(59.93f, 26.73f, 113.39f, 80.18f)
                lineToRelative(18.89f, 18.9f)
                curveTo(465.97f, 239.18f, 492.69f, 265.91f, 492.69f, 299.12f)
                close()
                moveTo(399.44f, 286.06f)
                curveToRelative(7.22f, -7.21f, 18.92f, -7.21f, 26.13f, 0f)
                curveToRelative(7.22f, 7.22f, 7.22f, 18.92f, 0f, 26.13f)
                lineToRelative(-113.39f, 113.39f)
                curveToRelative(-7.21f, 7.22f, -18.91f, 7.22f, -26.13f, 0f)
                curveToRelative(-7.21f, -7.21f, -7.21f, -18.91f, 0f, -26.12f)
                lineTo(399.44f, 286.06f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF292D32)),
                pathFillType = PathFillType.EvenOdd
            ) {
                moveTo(67.81f, 120.05f)
                curveToRelative(-7.21f, 7.21f, -7.21f, 18.91f, 0f, 26.13f)
                lineToRelative(17.42f, 17.42f)
                curveToRelative(7.22f, 7.21f, 18.91f, 7.21f, 26.13f, 0f)
                curveToRelative(7.21f, -7.22f, 7.21f, -18.92f, 0f, -26.13f)
                lineToRelative(-17.42f, -17.42f)
                curveTo(86.72f, 112.83f, 75.03f, 112.83f, 67.81f, 120.05f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF292D32)),
                pathFillType = PathFillType.EvenOdd
            ) {
                moveTo(120.07f, 67.8f)
                curveToRelative(-7.22f, 7.21f, -7.22f, 18.91f, 0f, 26.12f)
                lineToRelative(17.41f, 17.42f)
                curveToRelative(7.22f, 7.22f, 18.92f, 7.22f, 26.13f, 0f)
                curveToRelative(7.22f, -7.21f, 7.22f, -18.91f, 0f, -26.13f)
                lineToRelative(-17.42f, -17.41f)
                curveTo(138.98f, 60.58f, 127.28f, 60.58f, 120.07f, 67.8f)
                close()
            }
        }.build()

        return _Drive!!
    }

@Suppress("ObjectPropertyName")
private var _Drive: ImageVector? = null

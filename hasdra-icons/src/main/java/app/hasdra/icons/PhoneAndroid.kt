package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.PhoneAndroid: ImageVector
    get() {
        if (_PhoneAndroid != null) {
            return _PhoneAndroid!!
        }
        _PhoneAndroid = ImageVector.Builder(
            name = "PhoneAndroid",
            defaultWidth = 290.05.dp,
            defaultHeight = 477.16.dp,
            viewportWidth = 290.05f,
            viewportHeight = 477.16f
        ).apply {
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.4f,
                strokeAlpha = 0.4f
            ) {
                moveTo(59.79f, 7.5f)
                lineTo(230.26f, 7.5f)
                arcTo(52.29f, 52.29f, 0f, isMoreThanHalf = false, isPositiveArc = true, 282.55f, 59.79f)
                lineTo(282.55f, 417.37f)
                arcTo(52.29f, 52.29f, 0f, isMoreThanHalf = false, isPositiveArc = true, 230.26f, 469.66f)
                lineTo(59.79f, 469.66f)
                arcTo(52.29f, 52.29f, 0f, isMoreThanHalf = false, isPositiveArc = true, 7.5f, 417.37f)
                lineTo(7.5f, 59.79f)
                arcTo(52.29f, 52.29f, 0f, isMoreThanHalf = false, isPositiveArc = true, 59.79f, 7.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF292D32)),
                pathFillType = PathFillType.EvenOdd
            ) {
                moveTo(204.95f, 135.58f)
                curveToRelative(4.59f, 2.29f, 6.45f, 7.87f, 4.16f, 12.47f)
                lineToRelative(-10.92f, 21.83f)
                curveToRelative(24.05f, 16.8f, 39.78f, 44.69f, 39.78f, 76.25f)
                verticalLineToRelative(9.29f)
                curveToRelative(0f, 10.27f, -8.32f, 18.59f, -18.59f, 18.59f)
                horizontalLineTo(70.67f)
                curveToRelative(-10.26f, 0f, -18.59f, -8.32f, -18.59f, -18.59f)
                verticalLineToRelative(-9.29f)
                curveToRelative(0f, -31.56f, 15.74f, -59.45f, 39.78f, -76.25f)
                lineToRelative(-10.91f, -21.83f)
                curveToRelative(-2.3f, -4.6f, -0.44f, -10.18f, 4.15f, -12.47f)
                curveToRelative(4.6f, -2.3f, 10.18f, -0.44f, 12.47f, 4.15f)
                lineToRelative(10.54f, 21.07f)
                curveToRelative(11.32f, -4.9f, 23.8f, -7.62f, 36.92f, -7.62f)
                reflectiveCurveToRelative(25.6f, 2.72f, 36.91f, 7.62f)
                lineToRelative(10.54f, -21.07f)
                curveTo(194.78f, 135.14f, 200.36f, 133.28f, 204.95f, 135.58f)
                close()
                moveTo(103.2f, 208.95f)
                curveToRelative(-7.7f, 0f, -13.94f, 6.24f, -13.94f, 13.94f)
                reflectiveCurveToRelative(6.24f, 13.94f, 13.94f, 13.94f)
                reflectiveCurveToRelative(13.94f, -6.24f, 13.94f, -13.94f)
                reflectiveCurveTo(110.9f, 208.95f, 103.2f, 208.95f)
                close()
                moveTo(186.85f, 208.95f)
                curveToRelative(-7.7f, 0f, -13.94f, 6.24f, -13.94f, 13.94f)
                reflectiveCurveToRelative(6.24f, 13.94f, 13.94f, 13.94f)
                reflectiveCurveToRelative(13.94f, -6.24f, 13.94f, -13.94f)
                reflectiveCurveTo(194.55f, 208.95f, 186.85f, 208.95f)
                close()
            }
            path(
                stroke = SolidColor(Color(0xFF292D32)),
                strokeLineWidth = 15f
            ) {
                moveTo(59.79f, 7.5f)
                lineTo(230.26f, 7.5f)
                arcTo(52.29f, 52.29f, 0f, isMoreThanHalf = false, isPositiveArc = true, 282.55f, 59.79f)
                lineTo(282.55f, 417.37f)
                arcTo(52.29f, 52.29f, 0f, isMoreThanHalf = false, isPositiveArc = true, 230.26f, 469.66f)
                lineTo(59.79f, 469.66f)
                arcTo(52.29f, 52.29f, 0f, isMoreThanHalf = false, isPositiveArc = true, 7.5f, 417.37f)
                lineTo(7.5f, 59.79f)
                arcTo(52.29f, 52.29f, 0f, isMoreThanHalf = false, isPositiveArc = true, 59.79f, 7.5f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(7.5f, 400.81f)
                horizontalLineToRelative(275.05f)
                verticalLineToRelative(13.93f)
                curveToRelative(0f, 30.31f, -24.6f, 54.92f, -54.91f, 54.92f)
                horizontalLineTo(62.42f)
                curveToRelative(-30.31f, 0f, -54.92f, -24.61f, -54.92f, -54.92f)
                verticalLineTo(400.81f)
                horizontalLineTo(7.5f)
                close()
            }
        }.build()

        return _PhoneAndroid!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneAndroid: ImageVector? = null

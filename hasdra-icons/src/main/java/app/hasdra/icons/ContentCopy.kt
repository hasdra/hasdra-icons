package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.ContentCopy: ImageVector
    get() {
        if (_ContentCopy != null) {
            return _ContentCopy!!
        }
        _ContentCopy = ImageVector.Builder(
            name = "ContentCopy",
            defaultWidth = 464.69.dp,
            defaultHeight = 489.14.dp,
            viewportWidth = 464.69f,
            viewportHeight = 489.14f
        ).apply {
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.4f,
                strokeAlpha = 0.4f
            ) {
                moveTo(440.23f, 200.3f)
                horizontalLineToRelative(-70.68f)
                curveToRelative(-57.97f, 0f, -105.17f, -47.2f, -105.17f, -105.16f)
                verticalLineTo(24.46f)
                curveToRelative(0f, -13.45f, -11f, -24.46f, -24.46f, -24.46f)
                horizontalLineToRelative(-103.69f)
                curveTo(60.9f, 0f, 0f, 48.91f, 0f, 136.23f)
                verticalLineToRelative(216.69f)
                curveToRelative(0f, 87.31f, 60.9f, 136.22f, 136.23f, 136.22f)
                horizontalLineToRelative(192.23f)
                curveToRelative(75.33f, 0f, 136.23f, -48.91f, 136.23f, -136.22f)
                verticalLineToRelative(-128.16f)
                curveTo(464.69f, 211.31f, 453.68f, 200.3f, 440.23f, 200.3f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(325.27f, 5.14f)
                curveToRelative(-10.02f, -10.03f, -27.39f, -3.18f, -27.39f, 10.76f)
                verticalLineToRelative(85.35f)
                curveToRelative(0f, 35.71f, 30.33f, 65.3f, 67.26f, 65.3f)
                curveToRelative(23.23f, 0.25f, 55.52f, 0.25f, 83.15f, 0.25f)
                curveToRelative(13.94f, 0f, 21.28f, -16.39f, 11.5f, -26.17f)
                curveTo(424.57f, 105.17f, 361.47f, 41.33f, 325.27f, 5.14f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(90.21f, 230.05f)
                lineTo(186.69f, 230.05f)
                arcTo(29.68f, 29.68f, 0f, isMoreThanHalf = false, isPositiveArc = true, 216.37f, 259.73f)
                lineTo(216.37f, 397.21f)
                arcTo(29.68f, 29.68f, 0f, isMoreThanHalf = false, isPositiveArc = true, 186.69f, 426.89f)
                lineTo(90.21f, 426.89f)
                arcTo(29.68f, 29.68f, 0f, isMoreThanHalf = false, isPositiveArc = true, 60.53f, 397.21f)
                lineTo(60.53f, 259.73f)
                arcTo(29.68f, 29.68f, 0f, isMoreThanHalf = false, isPositiveArc = true, 90.21f, 230.05f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(280.1f, 229.77f)
                lineToRelative(-90.94f, -30.07f)
                curveToRelative(-18.68f, -6.18f, -38.76f, 3.21f, -46.2f, 21.08f)
                horizontalLineToRelative(46.28f)
                curveToRelative(20.63f, 0f, 37.36f, 16.73f, 37.36f, 37.36f)
                verticalLineToRelative(140.65f)
                curveToRelative(0f, 14.57f, -8.35f, 27.18f, -20.52f, 33.34f)
                lineToRelative(6.4f, 2.12f)
                curveToRelative(19.59f, 6.48f, 40.72f, -4.15f, 47.2f, -23.74f)
                lineToRelative(44.16f, -133.53f)
                curveTo(310.32f, 257.39f, 299.69f, 236.25f, 280.1f, 229.77f)
                close()
            }
        }.build()

        return _ContentCopy!!
    }

@Suppress("ObjectPropertyName")
private var _ContentCopy: ImageVector? = null

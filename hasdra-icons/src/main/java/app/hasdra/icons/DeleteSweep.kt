package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.DeleteSweep: ImageVector
    get() {
        if (_DeleteSweep != null) {
            return _DeleteSweep!!
        }
        _DeleteSweep = ImageVector.Builder(
            name = "DeleteSweep",
            defaultWidth = 287.99.dp,
            defaultHeight = 383.2.dp,
            viewportWidth = 287.99f,
            viewportHeight = 383.2f
        ).apply {
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(276.3f, 137.29f)
                curveToRelative(-8.46f, -9.32f, -22.75f, -9.32f, -51.34f, -9.32f)
                horizontalLineTo(80.38f)
                curveToRelative(-28.59f, 0f, -42.89f, 0f, -51.35f, 9.32f)
                curveToRelative(-8.46f, 9.32f, -7.53f, 24.02f, -5.65f, 53.44f)
                lineToRelative(4.97f, 78.11f)
                curveToRelative(3.45f, 54.21f, 5.18f, 81.31f, 22.05f, 97.83f)
                curveToRelative(16.87f, 16.53f, 42.82f, 16.53f, 94.73f, 16.53f)
                horizontalLineToRelative(15.08f)
                curveToRelative(51.9f, 0f, 77.85f, 0f, 94.72f, -16.53f)
                curveToRelative(16.88f, -16.52f, 18.6f, -43.62f, 22.06f, -97.83f)
                lineToRelative(4.97f, -78.11f)
                curveTo(283.83f, 161.31f, 284.77f, 146.61f, 276.3f, 137.29f)
                close()
                moveTo(116.76f, 314.48f)
                curveToRelative(-7.69f, 0.81f, -14.54f, -5.1f, -15.31f, -13.19f)
                lineToRelative(-9.33f, -98.16f)
                curveToRelative(-0.77f, -8.09f, 4.84f, -15.31f, 12.53f, -16.12f)
                curveToRelative(7.69f, -0.81f, 14.54f, 5.1f, 15.31f, 13.19f)
                lineToRelative(9.32f, 98.16f)
                curveTo(130.05f, 306.45f, 124.45f, 313.67f, 116.76f, 314.48f)
                close()
                moveTo(213.22f, 203.13f)
                lineToRelative(-9.33f, 98.16f)
                curveToRelative(-0.77f, 8.09f, -7.62f, 14f, -15.31f, 13.19f)
                curveToRelative(-7.69f, -0.81f, -13.3f, -8.03f, -12.53f, -16.12f)
                lineToRelative(9.33f, -98.16f)
                curveToRelative(0.77f, -8.09f, 7.62f, -14f, 15.31f, -13.19f)
                curveTo(208.38f, 187.82f, 213.98f, 195.04f, 213.22f, 203.13f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(266.38f, 0.89f)
                lineToRelative(-72.39f, 24.94f)
                curveToRelative(-3.08f, -7.43f, -11.44f, -11.28f, -19.15f, -8.63f)
                lineToRelative(-81.69f, 28.15f)
                curveToRelative(-7.71f, 2.66f, -11.93f, 10.84f, -9.77f, 18.6f)
                lineTo(10.99f, 88.89f)
                curveToRelative(-8.51f, 2.93f, -13.03f, 12.2f, -10.1f, 20.71f)
                curveToRelative(2.93f, 8.51f, 12.21f, 13.03f, 20.72f, 10.1f)
                lineTo(277f, 31.71f)
                curveToRelative(8.5f, -2.94f, 13.02f, -12.21f, 10.09f, -20.72f)
                curveTo(284.16f, 2.48f, 274.89f, -2.04f, 266.38f, 0.89f)
                close()
            }
        }.build()

        return _DeleteSweep!!
    }

@Suppress("ObjectPropertyName")
private var _DeleteSweep: ImageVector? = null

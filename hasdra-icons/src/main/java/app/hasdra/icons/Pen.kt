package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Pen: ImageVector
    get() {
        if (_Pen != null) {
            return _Pen!!
        }
        _Pen = ImageVector.Builder(
            name = "Pen",
            defaultWidth = 200.02089.dp,
            defaultHeight = 200.dp,
            viewportWidth = 478.68f,
            viewportHeight = 478.63f
        ).apply {
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.5f,
                strokeAlpha = 0.5f
            ) {
                moveTo(451.11f, 160.67f)
                curveToRelative(36.75f, -36.75f, 36.75f, -96.35f, 0f, -133.1f)
                curveToRelative(-36.75f, -36.75f, -96.35f, -36.75f, -133.1f, 0f)
                lineToRelative(-21.23f, 21.23f)
                curveToRelative(0.29f, 0.88f, 0.59f, 1.77f, 0.9f, 2.67f)
                curveToRelative(7.78f, 22.43f, 22.46f, 51.83f, 50.08f, 79.45f)
                curveToRelative(27.62f, 27.62f, 57.02f, 42.3f, 79.45f, 50.08f)
                curveToRelative(0.9f, 0.31f, 1.78f, 0.61f, 2.66f, 0.9f)
                lineToRelative(21.23f, -21.23f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(297.7f, 47.87f)
                lineToRelative(-0.91f, 0.91f)
                curveToRelative(0.29f, 0.88f, 0.59f, 1.77f, 0.9f, 2.67f)
                curveToRelative(7.78f, 22.43f, 22.46f, 51.83f, 50.08f, 79.45f)
                curveToRelative(27.62f, 27.62f, 57.02f, 42.3f, 79.45f, 50.08f)
                curveToRelative(0.89f, 0.31f, 1.77f, 0.61f, 2.64f, 0.89f)
                lineToRelative(-204.88f, 204.88f)
                curveToRelative(-13.81f, 13.81f, -20.72f, 20.72f, -28.33f, 26.66f)
                curveToRelative(-8.98f, 7.01f, -18.7f, 13.01f, -28.99f, 17.92f)
                curveToRelative(-8.72f, 4.15f, -17.99f, 7.24f, -36.52f, 13.42f)
                lineToRelative(-97.73f, 32.58f)
                curveToRelative(-9.12f, 3.04f, -19.17f, 0.67f, -25.97f, -6.13f)
                curveToRelative(-6.8f, -6.8f, -9.17f, -16.85f, -6.13f, -25.97f)
                lineToRelative(32.58f, -97.73f)
                curveToRelative(6.18f, -18.53f, 9.27f, -27.8f, 13.42f, -36.52f)
                curveToRelative(4.9f, -10.28f, 10.91f, -20f, 17.92f, -28.99f)
                curveToRelative(5.94f, -7.61f, 12.85f, -14.52f, 26.66f, -28.33f)
                lineTo(297.7f, 47.87f)
                close()
            }
        }.build()

        return _Pen!!
    }

@Suppress("ObjectPropertyName")
private var _Pen: ImageVector? = null

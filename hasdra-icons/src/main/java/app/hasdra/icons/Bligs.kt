package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Bligs: ImageVector
    get() {
        if (_Bligs != null) {
            return _Bligs!!
        }
        _Bligs = ImageVector.Builder(
            name = "Bligs",
            defaultWidth = 511.1.dp,
            defaultHeight = 511.1.dp,
            viewportWidth = 511.1f,
            viewportHeight = 511.1f
        ).apply {
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(272.34f, 11.69f)
                lineToRelative(10.27f, 27.76f)
                curveToRelative(32.41f, 87.58f, 101.46f, 156.63f, 189.04f, 189.04f)
                lineToRelative(27.77f, 10.28f)
                curveToRelative(15.58f, 5.76f, 15.58f, 27.8f, 0f, 33.57f)
                lineToRelative(-27.77f, 10.27f)
                curveToRelative(-87.58f, 32.41f, -156.63f, 101.46f, -189.04f, 189.04f)
                lineToRelative(-10.27f, 27.77f)
                curveToRelative(-5.77f, 15.58f, -27.81f, 15.58f, -33.57f, 0f)
                lineToRelative(-10.28f, -27.77f)
                curveToRelative(-32.41f, -87.58f, -101.46f, -156.63f, -189.04f, -189.04f)
                lineToRelative(-27.76f, -10.27f)
                curveToRelative(-15.59f, -5.77f, -15.59f, -27.81f, 0f, -33.57f)
                lineToRelative(27.76f, -10.28f)
                curveToRelative(87.58f, -32.41f, 156.63f, -101.46f, 189.04f, -189.04f)
                lineToRelative(10.28f, -27.76f)
                curveTo(244.53f, -3.9f, 266.57f, -3.9f, 272.34f, 11.69f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.4f,
                strokeAlpha = 0.4f
            ) {
                moveTo(443.08f, 5.6f)
                lineToRelative(4.41f, 9.95f)
                curveToRelative(9.48f, 21.44f, 26.62f, 38.58f, 48.06f, 48.07f)
                lineToRelative(9.95f, 4.4f)
                curveToRelative(6.57f, 2.91f, 6.57f, 12.22f, 0f, 15.13f)
                lineToRelative(-9.95f, 4.4f)
                curveToRelative(-21.44f, 9.49f, -38.58f, 26.62f, -48.06f, 48.07f)
                lineToRelative(-4.41f, 9.95f)
                curveToRelative(-2.9f, 6.56f, -12.22f, 6.56f, -15.12f, 0f)
                lineToRelative(-4.41f, -9.95f)
                curveToRelative(-9.49f, -21.45f, -26.62f, -38.58f, -48.06f, -48.07f)
                lineToRelative(-9.96f, -4.4f)
                curveToRelative(-6.56f, -2.91f, -6.56f, -12.22f, 0f, -15.13f)
                lineToRelative(9.96f, -4.4f)
                curveToRelative(21.44f, -9.49f, 38.57f, -26.63f, 48.06f, -48.07f)
                lineToRelative(4.41f, -9.95f)
                curveTo(430.86f, -0.97f, 440.18f, -0.97f, 443.08f, 5.6f)
                close()
            }
        }.build()

        return _Bligs!!
    }

@Suppress("ObjectPropertyName")
private var _Bligs: ImageVector? = null

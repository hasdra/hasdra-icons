package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.FootPrint: ImageVector
    get() {
        if (_FootPrint != null) {
            return _FootPrint!!
        }
        _FootPrint = ImageVector.Builder(
            name = "FootPrint",
            defaultWidth = 470.79.dp,
            defaultHeight = 482.83.dp,
            viewportWidth = 470.79f,
            viewportHeight = 482.83f
        ).apply {
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(187.41f, 144.36f)
                curveToRelative(29.74f, 10.88f, 65.44f, -12f, 79.76f, -51.12f)
                curveToRelative(14.31f, -39.12f, 1.81f, -79.65f, -27.92f, -90.54f)
                curveToRelative(-29.75f, -10.87f, -65.45f, 12.01f, -79.77f, 51.13f)
                curveTo(145.17f, 92.95f, 157.68f, 133.48f, 187.41f, 144.36f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(74.42f, 206.75f)
                curveToRelative(31.11f, -2.7f, 53.45f, -38.05f, 49.91f, -78.98f)
                curveToRelative(-3.54f, -40.92f, -31.63f, -71.91f, -62.74f, -69.23f)
                curveToRelative(-31.1f, 2.71f, -53.44f, 38.06f, -49.9f, 78.99f)
                curveTo(15.23f, 178.45f, 43.31f, 209.44f, 74.42f, 206.75f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(316.68f, 205.36f)
                curveToRelative(27.3f, 16.05f, 66.53f, -0.07f, 87.63f, -35.98f)
                curveToRelative(21.1f, -35.93f, 16.07f, -78.04f, -11.23f, -94.09f)
                curveToRelative(-27.31f, -16.03f, -66.54f, 0.09f, -87.64f, 36f)
                curveTo(284.34f, 147.22f, 289.38f, 189.33f, 316.68f, 205.36f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(462.91f, 247.93f)
                curveToRelative(-17.7f, -25.71f, -59.48f, -27.7f, -93.32f, -4.42f)
                curveToRelative(-33.84f, 23.29f, -46.92f, 63.01f, -29.23f, 88.73f)
                curveToRelative(17.7f, 25.72f, 59.48f, 27.71f, 93.32f, 4.42f)
                curveTo(467.51f, 313.38f, 480.6f, 273.66f, 462.91f, 247.93f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.4f,
                strokeAlpha = 0.4f
            ) {
                moveTo(281.14f, 252.79f)
                curveToRelative(-3.37f, -23.37f, -17.69f, -44.67f, -40.58f, -55.48f)
                curveToRelative(-22.89f, -10.79f, -48.44f, -8.3f, -68.62f, 3.94f)
                curveToRelative(-22.29f, 13.53f, -36.56f, 31.21f, -55.76f, 38.93f)
                curveToRelative(-19.21f, 7.73f, -72.99f, -15.28f, -106.48f, 45.53f)
                curveToRelative(-23.65f, 42.95f, -1.94f, 97.25f, 42.4f, 118.17f)
                curveToRelative(33.7f, 15.91f, 60.37f, 14.13f, 79.95f, 23.37f)
                curveToRelative(19.58f, 9.23f, 35.17f, 30.96f, 68.87f, 46.86f)
                curveToRelative(44.34f, 20.92f, 100.05f, 3.17f, 118.17f, -42.4f)
                curveToRelative(25.66f, -64.51f, -26.3f, -91.4f, -32.55f, -111.13f)
                curveTo(280.3f, 300.84f, 284.88f, 278.59f, 281.14f, 252.79f)
                close()
            }
        }.build()

        return _FootPrint!!
    }

@Suppress("ObjectPropertyName")
private var _FootPrint: ImageVector? = null

package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Leaf: ImageVector
    get() {
        if (_Leaf != null) {
            return _Leaf!!
        }
        _Leaf = ImageVector.Builder(
            name = "Leaf",
            defaultWidth = 173.42944.dp,
            defaultHeight = 200.dp,
            viewportWidth = 418.65f,
            viewportHeight = 482.79f
        ).apply {
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.4f,
                strokeAlpha = 0.4f
            ) {
                moveTo(67.89f, 328.87f)
                curveToRelative(12.11f, -109.03f, 81.36f, -199.15f, 175.18f, -242.56f)
                curveTo(221f, 50.32f, 191.05f, 21.09f, 156.44f, 0f)
                curveTo(26.82f, 61.8f, -34.35f, 214.44f, 19.62f, 349.75f)
                curveToRelative(13.25f, 33.25f, 32.41f, 62.35f, 55.63f, 86.87f)
                curveToRelative(-8.82f, -35f, -11.4f, -71.45f, -7.36f, -107.75f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(382.34f, 87.93f)
                curveToRelative(-143.46f, -6.5f, -269.26f, 99.38f, -285.36f, 244.17f)
                curveToRelative(-5.85f, 52.73f, 3.66f, 103.62f, 24.9f, 148.24f)
                curveToRelative(2.01f, 0.27f, 3.98f, 0.59f, 5.99f, 0.82f)
                curveToRelative(143.73f, 15.97f, 273.19f, -87.6f, 289.16f, -231.33f)
                curveToRelative(6.51f, -58.57f, -6.84f, -114.78f, -34.69f, -161.9f)
                close()
                moveTo(242.28f, 325.58f)
                curveToRelative(-45.79f, 70.93f, -88.37f, 124.9f, -95.1f, 120.56f)
                curveToRelative(-6.71f, -4.35f, 24.97f, -65.35f, 70.79f, -136.27f)
                curveToRelative(45.81f, -70.93f, 88.39f, -124.9f, 95.11f, -120.56f)
                curveToRelative(6.73f, 4.35f, -24.97f, 65.35f, -70.8f, 136.27f)
                close()
            }
        }.build()

        return _Leaf!!
    }

@Suppress("ObjectPropertyName")
private var _Leaf: ImageVector? = null

package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.DrawerMenu: ImageVector
    get() {
        if (_DrawerMenu != null) {
            return _DrawerMenu!!
        }
        _DrawerMenu = ImageVector.Builder(
            name = "DrawerMenu",
            defaultWidth = 511.53.dp,
            defaultHeight = 506.4.dp,
            viewportWidth = 511.53f,
            viewportHeight = 506.4f
        ).apply {
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(162.39f, 41.86f)
                lineTo(162.39f, 119.5f)
                arcTo(41.86f, 41.86f, 0f, isMoreThanHalf = false, isPositiveArc = true, 120.53f, 161.36f)
                lineTo(42.89f, 161.36f)
                arcTo(41.86f, 41.86f, 0f, isMoreThanHalf = false, isPositiveArc = true, 1.03f, 119.5f)
                lineTo(1.03f, 41.86f)
                arcTo(41.86f, 41.86f, 0f, isMoreThanHalf = false, isPositiveArc = true, 42.89f, 0f)
                lineTo(120.53f, 0f)
                arcTo(41.86f, 41.86f, 0f, isMoreThanHalf = false, isPositiveArc = true, 162.39f, 41.86f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.4f,
                strokeAlpha = 0.4f
            ) {
                moveTo(511.53f, 35.3f)
                lineTo(511.53f, 126.06f)
                arcTo(35.3f, 35.3f, 0f, isMoreThanHalf = false, isPositiveArc = true, 476.23f, 161.36f)
                lineTo(242.17f, 161.36f)
                arcTo(35.3f, 35.3f, 0f, isMoreThanHalf = false, isPositiveArc = true, 206.87f, 126.06f)
                lineTo(206.87f, 35.3f)
                arcTo(35.3f, 35.3f, 0f, isMoreThanHalf = false, isPositiveArc = true, 242.17f, 0f)
                lineTo(476.23f, 0f)
                arcTo(35.3f, 35.3f, 0f, isMoreThanHalf = false, isPositiveArc = true, 511.53f, 35.3f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(126.06f, 506.4f)
                lineTo(35.3f, 506.4f)
                arcTo(35.3f, 35.3f, 135f, isMoreThanHalf = false, isPositiveArc = true, 0f, 471.1f)
                lineTo(0f, 237.04f)
                arcTo(35.3f, 35.3f, 0f, isMoreThanHalf = false, isPositiveArc = true, 35.3f, 201.74f)
                lineTo(126.06f, 201.74f)
                arcTo(35.3f, 35.3f, 0f, isMoreThanHalf = false, isPositiveArc = true, 161.36f, 237.04f)
                lineTo(161.36f, 471.1f)
                arcTo(35.3f, 35.3f, 0f, isMoreThanHalf = false, isPositiveArc = true, 126.06f, 506.4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.4f,
                strokeAlpha = 0.4f
            ) {
                moveTo(476.23f, 506.4f)
                lineTo(242.17f, 506.4f)
                arcTo(35.3f, 35.3f, 0f, isMoreThanHalf = false, isPositiveArc = true, 206.87f, 471.1f)
                lineTo(206.87f, 237.04f)
                arcTo(35.3f, 35.3f, 0f, isMoreThanHalf = false, isPositiveArc = true, 242.17f, 201.74f)
                lineTo(476.23f, 201.74f)
                arcTo(35.3f, 35.3f, 0f, isMoreThanHalf = false, isPositiveArc = true, 511.53f, 237.04f)
                lineTo(511.53f, 471.1f)
                arcTo(35.3f, 35.3f, 0f, isMoreThanHalf = false, isPositiveArc = true, 476.23f, 506.4f)
                close()
            }
        }.build()

        return _DrawerMenu!!
    }

@Suppress("ObjectPropertyName")
private var _DrawerMenu: ImageVector? = null

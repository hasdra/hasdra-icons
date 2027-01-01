package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Drawer: ImageVector
    get() {
        if (_Drawer != null) {
            return _Drawer!!
        }
        _Drawer = ImageVector.Builder(
            name = "Drawer",
            defaultWidth = 200.dp,
            defaultHeight = 150.71516.dp,
            viewportWidth = 541.14f,
            viewportHeight = 407.79f
        ).apply {
            path(fill = SolidColor(Color(0xFF432918))) {
                moveTo(159.71f, 0f)
                lineTo(488.42f, 0f)
                arcTo(52.72f, 52.72f, 0f, isMoreThanHalf = false, isPositiveArc = true, 541.14f, 52.72f)
                lineTo(541.14f, 52.72f)
                arcTo(52.72f, 52.72f, 0f, isMoreThanHalf = false, isPositiveArc = true, 488.42f, 105.44f)
                lineTo(159.71f, 105.44f)
                arcTo(52.72f, 52.72f, 0f, isMoreThanHalf = false, isPositiveArc = true, 106.99f, 52.72f)
                lineTo(106.99f, 52.72f)
                arcTo(52.72f, 52.72f, 0f, isMoreThanHalf = false, isPositiveArc = true, 159.71f, 0f)
                close()
            }
            path(fill = SolidColor(Color(0xFF432918))) {
                moveTo(52.72f, 151.18f)
                lineTo(488.42f, 151.18f)
                arcTo(52.72f, 52.72f, 0f, isMoreThanHalf = false, isPositiveArc = true, 541.14f, 203.9f)
                lineTo(541.14f, 203.9f)
                arcTo(52.72f, 52.72f, 0f, isMoreThanHalf = false, isPositiveArc = true, 488.42f, 256.62f)
                lineTo(52.72f, 256.62f)
                arcTo(52.72f, 52.72f, 0f, isMoreThanHalf = false, isPositiveArc = true, 0f, 203.9f)
                lineTo(0f, 203.9f)
                arcTo(52.72f, 52.72f, 0f, isMoreThanHalf = false, isPositiveArc = true, 52.72f, 151.18f)
                close()
            }
            path(fill = SolidColor(Color(0xFF432918))) {
                moveTo(265.86f, 302.35f)
                lineTo(500.87f, 302.35f)
                arcTo(40.26f, 40.26f, 0f, isMoreThanHalf = false, isPositiveArc = true, 541.13f, 342.61f)
                lineTo(541.13f, 367.53f)
                arcTo(40.26f, 40.26f, 0f, isMoreThanHalf = false, isPositiveArc = true, 500.87f, 407.79f)
                lineTo(265.86f, 407.79f)
                arcTo(40.26f, 40.26f, 0f, isMoreThanHalf = false, isPositiveArc = true, 225.6f, 367.53f)
                lineTo(225.6f, 342.61f)
                arcTo(40.26f, 40.26f, 0f, isMoreThanHalf = false, isPositiveArc = true, 265.86f, 302.35f)
                close()
            }
        }.build()

        return _Drawer!!
    }

@Suppress("ObjectPropertyName")
private var _Drawer: ImageVector? = null

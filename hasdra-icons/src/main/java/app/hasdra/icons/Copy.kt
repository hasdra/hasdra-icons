package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Copy: ImageVector
    get() {
        if (_Copy != null) {
            return _Copy!!
        }
        _Copy = ImageVector.Builder(
            name = "Copy",
            defaultWidth = 500.48.dp,
            defaultHeight = 486.47.dp,
            viewportWidth = 500.48f,
            viewportHeight = 486.47f
        ).apply {
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(64.47f, 65.81f)
                lineTo(253.6f, 65.81f)
                arcTo(64.47f, 64.47f, 0f, isMoreThanHalf = false, isPositiveArc = true, 318.07f, 130.28f)
                lineTo(318.07f, 403.09f)
                arcTo(64.47f, 64.47f, 0f, isMoreThanHalf = false, isPositiveArc = true, 253.6f, 467.56f)
                lineTo(64.47f, 467.56f)
                arcTo(64.47f, 64.47f, 0f, isMoreThanHalf = false, isPositiveArc = true, 0f, 403.09f)
                lineTo(0f, 130.28f)
                arcTo(64.47f, 64.47f, 0f, isMoreThanHalf = false, isPositiveArc = true, 64.47f, 65.81f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.4f,
                strokeAlpha = 0.4f
            ) {
                moveTo(448.15f, 65.26f)
                lineTo(262.54f, 3.88f)
                curveToRelative(-38.13f, -12.62f, -79.1f, 6.54f, -94.29f, 43.02f)
                horizontalLineToRelative(94.45f)
                curveToRelative(42.11f, 0f, 76.25f, 34.15f, 76.25f, 76.26f)
                verticalLineToRelative(287.05f)
                curveToRelative(0f, 29.75f, -17.04f, 55.49f, -41.88f, 68.07f)
                lineToRelative(13.06f, 4.31f)
                curveToRelative(39.99f, 13.23f, 83.12f, -8.47f, 96.34f, -48.45f)
                lineToRelative(90.14f, -272.54f)
                curveTo(509.83f, 121.62f, 488.13f, 78.48f, 448.15f, 65.26f)
                close()
            }
        }.build()

        return _Copy!!
    }

@Suppress("ObjectPropertyName")
private var _Copy: ImageVector? = null

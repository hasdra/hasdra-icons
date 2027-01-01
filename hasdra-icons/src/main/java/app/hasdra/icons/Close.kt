package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Close: ImageVector
    get() {
        if (_Close != null) {
            return _Close!!
        }
        _Close = ImageVector.Builder(
            name = "Close",
            defaultWidth = 199.89903.dp,
            defaultHeight = 200.dp,
            viewportWidth = 475.18f,
            viewportHeight = 475.42f
        ).apply {
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.4f,
                strokeAlpha = 0.4f
            ) {
                moveTo(337.31f, 0f)
                horizontalLineToRelative(-199.2f)
                curveTo(51.58f, 0f, 0f, 51.58f, 0f, 138.11f)
                verticalLineToRelative(198.96f)
                curveToRelative(0f, 86.76f, 51.58f, 138.35f, 138.11f, 138.35f)
                horizontalLineToRelative(198.96f)
                curveToRelative(86.53f, 0f, 138.11f, -51.58f, 138.11f, -138.11f)
                verticalLineToRelative(-199.2f)
                curveTo(475.42f, 51.58f, 423.83f, 0f, 337.31f, 0f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(274.81f, 237.7f)
                lineToRelative(80.53f, -80.53f)
                curveToRelative(10.15f, -10.15f, 10.15f, -26.96f, 0f, -37.11f)
                curveToRelative(-10.15f, -10.15f, -26.96f, -10.15f, -37.11f, 0f)
                lineToRelative(-80.53f, 80.53f)
                lineToRelative(-80.53f, -80.53f)
                curveToRelative(-10.15f, -10.15f, -26.96f, -10.15f, -37.11f, 0f)
                curveToRelative(-10.15f, 10.15f, -10.15f, 26.96f, 0f, 37.11f)
                lineToRelative(80.53f, 80.53f)
                lineToRelative(-80.53f, 80.53f)
                curveToRelative(-10.15f, 10.15f, -10.15f, 26.96f, 0f, 37.11f)
                curveToRelative(5.25f, 5.25f, 11.9f, 7.7f, 18.56f, 7.7f)
                reflectiveCurveToRelative(13.3f, -2.45f, 18.56f, -7.7f)
                lineToRelative(80.53f, -80.53f)
                lineToRelative(80.53f, 80.53f)
                curveToRelative(5.25f, 5.25f, 11.9f, 7.7f, 18.56f, 7.7f)
                reflectiveCurveToRelative(13.3f, -2.45f, 18.56f, -7.7f)
                curveToRelative(10.15f, -10.15f, 10.15f, -26.96f, 0f, -37.11f)
                lineToRelative(-80.53f, -80.53f)
                close()
            }
        }.build()

        return _Close!!
    }

@Suppress("ObjectPropertyName")
private var _Close: ImageVector? = null

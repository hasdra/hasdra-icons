package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Profile: ImageVector
    get() {
        if (_Profile != null) {
            return _Profile!!
        }
        _Profile = ImageVector.Builder(
            name = "Profile",
            defaultWidth = 172.41858.dp,
            defaultHeight = 200.dp,
            viewportWidth = 409.77f,
            viewportHeight = 475.32f
        ).apply {
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(204.89f, 102.44f)
                moveToRelative(-102.44f, 0f)
                arcToRelative(102.44f, 102.44f, 0f, isMoreThanHalf = true, isPositiveArc = true, 204.88f, 0f)
                arcToRelative(102.44f, 102.44f, 0f, isMoreThanHalf = true, isPositiveArc = true, -204.88f, 0f)
            }
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.5f,
                strokeAlpha = 0.5f
            ) {
                moveTo(409.77f, 360.07f)
                curveToRelative(0f, 63.65f, 0f, 115.25f, -204.89f, 115.25f)
                reflectiveCurveTo(0f, 423.72f, 0f, 360.07f)
                reflectiveCurveToRelative(91.73f, -115.25f, 204.89f, -115.25f)
                reflectiveCurveToRelative(204.89f, 51.6f, 204.89f, 115.25f)
                close()
            }
        }.build()

        return _Profile!!
    }

@Suppress("ObjectPropertyName")
private var _Profile: ImageVector? = null

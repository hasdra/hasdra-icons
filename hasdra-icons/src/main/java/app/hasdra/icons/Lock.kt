package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Lock: ImageVector
    get() {
        if (_Lock != null) {
            return _Lock!!
        }
        _Lock = ImageVector.Builder(
            name = "Lock",
            defaultWidth = 506.4.dp,
            defaultHeight = 510.65.dp,
            viewportWidth = 506.4f,
            viewportHeight = 510.65f
        ).apply {
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(80.68f, 348.26f)
                lineTo(80.68f, 348.26f)
                arcTo(80.68f, 80.68f, 0f, isMoreThanHalf = false, isPositiveArc = true, 161.36f, 428.94f)
                lineTo(161.36f, 428.94f)
                arcTo(80.68f, 80.68f, 0f, isMoreThanHalf = false, isPositiveArc = true, 80.68f, 509.62f)
                lineTo(80.68f, 509.62f)
                arcTo(80.68f, 80.68f, 0f, isMoreThanHalf = false, isPositiveArc = true, 0f, 428.94f)
                lineTo(0f, 428.94f)
                arcTo(80.68f, 80.68f, 0f, isMoreThanHalf = false, isPositiveArc = true, 80.68f, 348.26f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(0f, 259.43f)
                verticalLineToRelative(24.52f)
                curveToRelative(0f, 10.95f, 8.88f, 19.83f, 19.83f, 19.83f)
                horizontalLineToRelative(62.22f)
                curveToRelative(66.11f, 0f, 119.7f, 53.59f, 119.7f, 119.7f)
                verticalLineToRelative(51.99f)
                curveToRelative(0f, 19.43f, 15.75f, 35.18f, 35.18f, 35.18f)
                horizontalLineToRelative(172.85f)
                curveToRelative(53.37f, 0f, 96.62f, -43.26f, 96.62f, -96.62f)
                verticalLineToRelative(-154.6f)
                curveToRelative(0f, -53.36f, -43.25f, -96.62f, -96.62f, -96.62f)
                horizontalLineTo(96.62f)
                curveTo(43.26f, 162.81f, 0f, 206.07f, 0f, 259.43f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.4f,
                strokeAlpha = 0.4f
            ) {
                moveTo(196.36f, 162.81f)
                verticalLineToRelative(-70.43f)
                curveToRelative(0f, -16.55f, 13.42f, -29.96f, 29.96f, -29.96f)
                horizontalLineToRelative(66.1f)
                curveToRelative(16.45f, 0f, 29.8f, 13.34f, 29.8f, 29.8f)
                verticalLineToRelative(70.59f)
                horizontalLineToRelative(70f)
                verticalLineToRelative(-90.68f)
                curveToRelative(0f, -39.84f, -32.3f, -72.13f, -72.14f, -72.13f)
                horizontalLineToRelative(-121.59f)
                curveToRelative(-39.83f, 0f, -72.13f, 32.29f, -72.13f, 72.13f)
                verticalLineToRelative(90.68f)
                horizontalLineTo(196.36f)
                close()
            }
        }.build()

        return _Lock!!
    }

@Suppress("ObjectPropertyName")
private var _Lock: ImageVector? = null

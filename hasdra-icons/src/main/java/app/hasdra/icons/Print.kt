package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Print: ImageVector
    get() {
        if (_Print != null) {
            return _Print!!
        }
        _Print = ImageVector.Builder(
            name = "Print",
            defaultWidth = 504.58.dp,
            defaultHeight = 504.58.dp,
            viewportWidth = 504.58f,
            viewportHeight = 504.58f
        ).apply {
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.5f,
                strokeAlpha = 0.5f
            ) {
                moveTo(441.35f, 75.69f)
                horizontalLineTo(63.23f)
                curveToRelative(-34.92f, 0f, -63.23f, 28.31f, -63.23f, 63.23f)
                verticalLineToRelative(201.51f)
                curveToRelative(0f, 34.92f, 28.31f, 63.23f, 63.23f, 63.23f)
                horizontalLineToRelative(378.12f)
                curveToRelative(34.92f, 0f, 63.23f, -28.31f, 63.23f, -63.23f)
                verticalLineToRelative(-201.51f)
                curveTo(504.58f, 104f, 476.27f, 75.69f, 441.35f, 75.69f)
                close()
                moveTo(378.43f, 201.83f)
                horizontalLineToRelative(-49.89f)
                curveToRelative(-14.14f, 0f, -26.06f, -11.57f, -25.79f, -25.72f)
                reflectiveCurveToRelative(11.45f, -24.74f, 25.23f, -24.74f)
                horizontalLineToRelative(49.88f)
                curveToRelative(14.15f, 0f, 26.06f, 11.58f, 25.8f, 25.72f)
                curveTo(403.4f, 190.8f, 392.2f, 201.83f, 378.43f, 201.83f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(100.92f, 277.52f)
                lineTo(403.66f, 277.52f)
                arcTo(25.23f, 25.23f, 0f, isMoreThanHalf = false, isPositiveArc = true, 428.89f, 302.75f)
                lineTo(428.89f, 479.35f)
                arcTo(25.23f, 25.23f, 0f, isMoreThanHalf = false, isPositiveArc = true, 403.66f, 504.58f)
                lineTo(100.92f, 504.58f)
                arcTo(25.23f, 25.23f, 0f, isMoreThanHalf = false, isPositiveArc = true, 75.69f, 479.35f)
                lineTo(75.69f, 302.75f)
                arcTo(25.23f, 25.23f, 0f, isMoreThanHalf = false, isPositiveArc = true, 100.92f, 277.52f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(403.66f, 75.69f)
                verticalLineToRelative(-25.23f)
                curveToRelative(0f, -27.87f, -22.59f, -50.46f, -50.46f, -50.46f)
                horizontalLineToRelative(-201.83f)
                curveToRelative(-27.86f, 0f, -50.45f, 22.59f, -50.45f, 50.46f)
                verticalLineToRelative(25.23f)
                horizontalLineTo(403.66f)
                close()
            }
        }.build()

        return _Print!!
    }

@Suppress("ObjectPropertyName")
private var _Print: ImageVector? = null

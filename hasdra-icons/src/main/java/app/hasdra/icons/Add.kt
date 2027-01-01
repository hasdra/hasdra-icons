package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Add: ImageVector
    get() {
        if (_Add != null) {
            return _Add!!
        }
        _Add = ImageVector.Builder(
            name = "Add",
            defaultWidth = 200.dp,
            defaultHeight = 200.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(
                fill = SolidColor(Color(0xFF1C274C)),
                pathFillType = PathFillType.EvenOdd
            ) {
                moveTo(12f, 22f)
                curveTo(17.523f, 22f, 22f, 17.523f, 22f, 12f)
                curveTo(22f, 6.477f, 17.523f, 2f, 12f, 2f)
                curveTo(6.477f, 2f, 2f, 6.477f, 2f, 12f)
                curveTo(2f, 17.523f, 6.477f, 22f, 12f, 22f)
                close()
                moveTo(12.75f, 9f)
                curveTo(12.75f, 8.586f, 12.414f, 8.25f, 12f, 8.25f)
                curveTo(11.586f, 8.25f, 11.25f, 8.586f, 11.25f, 9f)
                lineTo(11.25f, 11.25f)
                horizontalLineTo(9f)
                curveTo(8.586f, 11.25f, 8.25f, 11.586f, 8.25f, 12f)
                curveTo(8.25f, 12.414f, 8.586f, 12.75f, 9f, 12.75f)
                horizontalLineTo(11.25f)
                verticalLineTo(15f)
                curveTo(11.25f, 15.414f, 11.586f, 15.75f, 12f, 15.75f)
                curveTo(12.414f, 15.75f, 12.75f, 15.414f, 12.75f, 15f)
                lineTo(12.75f, 12.75f)
                horizontalLineTo(15f)
                curveTo(15.414f, 12.75f, 15.75f, 12.414f, 15.75f, 12f)
                curveTo(15.75f, 11.586f, 15.414f, 11.25f, 15f, 11.25f)
                horizontalLineTo(12.75f)
                verticalLineTo(9f)
                close()
            }
        }.build()

        return _Add!!
    }

@Suppress("ObjectPropertyName")
private var _Add: ImageVector? = null

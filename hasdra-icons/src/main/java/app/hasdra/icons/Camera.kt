package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Camera: ImageVector
    get() {
        if (_Camera != null) {
            return _Camera!!
        }
        _Camera = ImageVector.Builder(
            name = "Camera",
            defaultWidth = 200.dp,
            defaultHeight = 200.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(
                fill = SolidColor(Color(0xFF1C274C)),
                pathFillType = PathFillType.EvenOdd
            ) {
                moveTo(9.778f, 21f)
                horizontalLineTo(14.222f)
                curveTo(17.343f, 21f, 18.904f, 21f, 20.025f, 20.265f)
                curveTo(20.51f, 19.946f, 20.927f, 19.537f, 21.251f, 19.061f)
                curveTo(22f, 17.96f, 22f, 16.428f, 22f, 13.364f)
                curveTo(22f, 10.299f, 22f, 8.767f, 21.251f, 7.667f)
                curveTo(20.927f, 7.19f, 20.51f, 6.781f, 20.025f, 6.463f)
                curveTo(19.304f, 5.99f, 18.403f, 5.821f, 17.022f, 5.761f)
                curveTo(16.363f, 5.761f, 15.796f, 5.271f, 15.667f, 4.636f)
                curveTo(15.473f, 3.685f, 14.622f, 3f, 13.634f, 3f)
                horizontalLineTo(10.366f)
                curveTo(9.378f, 3f, 8.527f, 3.685f, 8.333f, 4.636f)
                curveTo(8.204f, 5.271f, 7.637f, 5.761f, 6.978f, 5.761f)
                curveTo(5.597f, 5.821f, 4.696f, 5.99f, 3.975f, 6.463f)
                curveTo(3.49f, 6.781f, 3.073f, 7.19f, 2.749f, 7.667f)
                curveTo(2f, 8.767f, 2f, 10.299f, 2f, 13.364f)
                curveTo(2f, 16.428f, 2f, 17.96f, 2.749f, 19.061f)
                curveTo(3.073f, 19.537f, 3.49f, 19.946f, 3.975f, 20.265f)
                curveTo(5.096f, 21f, 6.657f, 21f, 9.778f, 21f)
                close()
                moveTo(12f, 9.273f)
                curveTo(9.699f, 9.273f, 7.833f, 11.104f, 7.833f, 13.364f)
                curveTo(7.833f, 15.623f, 9.699f, 17.455f, 12f, 17.455f)
                curveTo(14.301f, 17.455f, 16.167f, 15.623f, 16.167f, 13.364f)
                curveTo(16.167f, 11.104f, 14.301f, 9.273f, 12f, 9.273f)
                close()
                moveTo(12f, 10.909f)
                curveTo(10.619f, 10.909f, 9.5f, 12.008f, 9.5f, 13.364f)
                curveTo(9.5f, 14.719f, 10.619f, 15.818f, 12f, 15.818f)
                curveTo(13.381f, 15.818f, 14.5f, 14.719f, 14.5f, 13.364f)
                curveTo(14.5f, 12.008f, 13.381f, 10.909f, 12f, 10.909f)
                close()
                moveTo(16.722f, 10.091f)
                curveTo(16.722f, 9.639f, 17.095f, 9.273f, 17.556f, 9.273f)
                horizontalLineTo(18.667f)
                curveTo(19.127f, 9.273f, 19.5f, 9.639f, 19.5f, 10.091f)
                curveTo(19.5f, 10.543f, 19.127f, 10.909f, 18.667f, 10.909f)
                horizontalLineTo(17.556f)
                curveTo(17.095f, 10.909f, 16.722f, 10.543f, 16.722f, 10.091f)
                close()
            }
        }.build()

        return _Camera!!
    }

@Suppress("ObjectPropertyName")
private var _Camera: ImageVector? = null

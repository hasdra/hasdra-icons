package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Back: ImageVector
    get() {
        if (_Back != null) {
            return _Back!!
        }
        _Back = ImageVector.Builder(
            name = "Back",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 2400f,
            viewportHeight = 2400f
        ).apply {
            path(fill = SolidColor(Color.White)) {
                moveTo(1187.56f, 255.25f)
                lineToRelative(-914.64f, 782.29f)
                curveToRelative(-51.87f, 44.36f, -77.43f, 108.52f, -75.02f, 172.14f)
                lineToRelative(0.18f, 4.05f)
                lineToRelative(0f, 0.02f)
                curveToRelative(2.95f, 57.07f, 28.32f, 112.95f, 74.84f, 152.94f)
                lineToRelative(751.97f, 646.65f)
                curveToRelative(89.65f, 77.09f, 226.34f, 65.88f, 303.05f, -24.09f)
                lineToRelative(0f, 0f)
                curveToRelative(76.72f, -89.97f, 65.54f, -225.98f, -24.09f, -303.06f)
                lineToRelative(-312.75f, -268.95f)
                lineToRelative(992.02f, 0f)
                curveToRelative(118.24f, 0f, 214.97f, -96.73f, 214.97f, -214.97f)
                lineToRelative(0f, 0f)
                curveToRelative(0f, -118.24f, -96.73f, -214.97f, -214.97f, -214.97f)
                lineToRelative(-990f, 0f)
                lineToRelative(473.4f, -404.9f)
                curveToRelative(89.84f, -76.85f, 100.81f, -213.09f, 24.09f, -303.06f)
                lineToRelative(0f, 0f)
                curveToRelative(-76.71f, -89.97f, -213.2f, -100.92f, -303.05f, -24.09f)
                close()
            }
        }.build()

        return _Back!!
    }

@Suppress("ObjectPropertyName")
private var _Back: ImageVector? = null

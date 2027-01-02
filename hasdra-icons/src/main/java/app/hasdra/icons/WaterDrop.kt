package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.WaterDrop: ImageVector
    get() {
        if (_WaterDrop != null) {
            return _WaterDrop!!
        }
        _WaterDrop = ImageVector.Builder(
            name = "WaterDrop",
            defaultWidth = 446.18.dp,
            defaultHeight = 495.75.dp,
            viewportWidth = 446.18f,
            viewportHeight = 495.75f
        ).apply {
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.5f,
                strokeAlpha = 0.5f
            ) {
                moveTo(213.46f, 495.75f)
                horizontalLineToRelative(19.26f)
                curveToRelative(117.89f, 0f, 213.46f, -97.74f, 213.46f, -218.31f)
                verticalLineToRelative(-6.56f)
                curveToRelative(0f, -114.31f, -67.64f, -217.25f, -171.12f, -260.45f)
                curveToRelative(-33.31f, -13.91f, -70.63f, -13.91f, -103.94f, 0f)
                curveTo(67.63f, 53.63f, 0f, 156.57f, 0f, 270.88f)
                verticalLineToRelative(6.56f)
                curveTo(0f, 398.01f, 95.57f, 495.75f, 213.46f, 495.75f)
                close()
            }
            path(
                stroke = SolidColor(Color(0xFF292D32)),
                strokeLineWidth = 54f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(184.65f, 98.71f)
                reflectiveCurveToRelative(-74.88f, 47.74f, -96.56f, 140.96f)
            }
        }.build()

        return _WaterDrop!!
    }

@Suppress("ObjectPropertyName")
private var _WaterDrop: ImageVector? = null

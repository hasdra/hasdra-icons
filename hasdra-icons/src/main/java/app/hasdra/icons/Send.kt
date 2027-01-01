package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Send: ImageVector
    get() {
        if (_Send != null) {
            return _Send!!
        }
        _Send = ImageVector.Builder(
            name = "Send",
            defaultWidth = 199.97491.dp,
            defaultHeight = 200.dp,
            viewportWidth = 478.44f,
            viewportHeight = 478.5f
        ).apply {
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.4f,
                strokeAlpha = 0.4f
            ) {
                moveTo(115.42f, 86.34f)
                lineTo(344.04f, 10.05f)
                curveToRelative(102.65f, -34.22f, 158.41f, 21.8f, 124.45f, 124.45f)
                lineToRelative(-76.29f, 228.62f)
                curveToRelative(-51.2f, 153.85f, -135.35f, 153.85f, -186.54f, 0f)
                lineToRelative(-22.56f, -67.93f)
                lineToRelative(-67.93f, -22.56f)
                curveToRelative(-153.59f, -50.94f, -153.59f, -134.84f, 0.25f, -186.29f)
                close()
            }
            path(
                stroke = SolidColor(Color(0xFF292D32)),
                strokeLineWidth = 59f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(233.42f, 237.21f)
                lineTo(373.23f, 104.73f)
            }
        }.build()

        return _Send!!
    }

@Suppress("ObjectPropertyName")
private var _Send: ImageVector? = null

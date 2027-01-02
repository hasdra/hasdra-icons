package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Verified: ImageVector
    get() {
        if (_Verified != null) {
            return _Verified!!
        }
        _Verified = ImageVector.Builder(
            name = "Verified",
            defaultWidth = 505.77.dp,
            defaultHeight = 505.77.dp,
            viewportWidth = 505.77f,
            viewportHeight = 505.77f
        ).apply {
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.5f,
                strokeAlpha = 0.5f
            ) {
                moveTo(192f, 30.35f)
                curveToRelative(-6.16f, 5.25f, -9.24f, 7.88f, -12.53f, 10.08f)
                curveToRelative(-7.54f, 5.05f, -16f, 8.56f, -24.9f, 10.32f)
                curveToRelative(-3.89f, 0.76f, -7.92f, 1.09f, -15.99f, 1.73f)
                horizontalLineToRelative(0f)
                curveToRelative(-20.26f, 1.62f, -30.4f, 2.42f, -38.85f, 5.41f)
                curveToRelative(-19.55f, 6.91f, -34.93f, 22.29f, -41.84f, 41.84f)
                curveToRelative(-2.99f, 8.45f, -3.79f, 18.59f, -5.41f, 38.85f)
                horizontalLineToRelative(0f)
                curveToRelative(-0.64f, 8.07f, -0.97f, 12.1f, -1.73f, 15.99f)
                curveToRelative(-1.76f, 8.9f, -5.27f, 17.36f, -10.32f, 24.9f)
                curveToRelative(-2.2f, 3.29f, -4.83f, 6.37f, -10.08f, 12.53f)
                horizontalLineToRelative(0f)
                curveToRelative(-13.18f, 15.47f, -19.78f, 23.21f, -23.64f, 31.3f)
                curveToRelative(-8.95f, 18.71f, -8.95f, 40.46f, 0f, 59.17f)
                curveToRelative(3.86f, 8.09f, 10.46f, 15.82f, 23.64f, 31.3f)
                horizontalLineToRelative(0f)
                curveToRelative(5.25f, 6.16f, 7.88f, 9.24f, 10.08f, 12.52f)
                curveToRelative(5.05f, 7.54f, 8.56f, 16.01f, 10.32f, 24.91f)
                curveToRelative(0.76f, 3.89f, 1.09f, 7.92f, 1.73f, 15.98f)
                horizontalLineToRelative(0f)
                curveToRelative(1.62f, 20.27f, 2.42f, 30.4f, 5.41f, 38.86f)
                curveToRelative(6.91f, 19.55f, 22.29f, 34.93f, 41.84f, 41.84f)
                curveToRelative(8.45f, 2.98f, 18.59f, 3.79f, 38.85f, 5.41f)
                horizontalLineToRelative(0f)
                curveToRelative(8.07f, 0.64f, 12.1f, 0.97f, 15.99f, 1.73f)
                curveToRelative(8.9f, 1.76f, 17.36f, 5.27f, 24.9f, 10.32f)
                curveToRelative(3.29f, 2.2f, 6.37f, 4.83f, 12.53f, 10.07f)
                curveToRelative(15.47f, 13.19f, 23.21f, 19.78f, 31.3f, 23.65f)
                curveToRelative(18.71f, 8.94f, 40.46f, 8.94f, 59.17f, 0f)
                curveToRelative(8.09f, -3.87f, 15.82f, -10.46f, 31.3f, -23.65f)
                curveToRelative(6.16f, -5.24f, 9.24f, -7.87f, 12.52f, -10.07f)
                curveToRelative(7.54f, -5.05f, 16.01f, -8.56f, 24.91f, -10.32f)
                curveToRelative(3.89f, -0.76f, 7.92f, -1.09f, 15.98f, -1.73f)
                horizontalLineToRelative(0f)
                curveToRelative(20.27f, -1.62f, 30.4f, -2.43f, 38.86f, -5.41f)
                curveToRelative(19.55f, -6.91f, 34.93f, -22.29f, 41.84f, -41.84f)
                curveToRelative(2.98f, -8.46f, 3.79f, -18.59f, 5.41f, -38.85f)
                horizontalLineToRelative(0f)
                curveToRelative(0.64f, -8.07f, 0.97f, -12.1f, 1.73f, -15.99f)
                curveToRelative(1.76f, -8.9f, 5.27f, -17.37f, 10.32f, -24.91f)
                curveToRelative(2.2f, -3.28f, 4.83f, -6.36f, 10.07f, -12.52f)
                curveToRelative(13.19f, -15.48f, 19.78f, -23.21f, 23.65f, -31.3f)
                curveToRelative(8.94f, -18.71f, 8.94f, -40.46f, 0f, -59.17f)
                curveToRelative(-3.87f, -8.09f, -10.46f, -15.83f, -23.65f, -31.3f)
                curveToRelative(-5.24f, -6.16f, -7.87f, -9.24f, -10.07f, -12.53f)
                curveToRelative(-5.05f, -7.54f, -8.56f, -16f, -10.32f, -24.9f)
                curveToRelative(-0.76f, -3.89f, -1.09f, -7.92f, -1.73f, -15.99f)
                horizontalLineToRelative(0f)
                curveToRelative(-1.62f, -20.26f, -2.43f, -30.4f, -5.41f, -38.85f)
                curveToRelative(-6.91f, -19.55f, -22.29f, -34.93f, -41.84f, -41.84f)
                curveToRelative(-8.46f, -2.99f, -18.59f, -3.79f, -38.86f, -5.41f)
                horizontalLineToRelative(0f)
                curveToRelative(-8.06f, -0.64f, -12.09f, -0.97f, -15.98f, -1.73f)
                curveToRelative(-8.9f, -1.76f, -17.37f, -5.27f, -24.91f, -10.32f)
                curveToRelative(-3.28f, -2.2f, -6.36f, -4.83f, -12.52f, -10.08f)
                curveToRelative(-15.48f, -13.18f, -23.21f, -19.78f, -31.3f, -23.64f)
                curveToRelative(-18.71f, -8.95f, -40.46f, -8.95f, -59.17f, 0f)
                curveToRelative(-8.09f, 3.86f, -15.83f, 10.46f, -31.3f, 23.64f)
                horizontalLineToRelative(0f)
                close()
            }
            path(
                stroke = SolidColor(Color(0xFF292D32)),
                strokeLineWidth = 65f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(150.93f, 258.59f)
                lineToRelative(64.17f, 64.16f)
                lineToRelative(139.73f, -139.74f)
            }
        }.build()

        return _Verified!!
    }

@Suppress("ObjectPropertyName")
private var _Verified: ImageVector? = null

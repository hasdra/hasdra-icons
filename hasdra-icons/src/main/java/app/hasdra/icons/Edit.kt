package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.Edit: ImageVector
    get() {
        if (_Edit != null) {
            return _Edit!!
        }
        _Edit = ImageVector.Builder(
            name = "Edit",
            defaultWidth = 480.48.dp,
            defaultHeight = 508.99.dp,
            viewportWidth = 480.48f,
            viewportHeight = 508.99f
        ).apply {
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.4f,
                strokeAlpha = 0.4f
            ) {
                moveTo(366.24f, 205f)
                curveToRelative(-52.09f, 0f, -94.31f, -42.22f, -94.31f, -94.3f)
                verticalLineTo(44.19f)
                curveToRelative(0f, -22.63f, -18.34f, -40.97f, -40.96f, -40.97f)
                horizontalLineToRelative(-102.38f)
                curveTo(57.57f, 3.22f, 0f, 60.79f, 0f, 131.81f)
                verticalLineToRelative(248.58f)
                curveToRelative(0f, 71.02f, 57.57f, 128.6f, 128.59f, 128.6f)
                horizontalLineToRelative(223.3f)
                curveToRelative(71.02f, 0f, 128.59f, -57.58f, 128.59f, -128.6f)
                verticalLineToRelative(-134.42f)
                curveToRelative(0f, -22.63f, -18.34f, -40.97f, -40.97f, -40.97f)
                horizontalLineTo(366.24f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(273.59f, 282.82f)
                curveToRelative(16.16f, -16.15f, 16.16f, -42.35f, 0f, -58.5f)
                curveToRelative(-16.15f, -16.16f, -42.35f, -16.16f, -58.5f, 0f)
                lineToRelative(-9.33f, 9.33f)
                quadToRelative(0.19f, 0.58f, 0.39f, 1.17f)
                curveToRelative(3.42f, 9.86f, 9.88f, 22.78f, 22.02f, 34.93f)
                curveToRelative(12.14f, 12.14f, 25.06f, 18.59f, 34.92f, 22.01f)
                quadToRelative(0.6f, 0.21f, 1.17f, 0.4f)
                lineTo(273.59f, 282.82f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(193.62f, 245.77f)
                lineToRelative(-0.4f, 0.41f)
                quadToRelative(0.19f, 0.57f, 0.4f, 1.17f)
                curveToRelative(3.42f, 9.86f, 9.87f, 22.78f, 22.02f, 34.92f)
                curveToRelative(12.14f, 12.14f, 25.06f, 18.6f, 34.92f, 22.02f)
                quadToRelative(0.59f, 0.2f, 1.16f, 0.39f)
                lineToRelative(-90.06f, 90.06f)
                curveToRelative(-6.07f, 6.07f, -9.11f, 9.11f, -12.46f, 11.72f)
                curveToRelative(-3.95f, 3.08f, -8.22f, 5.72f, -12.74f, 7.87f)
                curveToRelative(-3.83f, 1.83f, -7.91f, 3.19f, -16.05f, 5.9f)
                lineToRelative(-42.96f, 14.32f)
                curveToRelative(-4.01f, 1.34f, -8.43f, 0.3f, -11.42f, -2.69f)
                curveToRelative(-2.98f, -2.99f, -4.03f, -7.41f, -2.69f, -11.42f)
                lineToRelative(14.32f, -42.96f)
                curveToRelative(2.71f, -8.14f, 4.07f, -12.22f, 5.9f, -16.05f)
                curveToRelative(2.15f, -4.52f, 4.79f, -8.79f, 7.87f, -12.74f)
                curveToRelative(2.61f, -3.35f, 5.65f, -6.38f, 11.72f, -12.46f)
                lineTo(193.62f, 245.77f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(336.33f, 4.93f)
                curveToRelative(-10.37f, -10.37f, -28.33f, -3.29f, -28.33f, 11.12f)
                verticalLineToRelative(88.26f)
                curveToRelative(0f, 36.92f, 31.36f, 67.52f, 69.55f, 67.52f)
                curveToRelative(24.02f, 0.25f, 57.4f, 0.25f, 85.98f, 0.25f)
                curveToRelative(14.41f, 0f, 22f, -16.94f, 11.88f, -27.05f)
                curveTo(439f, 108.36f, 373.75f, 42.35f, 336.33f, 4.93f)
                close()
            }
        }.build()

        return _Edit!!
    }

@Suppress("ObjectPropertyName")
private var _Edit: ImageVector? = null

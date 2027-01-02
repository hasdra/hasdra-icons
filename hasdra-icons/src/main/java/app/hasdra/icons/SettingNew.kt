package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.SettingNew: ImageVector
    get() {
        if (_SettingNew != null) {
            return _SettingNew!!
        }
        _SettingNew = ImageVector.Builder(
            name = "SettingNew",
            defaultWidth = 507.34.dp,
            defaultHeight = 478.63.dp,
            viewportWidth = 507.34f,
            viewportHeight = 478.63f
        ).apply {
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.4f,
                strokeAlpha = 0.4f
            ) {
                moveTo(0f, 261.63f)
                verticalLineToRelative(-44.63f)
                curveToRelative(0f, -26.36f, 21.55f, -48.17f, 48.17f, -48.17f)
                curveToRelative(45.89f, 0f, 64.66f, -32.45f, 41.58f, -72.26f)
                curveToRelative(-13.18f, -22.82f, -5.32f, -52.48f, 17.75f, -65.67f)
                lineToRelative(43.87f, -25.1f)
                curveToRelative(20.03f, -11.91f, 45.89f, -4.81f, 57.8f, 15.22f)
                lineToRelative(2.79f, 4.81f)
                curveToRelative(22.82f, 39.81f, 60.35f, 39.81f, 83.42f, 0f)
                lineToRelative(2.79f, -4.81f)
                curveToRelative(11.91f, -20.03f, 37.77f, -27.13f, 57.8f, -15.22f)
                lineToRelative(43.87f, 25.1f)
                curveToRelative(23.07f, 13.19f, 30.93f, 42.85f, 17.75f, 65.67f)
                curveToRelative(-23.08f, 39.81f, -4.31f, 72.26f, 41.58f, 72.26f)
                curveToRelative(26.37f, 0f, 48.17f, 21.55f, 48.17f, 48.17f)
                verticalLineToRelative(44.63f)
                curveToRelative(0f, 26.37f, -21.55f, 48.17f, -48.17f, 48.17f)
                curveToRelative(-45.89f, 0f, -64.66f, 32.45f, -41.58f, 72.26f)
                curveToRelative(13.18f, 23.07f, 5.32f, 52.48f, -17.75f, 65.67f)
                lineToRelative(-43.87f, 25.1f)
                curveToRelative(-20.03f, 11.92f, -45.89f, 4.82f, -57.8f, -15.21f)
                lineToRelative(-2.79f, -4.82f)
                curveToRelative(-22.82f, -39.81f, -60.35f, -39.81f, -83.42f, 0f)
                lineToRelative(-2.79f, 4.82f)
                curveToRelative(-11.91f, 20.03f, -37.77f, 27.13f, -57.8f, 15.21f)
                lineToRelative(-43.87f, -25.1f)
                curveToRelative(-23.07f, -13.19f, -30.93f, -42.85f, -17.75f, -65.67f)
                curveToRelative(23.08f, -39.81f, 4.31f, -72.26f, -41.58f, -72.26f)
                curveTo(21.55f, 309.8f, 0f, 288f, 0f, 261.63f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(253.54f, 122.61f)
                curveToRelative(-64.45f, 0f, -116.71f, 52.25f, -116.71f, 116.71f)
                reflectiveCurveToRelative(52.26f, 116.71f, 116.71f, 116.71f)
                reflectiveCurveToRelative(116.71f, -52.26f, 116.71f, -116.71f)
                reflectiveCurveTo(318f, 122.61f, 253.54f, 122.61f)
                close()
                moveTo(320.74f, 239.32f)
                curveToRelative(0f, 9.41f, -7.63f, 17.05f, -17.05f, 17.05f)
                horizontalLineToRelative(-32.97f)
                verticalLineToRelative(32.97f)
                curveToRelative(0f, 9.42f, -7.63f, 17.05f, -17.05f, 17.05f)
                horizontalLineToRelative(0f)
                curveToRelative(-9.42f, 0f, -17.05f, -7.63f, -17.05f, -17.05f)
                verticalLineToRelative(-32.97f)
                horizontalLineToRelative(-32.97f)
                curveToRelative(-9.42f, 0f, -17.05f, -7.64f, -17.05f, -17.05f)
                horizontalLineToRelative(0f)
                curveToRelative(0f, -9.42f, 7.63f, -17.06f, 17.05f, -17.06f)
                horizontalLineToRelative(32.97f)
                verticalLineToRelative(-32.96f)
                curveToRelative(0f, -9.42f, 7.63f, -17.06f, 17.05f, -17.06f)
                horizontalLineToRelative(0f)
                curveToRelative(9.42f, 0f, 17.05f, 7.64f, 17.05f, 17.06f)
                verticalLineToRelative(32.96f)
                horizontalLineToRelative(32.97f)
                curveTo(313.11f, 222.26f, 320.74f, 229.9f, 320.74f, 239.32f)
                horizontalLineTo(320.74f)
                close()
            }
        }.build()

        return _SettingNew!!
    }

@Suppress("ObjectPropertyName")
private var _SettingNew: ImageVector? = null

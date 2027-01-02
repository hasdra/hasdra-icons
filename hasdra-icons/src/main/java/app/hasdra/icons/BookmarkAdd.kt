package app.hasdra.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HasdraIcons.BookmarkAdd: ImageVector
    get() {
        if (_BookmarkAdd != null) {
            return _BookmarkAdd!!
        }
        _BookmarkAdd = ImageVector.Builder(
            name = "BookmarkAdd",
            defaultWidth = 452.87.dp,
            defaultHeight = 512.dp,
            viewportWidth = 452.87f,
            viewportHeight = 512f
        ).apply {
            path(
                fill = SolidColor(Color(0xFF292D32)),
                fillAlpha = 0.4f,
                strokeAlpha = 0.4f
            ) {
                moveTo(452.87f, 138.38f)
                verticalLineToRelative(235.24f)
                curveToRelative(0f, 83.03f, -37.74f, 138.38f, -125.8f, 138.38f)
                horizontalLineTo(125.8f)
                curveToRelative(-88.06f, 0f, -125.8f, -55.35f, -125.8f, -138.38f)
                verticalLineToRelative(-235.24f)
                curveTo(0f, 55.35f, 37.74f, 0f, 125.8f, 0f)
                horizontalLineToRelative(201.27f)
                curveTo(415.13f, 0f, 452.87f, 55.35f, 452.87f, 138.38f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF292D32)),
                pathFillType = PathFillType.EvenOdd
            ) {
                moveTo(125.8f, 0f)
                curveToRelative(-9.27f, 0f, -17.98f, 0.62f, -26.15f, 1.82f)
                curveToRelative(-0.92f, 15.06f, -0.92f, 33.27f, -0.92f, 55.58f)
                verticalLineToRelative(70.85f)
                curveToRelative(0f, 43.94f, 0f, 65.91f, 10.41f, 75.51f)
                curveToRelative(4.97f, 4.58f, 11.24f, 7.46f, 17.92f, 8.22f)
                curveToRelative(14.01f, 1.6f, 30.37f, -12.86f, 63.08f, -41.8f)
                curveToRelative(14.46f, -12.79f, 21.69f, -19.18f, 30.05f, -20.87f)
                curveToRelative(4.12f, -0.83f, 8.36f, -0.83f, 12.48f, 0f)
                curveToRelative(8.37f, 1.69f, 15.6f, 8.08f, 30.06f, 20.87f)
                curveToRelative(32.71f, 28.94f, 49.07f, 43.4f, 63.08f, 41.8f)
                curveToRelative(6.68f, -0.76f, 12.95f, -3.64f, 17.92f, -8.22f)
                curveToRelative(10.41f, -9.6f, 10.41f, -31.57f, 10.41f, -75.51f)
                verticalLineTo(57.4f)
                curveToRelative(0f, -22.31f, 0f, -40.52f, -0.92f, -55.58f)
                curveToRelative(-8.17f, -1.2f, -16.88f, -1.82f, -26.15f, -1.82f)
                horizontalLineTo(125.8f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(224.83f, 237.82f)
                lineTo(228.04f, 237.82f)
                arcTo(29.54f, 29.54f, 0f, isMoreThanHalf = false, isPositiveArc = true, 257.58f, 267.36f)
                lineTo(257.58f, 436.28f)
                arcTo(29.54f, 29.54f, 0f, isMoreThanHalf = false, isPositiveArc = true, 228.04f, 465.82f)
                lineTo(224.83f, 465.82f)
                arcTo(29.54f, 29.54f, 0f, isMoreThanHalf = false, isPositiveArc = true, 195.29f, 436.28f)
                lineTo(195.29f, 267.36f)
                arcTo(29.54f, 29.54f, 0f, isMoreThanHalf = false, isPositiveArc = true, 224.83f, 237.82f)
                close()
            }
            path(fill = SolidColor(Color(0xFF292D32))) {
                moveTo(104.54f, 353.42f)
                lineTo(104.54f, 350.21f)
                arcTo(29.54f, 29.54f, 0f, isMoreThanHalf = false, isPositiveArc = true, 134.08f, 320.67f)
                lineTo(318.8f, 320.67f)
                arcTo(29.54f, 29.54f, 0f, isMoreThanHalf = false, isPositiveArc = true, 348.34f, 350.21f)
                lineTo(348.34f, 353.42f)
                arcTo(29.54f, 29.54f, 0f, isMoreThanHalf = false, isPositiveArc = true, 318.8f, 382.96f)
                lineTo(134.08f, 382.96f)
                arcTo(29.54f, 29.54f, 0f, isMoreThanHalf = false, isPositiveArc = true, 104.54f, 353.42f)
                close()
            }
        }.build()

        return _BookmarkAdd!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkAdd: ImageVector? = null

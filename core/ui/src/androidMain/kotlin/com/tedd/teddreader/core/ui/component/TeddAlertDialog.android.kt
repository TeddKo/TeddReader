package com.tedd.teddreader.core.ui.component

import androidx.compose.material3.AlertDialog
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.tedd.teddreader.core.designsystem.teddReaderColors
import com.tedd.teddreader.core.designsystem.teddReaderShapes
import com.tedd.teddreader.core.designsystem.teddReaderTypography

/**
 * Android 구현체: 서피스, 모양, 활자를 앱 스케일에 고정한 Material의 [AlertDialog].
 *
 * @param onDismissRequest 사용자가 결정을 내리지 않고 닫을 때 호출된다.
 * @param confirmButton 다이얼로그가 물었던 작업을 실제로 수행하는 액션.
 * @param modifier 다이얼로그 서피스에 적용되는 modifier.
 * @param dismissButton 명시적인 취소 액션이며, null이면 생략된다.
 * @param title 다이얼로그 제목이며, null이면 생략된다.
 * @param text 다이얼로그 본문이며, null이면 생략된다.
 */
@Composable
actual fun TeddAlertDialog(
    onDismissRequest: () -> Unit,
    confirmButton: @Composable () -> Unit,
    modifier: Modifier,
    dismissButton: (@Composable () -> Unit)?,
    title: String?,
    text: (@Composable () -> Unit)?,
) {
    val colors = teddReaderColors()
    val typography = teddReaderTypography()

    AlertDialog(
        onDismissRequest = onDismissRequest,
        confirmButton = confirmButton,
        modifier = modifier,
        dismissButton = dismissButton,
        title = title?.let { { TeddText(text = it, style = typography.titleLarge) } },
        text = text,
        shape = teddReaderShapes().large,
        containerColor = colors.surfaceContainerLow,
        titleContentColor = colors.onSurface,
        textContentColor = colors.onSurfaceVariant,
    )
}

package com.tedd.teddreader.core.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.tedd.teddreader.core.designsystem.teddReaderSpacing
import com.tedd.teddreader.core.ui.LocalTeddContentColor
import com.tedd.teddreader.core.ui.LocalTeddOnGlass
import io.tedd.cmp.hig.components.foundation.HigTheme
import io.tedd.cmp.hig.components.presentation.HigAlert

/**
 * iOS 구현체: 항상 표시 상태인 HIG 알림에 제목을 싣고, 본문과 버튼 행은 HIG 알림의 콘텐츠 슬롯에 넣는다.
 *
 * HIG 알림의 액션은 문자열 라벨 DSL 이라 호출부가 넘기는 컴포저블 버튼([confirmButton],
 * [dismissButton])을 받을 수 없으므로, 액션 DSL 은 비워 두고 버튼을 슬롯 안의 끝 정렬 행으로 배치해
 * 공개 시그니처를 그대로 유지한다. 알림의 스크림 탭은 닫기가 아니며, 뒤로 가기 제스처만
 * [onDismissRequest]로 전달된다. 버튼 행은 긴 현지화 라벨이 폭을 넘으면 다음 줄로 넘어가는 [FlowRow]다.
 *
 * HIG 알림의 제목은 비울 수 없는 문자열이라 [title]이 null 이면 빈 제목이 들어가 헤더 여백과 창 제목
 * 접근성 속성이 비어 남고, 액션 DSL 을 비워 둔 탓에 버튼 영역 여백도 남는다. 두 잔여 여백은 라이브러리
 * 쪽 변경 없이는 제거할 수 없는 한계다. 슬롯 본문은 글래스 위 콘텐츠로 표시해 배경을 칠하지 않고 HIG 라벨 색을
 * 그대로 쓰며, 보조 본문만 HIG 보조 라벨 색을 쓴다.
 *
 * @param onDismissRequest 사용자가 결정을 내리지 않고 뒤로 가기 제스처로 닫을 때 호출된다.
 * @param confirmButton 다이얼로그가 물었던 작업을 실제로 수행하는 액션.
 * @param modifier 알림 서피스에 적용되는 modifier.
 * @param dismissButton 명시적인 취소 액션이며, null이면 생략된다.
 * @param title 알림 제목이며, null이면 내용 없는 제목이 들어간다.
 * @param text 알림 본문이며, null이면 생략된다.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
actual fun TeddAlertDialog(
    onDismissRequest: () -> Unit,
    confirmButton: @Composable () -> Unit,
    modifier: Modifier,
    dismissButton: (@Composable () -> Unit)?,
    title: String?,
    text: (@Composable () -> Unit)?,
) {
    val spacing = teddReaderSpacing()

    HigAlert(
        visible = true,
        onDismissRequest = onDismissRequest,
        title = title.orEmpty(),
        modifier = modifier,
        textField = {
            CompositionLocalProvider(LocalTeddOnGlass provides true) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(spacing.medium),
                ) {
                    if (text != null) {
                        CompositionLocalProvider(LocalTeddContentColor provides HigTheme.colors.secondaryLabel) {
                            text()
                        }
                    }
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(spacing.small, Alignment.End),
                        verticalArrangement = Arrangement.spacedBy(spacing.small),
                        itemVerticalAlignment = Alignment.CenterVertically,
                    ) {
                        dismissButton?.invoke()
                        confirmButton()
                    }
                }
            }
        },
        actions = {},
    )
}

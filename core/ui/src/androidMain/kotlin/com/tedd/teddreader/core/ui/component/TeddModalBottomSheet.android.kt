package com.tedd.teddreader.core.ui.component

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

/**
 * Android 구현체: 부분 펼침을 건너뛰는 Material의 [ModalBottomSheet] 위에 시각적 드래그 핸들과
 * [TeddSheetContent]를 올린다. 기본 드래그 핸들 슬롯은 비활성화하고 같은 핸들을 일반 콘텐츠로 그려 추가
 * 탭-토글 액션이 노출되지 않게 한다.
 *
 * @param title 시트 헤더 텍스트.
 * @param onDismissRequest 사용자가 시트를 닫을 때 호출된다.
 * @param modifier 내부 [ModalBottomSheet]에 적용되는 modifier.
 * @param description [title] 아래 흐린 색상으로 표시되는 두 번째 헤더 줄. null이면 생략된다.
 * @param contentPadding 헤더 아래, [content] 주위의 패딩. null이면 테마 기본 조합을 사용한다.
 * @param content 시트의 본문.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
actual fun TeddModalBottomSheet(
    title: String,
    onDismissRequest: () -> Unit,
    modifier: Modifier,
    description: String?,
    contentPadding: PaddingValues?,
    content: @Composable ColumnScope.() -> Unit,
) {
    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        modifier = modifier,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        dragHandle = null,
    ) {
        BottomSheetDefaults.DragHandle(
            modifier = Modifier.align(Alignment.CenterHorizontally),
        )
        TeddSheetContent(
            title = title,
            description = description,
            contentPadding = contentPadding,
            content = content,
        )
    }
}

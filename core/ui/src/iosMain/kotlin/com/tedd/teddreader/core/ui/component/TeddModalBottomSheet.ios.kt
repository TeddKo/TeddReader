package com.tedd.teddreader.core.ui.component

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import com.tedd.teddreader.core.designsystem.teddReaderColors
import com.tedd.teddreader.core.ui.LocalTeddContentColor
import io.tedd.cmp.hig.components.presentation.HigSheet
import io.tedd.cmp.hig.components.presentation.SheetDetent
import io.tedd.cmp.hig.components.presentation.rememberHigSheetState

/**
 * iOS 구현체: 중간과 큰 두 detent 로 정착하는 HIG 시트 위에 [TeddSheetContent]를 올린다. Android 가
 * 부분 펼침 없이 본문 전체를 보여 주므로 큰 detent 에서 시작해 하단 버튼이 잘리지 않게 하고, 사용자는
 * 중간 detent 로 내릴 수 있다. 그래버는 HIG 시트가 그린다. 오버레이 계층은 HIG 라벨 색을 기본 콘텐츠 색으로
 * 발행하므로 시트 본문에 앱 표면 위 글자색을 다시 발행한다.
 *
 * @param title 시트 헤더 텍스트.
 * @param onDismissRequest 아래로 끌어 닫기, 스크림 탭, 뒤로 가기로 시트가 닫힐 때 호출된다.
 * @param modifier [HigSheet]에 적용되는 modifier.
 * @param description [title] 아래 흐린 색상으로 표시되는 두 번째 헤더 줄. null이면 생략된다.
 * @param contentPadding 헤더 아래, [content] 주위의 패딩. null이면 테마 기본 조합을 사용한다.
 * @param content 시트의 본문.
 */
@Composable
actual fun TeddModalBottomSheet(
    title: String,
    onDismissRequest: () -> Unit,
    modifier: Modifier,
    description: String?,
    contentPadding: PaddingValues?,
    content: @Composable ColumnScope.() -> Unit,
) {
    val state = rememberHigSheetState(
        initial = SheetDetent.Large,
        detents = listOf(SheetDetent.Medium, SheetDetent.Large),
    )

    val contentColor = teddReaderColors().onSurface

    HigSheet(
        state = state,
        onDismissRequest = onDismissRequest,
        modifier = modifier,
    ) {
        CompositionLocalProvider(LocalTeddContentColor provides contentColor) {
            TeddSheetContent(
                title = title,
                description = description,
                contentPadding = contentPadding,
                content = content,
            )
        }
    }
}

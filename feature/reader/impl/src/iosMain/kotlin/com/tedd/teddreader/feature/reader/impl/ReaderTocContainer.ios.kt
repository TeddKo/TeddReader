package com.tedd.teddreader.feature.reader.impl

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.movableContentOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import com.tedd.teddreader.core.designsystem.teddReaderSpacing
import com.tedd.teddreader.core.designsystem.teddReaderTypography
import com.tedd.teddreader.core.ui.LocalTeddOnGlass
import com.tedd.teddreader.core.ui.component.TeddText
import com.tedd.teddreader.core.ui.extension.teddClickable
import io.tedd.cmp.hig.components.adaptive.HigSizeClass
import io.tedd.cmp.hig.components.adaptive.higSizeClass
import io.tedd.cmp.hig.components.foundation.HigBackHandler
import io.tedd.cmp.hig.components.navigation.HigSidebar
import io.tedd.cmp.hig.components.navigation.HigSplitView
import io.tedd.cmp.hig.components.navigation.SplitMetrics
import io.tedd.cmp.hig.components.navigation.SplitVisibility
import io.tedd.cmp.hig.components.presentation.HigSheet
import io.tedd.cmp.hig.components.presentation.SheetDetent
import io.tedd.cmp.hig.components.presentation.rememberHigSheetState

/**
 * iOS 구현체: 가로 크기 클래스에 따라 목차를 다른 면에 보여준다. Compact(iPhone, 접힌 듀오)에서는
 * 아래에서 올라오는 HIG 시트로, Regular(펼친 듀오, iPad)에서는 HIG 분할 뷰의 글래스 사이드바 패널로
 * 보여준다. 분할 뷰는 리더 콘텐츠를 상세 열로 두고 [open]에 따라 사이드바 열을 보이거나 숨기며, 사이드바가
 * 보이는 동안 상세 열은 그 폭만큼 좁아진다. 사이드바 행은 [sidebar]의 행을 HIG 사이드바로 그리고, 현재 챕터
 * 행이 선택 상태로 표시된다. 어느 쪽이든 [content]는 이동 가능한 컴포지션 콘텐츠로 한 번만 만들어 두 면
 * 사이를 옮겨 그리므로, 목차를 여닫거나 크기 클래스가 바뀌어도 리더의 페이지 상태와 제스처 상태가 초기화되지
 * 않는다. 시트는 아래로 끌기·스크림 탭·뒤로 가기로, 사이드바는 리더 영역 탭·뒤로 가기로 닫히며 모두
 * [onDismiss]로 호출자의 열림 상태를 되돌린다. 세로로 화면을 가르는 폴드는 분할 뷰가 직접 비켜 배치한다.
 *
 * @param open 목차를 보여줄지 여부.
 * @param onDismiss 사용자가 목차를 직접 닫았을 때 호출된다.
 * @param tocContent 시트 안에 그릴 목차 본문.
 * @param sidebar 사이드바가 행 단위로 그리는 목차 모델.
 * @param content 목차 옆에 놓이는 리더 콘텐츠.
 */
@Composable
internal actual fun ReaderTocContainer(
    open: Boolean,
    onDismiss: () -> Unit,
    tocContent: @Composable () -> Unit,
    sidebar: ReaderTocSidebarModel,
    content: @Composable () -> Unit,
) {
    val latestContent by rememberUpdatedState(content)
    val readerContent = remember { movableContentOf { latestContent() } }
    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val usesSidebar = readerTocUsesSidebar(maxWidth.value)
        if (usesSidebar) {
            if (open) HigBackHandler(onBack = onDismiss)
            HigSplitView(
                columnVisibility = if (open) SplitVisibility.Automatic else SplitVisibility.DetailOnly,
                sidebar = { ReaderTocSidebar(sidebar) },
                detail = {
                    Box(modifier = Modifier.fillMaxSize()) {
                        readerContent()
                        if (open) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .pointerInput(onDismiss) { detectTapGestures { onDismiss() } },
                            )
                        }
                    }
                },
            )
        } else {
            Box(modifier = Modifier.fillMaxSize()) {
                readerContent()
            }
        }
        if (open && !usesSidebar) {
            val sheetState = rememberHigSheetState(
                initial = SheetDetent.Medium,
                detents = listOf(SheetDetent.Medium, SheetDetent.Large),
            )
            HigSheet(state = sheetState, onDismissRequest = onDismiss) {
                Box(modifier = Modifier.fillMaxSize()) {
                    CompositionLocalProvider(LocalTeddOnGlass provides true) {
                        tocContent()
                    }
                }
            }
        }
    }
}

/**
 * 글래스 패널 위에 그리는 목차 사이드바 본문. 표제와 설명 글자가 글래스 위에 놓이므로 글래스 위 글자색을 쓴다.
 * 행은 중첩을 평탄화해 최상위 항목으로 나열한다. HIG 사이드바의 섹션 머리는 이동 대상이 될 수 없고 접힘 상태를
 * 제목으로 구분하므로, 이동 가능한 목차 항목을 섹션으로 옮기지 않는다.
 *
 * @param sidebar 그릴 목차 모델.
 */
@Composable
private fun ReaderTocSidebar(sidebar: ReaderTocSidebarModel) {
    val spacing = teddReaderSpacing()
    val rowsByKey = remember(sidebar.rows) { sidebar.rows.associateBy { it.key } }
    CompositionLocalProvider(LocalTeddOnGlass provides true) {
        HigSidebar(
            selected = sidebar.selectedKey,
            onSelect = { key -> rowsByKey[key]?.let { sidebar.onLocationClick(it.location) } },
            header = {
                TeddText(
                    text = sidebar.heading,
                    modifier = Modifier.padding(horizontal = spacing.small, vertical = spacing.medium),
                    style = teddReaderTypography().titleMedium,
                )
                if (sidebar.rows.isEmpty()) {
                    TeddText(
                        text = sidebar.emptyMessage,
                        modifier = Modifier.padding(horizontal = spacing.small),
                        style = teddReaderTypography().bodyMedium,
                    )
                }
            },
        ) {
            sidebar.rows.forEach { item(key = it.key, title = it.title) }
        }
    }
}

/**
 * iOS 구현체: HIG 눌림 표시를 쓰는 목차 항목 행. 행 높이는 HIG 목록 행 높이를 하한으로 삼아 터치
 * 타깃을 확보한다.
 *
 * @param title 항목에 표시할 제목.
 * @param onClick 항목이 탭되면 호출된다.
 * @param modifier 항목 행에 적용되는 modifier.
 */
@Composable
internal actual fun ReaderTocEntry(
    title: String,
    onClick: () -> Unit,
    modifier: Modifier,
) {
    Box(
        modifier = modifier
            .heightIn(min = SplitMetrics.RowHeight.dp)
            .teddClickable(onClick = onClick),
        contentAlignment = Alignment.CenterStart,
    ) {
        TeddText(
            text = title,
            modifier = Modifier.padding(horizontal = teddReaderSpacing().small),
        )
    }
}

/**
 * 목차를 시트가 아니라 옆 사이드바로 보여줄지 정한다. 기기 종류나 방향이 아니라 창 폭의 HIG 가로
 * 크기 클래스로 판단하므로, 같은 기기도 접힘 상태나 분할 화면에 따라 알맞은 형태를 고른다.
 *
 * @param widthDp 목차 컨테이너가 차지하는 폭(dp).
 * @return 가로 크기 클래스가 Regular 이면 true.
 */
internal fun readerTocUsesSidebar(widthDp: Float): Boolean = higSizeClass(widthDp) == HigSizeClass.Regular

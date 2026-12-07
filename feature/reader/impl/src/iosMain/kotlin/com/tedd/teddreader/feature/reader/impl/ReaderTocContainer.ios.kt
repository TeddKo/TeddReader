package com.tedd.teddreader.feature.reader.impl

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.plus
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import com.tedd.teddreader.core.designsystem.teddReaderColors
import com.tedd.teddreader.core.designsystem.teddReaderSpacing
import com.tedd.teddreader.core.ui.LocalTeddOnGlass
import com.tedd.teddreader.core.ui.component.TeddText
import com.tedd.teddreader.core.ui.extension.teddClickable
import com.tedd.teddreader.core.ui.system.DisplayFold
import com.tedd.teddreader.core.ui.system.rememberDisplayFold
import io.tedd.cmp.hig.components.adaptive.HigSizeClass
import io.tedd.cmp.hig.components.adaptive.higSizeClass
import io.tedd.cmp.hig.components.foundation.HigBackHandler
import io.tedd.cmp.hig.components.foundation.HigDivider
import io.tedd.cmp.hig.components.foundation.HigGlassShape
import io.tedd.cmp.hig.components.foundation.higGlass
import io.tedd.cmp.hig.components.navigation.SplitMetrics
import io.tedd.cmp.hig.components.presentation.HigSheet
import io.tedd.cmp.hig.components.presentation.SheetDetent
import io.tedd.cmp.hig.components.presentation.rememberHigSheetState

/**
 * iOS 구현체: 가로 크기 클래스에 따라 목차를 다른 면에 보여준다. Compact(iPhone, 접힌 듀오)에서는
 * 아래에서 올라오는 HIG 시트로, Regular(펼친 듀오, iPad)에서는 리더 콘텐츠 위에 겹쳐 시작 가장자리에
 * 붙는 사이드바로 보여준다. 사이드바가 리더 폭을 줄이지 않으므로 여닫을 때 페이지 재배치가 없다. 어느 쪽이든 [content]는 같은 컴포지션 위치에 두어, 목차를 여닫거나 크기 클래스가 바뀌어도
 * 리더의 페이지 상태와 제스처 상태가 초기화되지 않는다. 시트는 아래로 끌기·스크림 탭·뒤로 가기로,
 * 사이드바는 스크림 탭·뒤로 가기로 닫히며 모두 [onDismiss]로 호출자의 열림 상태를 되돌린다. 사이드바는 세로로
 * 화면을 가르는 폴드가 있으면 그 시작 쪽 영역 안에만 놓인다.
 *
 * @param open 목차를 보여줄지 여부.
 * @param onDismiss 사용자가 목차를 직접 닫았을 때 호출된다.
 * @param tocContent 시트 또는 사이드바 안에 그릴 목차 본문.
 * @param content 목차 뒤에 놓이는 리더 콘텐츠.
 */
@Composable
internal actual fun ReaderTocContainer(
    open: Boolean,
    onDismiss: () -> Unit,
    tocContent: @Composable () -> Unit,
    content: @Composable () -> Unit,
) {
    val fold = rememberDisplayFold()
    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val containerWidthDp = maxWidth.value
        val usesSidebar = readerTocUsesSidebar(containerWidthDp)
        Box(modifier = Modifier.fillMaxSize()) {
            content()
        }
        if (open && usesSidebar) {
            HigBackHandler(onBack = onDismiss)
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(teddReaderColors().scrim.copy(alpha = ReaderTocScrimAlpha))
                    .pointerInput(onDismiss) { detectTapGestures { onDismiss() } },
            )
            Row(modifier = Modifier.fillMaxHeight()) {
                Box(
                    modifier = Modifier
                        .width(readerTocSidebarWidthDp(containerWidthDp, fold).dp)
                        .fillMaxHeight()
                        .higGlass(HigGlassShape.Rounded(0.dp))
                        .windowInsetsPadding(
                            WindowInsets.systemBars.only(WindowInsetsSides.Start + WindowInsetsSides.Vertical),
                        ),
                ) {
                    CompositionLocalProvider(LocalTeddOnGlass provides true) {
                        tocContent()
                    }
                }
                HigDivider(vertical = true)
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

/** 사이드바 뒤 리더 콘텐츠를 어둡게 하는 스크림의 불투명도. */
private const val ReaderTocScrimAlpha = 0.32f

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

/**
 * 사이드바의 폭을 정한다. 기본은 HIG 분할 뷰의 사이드바 폭이며 창 폭을 넘지 않는다. 세로로 화면을
 * 가르는 폴드가 있으면 사이드바가 힌지를 가로지르지 않도록 폴드 시작 가장자리 이내로 제한한다.
 *
 * @param widthDp 목차 컨테이너가 차지하는 폭(dp).
 * @param fold 기기의 물리적 폴드, 보고되지 않으면 null. 세로이면서 화면을 분리하는 폴드만 폭을 제한한다.
 * @return 0 이상의 사이드바 폭(dp).
 */
internal fun readerTocSidebarWidthDp(widthDp: Float, fold: DisplayFold?): Float {
    val limit = if (fold != null && fold.isVertical && fold.isSeparating) fold.startDp else widthDp
    return minOf(SplitMetrics.SidebarWidthDouble, limit).coerceAtLeast(0f)
}

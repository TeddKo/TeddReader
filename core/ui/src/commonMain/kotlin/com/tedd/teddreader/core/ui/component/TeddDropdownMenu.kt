package com.tedd.teddreader.core.ui.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.tedd.teddreader.core.designsystem.teddReaderSpacing

/**
 * 선언형 항목 목록을 담으며, 그것이 컴포즈된 위치 어디든 앵커링되는 오버플로우 메뉴.
 *
 * [TeddAlertDialog]와 같은 이유로 플랫폼의 메뉴를 새로 만드는 대신 감싼다: 메뉴는 플랫폼 팝업에서
 * 열리고, 앵커 근처 화면 안에 머물도록 스스로 위치를 잡고, 포커스를 가두었다가 복원하며, 뒤로 가기나
 * 바깥 탭에 닫힌다. 이 래퍼가 더하는 것은 앱의 서피스와 모양이며, 플랫폼 컴포넌트 import를 이 모듈
 * 안에 가두어 오버플로우 메뉴를 보여주는 화면이 `material3` import를 필요로 하지 않게 한다.
 * Android 는 Material 의 `DropdownMenu`를, iOS 는 HIG 앵커 메뉴(`HigMenu`)를 사용한다. HIG 메뉴는
 * 컴포저블 행이 아니라 선언형 항목 목록만 받으므로 내용은 [TeddMenuScope] 로 선언한다.
 *
 * 메뉴는 부모를 기준으로 스스로 위치를 잡으므로, 이를 여는 컨트롤과 같은 `Box` 안에 두어야 한다.
 * 그래서 [BoxScope]의 확장으로 선언한다. iOS 의 메뉴는 그 `Box` 전체 경계를 앵커로 삼아 여는
 * 컨트롤에서 펼쳐진다.
 *
 * @param expanded 메뉴가 표시 중인지 여부. 메뉴를 여는 컨트롤이 메뉴 자체의 컴포지션 바깥에 있으므로
 * 이 상태는 호출자가 소유한다.
 * @param onDismissRequest 사용자가 선택 없이 메뉴를 닫을 때 — 바깥 탭이나 뒤로 가기 제스처 —
 * 호출된다. [expanded]가 읽는 상태를 반드시 초기화해야 하며, 그렇지 않으면 메뉴를 다시 열 수 없다.
 * @param modifier 메뉴 서피스에 적용되는 modifier.
 * @param content 메뉴의 섹션과 항목 선언.
 */
@Composable
expect fun BoxScope.TeddDropdownMenu(
    expanded: Boolean,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    content: TeddMenuScope.() -> Unit,
)

/** [TeddDropdownMenu] 의 선언 범위: 제목이 선택적인 섹션들의 나열. */
class TeddMenuScope {
    internal val sections = mutableListOf<TeddMenuSection>()

    /**
     * 항목 묶음 하나를 추가한다. 섹션 사이에는 구분선이 놓인다.
     *
     * @param title 섹션 제목. null이면 제목 없이 표시된다.
     * @param content 섹션의 항목 선언.
     */
    fun section(title: String? = null, content: TeddMenuItemScope.() -> Unit) {
        sections += TeddMenuSection(title, TeddMenuItemScope().apply(content).items)
    }
}

/** [TeddMenuScope.section] 의 항목 선언 범위. */
class TeddMenuItemScope {
    internal val items = mutableListOf<TeddMenuItem>()

    /**
     * 메뉴 항목 한 행을 추가한다. 항목을 고르면 메뉴는 스스로 닫힌다.
     *
     * @param text 항목의 라벨.
     * @param enabled 항목이 탭에 반응할지 여부.
     * @param leadingIcon 라벨 앞에 표시되는 콘텐츠. Android 에서만 표시되며 iOS 의 HIG 메뉴 행은 무시한다.
     * @param onClick 항목이 탭될 때 호출된다.
     */
    fun item(
        text: String,
        enabled: Boolean = true,
        leadingIcon: (@Composable () -> Unit)? = null,
        onClick: () -> Unit,
    ) {
        items += TeddMenuItem(text, enabled, leadingIcon, onClick)
    }
}

internal class TeddMenuSection(val title: String?, val items: List<TeddMenuItem>)

internal class TeddMenuItem(
    val text: String,
    val enabled: Boolean,
    val leadingIcon: (@Composable () -> Unit)?,
    val onClick: () -> Unit,
)

/** 두 개의 항목과 함께 펼쳐진 [TeddDropdownMenu]를 렌더링하는 Compose 프리뷰. */
@Preview
@Composable
private fun TeddDropdownMenuPreview() {
    TeddPreviewSurface {
        Box(modifier = Modifier.padding(teddReaderSpacing().medium)) {
            TeddDropdownMenu(
                expanded = true,
                onDismissRequest = {},
            ) {
                section {
                    item("Search") {}
                    item("Document info") {}
                }
            }
        }
    }
}

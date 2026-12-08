package com.tedd.teddreader.core.ui.component

import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import io.tedd.cmp.hig.components.foundation.higAnchor
import io.tedd.cmp.hig.components.foundation.rememberHigAnchor
import io.tedd.cmp.hig.components.presentation.HigMenu

/**
 * iOS 구현체: HIG 앵커 메뉴([HigMenu])로, 팝오버가 아니라 여는 컨트롤에서 펼쳐지는 메뉴 패널이다.
 * 호출부가 메뉴를 여는 컨트롤과 같은 `Box` 안에 이 메뉴를 두므로, 그 `Box` 전체를 덮되 크기에는
 * 기여하지 않는 노드([BoxScope.matchParentSize])를 앵커로 삼는다. 행은 HIG 메뉴 행이라 눌림 효과,
 * 라벨 색, 글래스 면을 라이브러리가 그리며 앱 배경은 칠하지 않는다. 항목을 고르면 메뉴가 스스로 닫힌다.
 *
 * @param expanded 메뉴가 표시 중인지 여부.
 * @param onDismissRequest 바깥 탭이나 항목 선택으로 메뉴가 닫힐 때 호출된다.
 * @param modifier 메뉴 패널에 적용되는 modifier.
 * @param content 메뉴의 섹션과 항목 선언.
 */
@Composable
actual fun BoxScope.TeddDropdownMenu(
    expanded: Boolean,
    onDismissRequest: () -> Unit,
    modifier: Modifier,
    content: TeddMenuScope.() -> Unit,
) {
    val anchor = rememberHigAnchor()
    val sections = TeddMenuScope().apply(content).sections

    Spacer(modifier = Modifier.matchParentSize().higAnchor(anchor))
    HigMenu(
        expanded = expanded,
        onDismissRequest = onDismissRequest,
        anchor = anchor,
        modifier = modifier,
    ) {
        sections.forEach { menuSection ->
            section(menuSection.title) {
                menuSection.items.forEach { menuItem ->
                    item(title = menuItem.text, enabled = menuItem.enabled, onClick = menuItem.onClick)
                }
            }
        }
    }
}

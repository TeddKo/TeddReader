package com.tedd.teddreader.core.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.tedd.teddreader.core.designsystem.teddReaderColors
import com.tedd.teddreader.core.designsystem.teddReaderSpacing
import com.tedd.teddreader.core.designsystem.teddReaderTypography
import com.tedd.teddreader.core.ui.LocalTeddContentColor
import com.tedd.teddreader.core.ui.extension.teddClickable
import io.tedd.cmp.hig.components.foundation.higAnchor
import io.tedd.cmp.hig.components.foundation.rememberHigAnchor
import io.tedd.cmp.hig.components.presentation.HigPopover
import io.tedd.cmp.hig.components.presentation.PopoverCompactAdaptation

/** iOS 메뉴 패널 폭의 하한으로, 라벨이 짧아도 메뉴가 탭하기 좋은 폭을 유지하게 한다. */
private val DropdownMenuMinWidth = 112.dp

/** iOS 메뉴 패널 폭의 상한으로, 긴 라벨이 화면 폭을 넘어 팝오버를 밀어내지 않게 한다. */
private val DropdownMenuMaxWidth = 280.dp

/** 비활성 항목에 적용하는 투명도로, 눌러도 반응하지 않는다는 상태를 Material 비활성 표현과 비슷한 정도로 낮춘다. */
private const val DisabledItemAlpha = 0.38f

/**
 * iOS 구현체: 컴포저블 행을 그대로 담을 수 있도록 HIG 팝오버를 메뉴 패널로 사용한다. 호출부가 메뉴를 여는
 * 컨트롤과 같은 `Box` 안에 이 메뉴를 두므로, 그 `Box` 전체를 덮되 크기에는 기여하지 않는 노드
 * ([BoxScope.matchParentSize])를 앵커로 삼아 팝오버가 여는 컨트롤을 가리지 않고 그 아래에 놓이게 한다.
 * 오버레이 계층은 HIG 라벨 색을 기본 콘텐츠 색으로 발행하므로 메뉴 본문에 앱 표면 위 글자색을 다시
 * 발행한다. 컴팩트 폭에서도 시트로 바뀌지 않고 팝오버로 유지한다.
 *
 * @param expanded 메뉴가 표시 중인지 여부.
 * @param onDismissRequest 바깥 탭이나 뒤로 가기로 메뉴가 닫힐 때 호출된다.
 * @param modifier 팝오버 서피스에 적용되는 modifier.
 * @param content 메뉴의 행들.
 */
@Composable
actual fun BoxScope.TeddDropdownMenu(
    expanded: Boolean,
    onDismissRequest: () -> Unit,
    modifier: Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    val anchor = rememberHigAnchor()

    val contentColor = teddReaderColors().onSurface

    Spacer(modifier = Modifier.matchParentSize().higAnchor(anchor))
    HigPopover(
        visible = expanded,
        onDismissRequest = onDismissRequest,
        anchor = anchor,
        modifier = modifier,
        compactAdaptation = PopoverCompactAdaptation.Popover,
    ) {
        CompositionLocalProvider(LocalTeddContentColor provides contentColor) {
            Column(
                modifier = Modifier
                    .width(IntrinsicSize.Max)
                    .widthIn(min = DropdownMenuMinWidth, max = DropdownMenuMaxWidth),
                content = content,
            )
        }
    }
}

/**
 * iOS 구현체: 눌림 표시와 접근성 버튼 역할이 붙은 탭 가능한 행에 앞뒤 콘텐츠와 라벨을 가로로 배치한다.
 * 비활성이면 탭을 받지 않고 투명도만 낮춘다.
 *
 * @param text 항목의 라벨.
 * @param onClick 항목이 탭될 때 호출된다.
 * @param modifier 항목 루트에 적용되는 modifier.
 * @param enabled 항목이 탭에 반응할지 여부.
 * @param leadingIcon 라벨 앞에 표시되는 콘텐츠.
 * @param trailingIcon 라벨 뒤에 표시되는 콘텐츠.
 */
@Composable
actual fun TeddDropdownMenuItem(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier,
    enabled: Boolean,
    leadingIcon: (@Composable () -> Unit)?,
    trailingIcon: (@Composable () -> Unit)?,
) {
    val spacing = teddReaderSpacing()

    Row(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = spacing.touchTarget)
            .alpha(if (enabled) 1f else DisabledItemAlpha)
            .teddClickable(onClick = onClick, enabled = enabled, role = Role.Button)
            .padding(horizontal = spacing.medium, vertical = spacing.small),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(spacing.small),
    ) {
        leadingIcon?.invoke()
        TeddText(text = text, style = teddReaderTypography().settingTitle)
        trailingIcon?.invoke()
    }
}

package com.tedd.teddreader.feature.reader.impl

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/**
 * 리더 화면을 감싸며 목차를 플랫폼의 관용 방식으로 보여주는 컨테이너. Android 는 Material 모달
 * 드로어를, iOS 는 좁은 폭에서 HIG 시트를 넓은 폭에서 화면 옆 사이드바를 사용한다. 열림 여부의
 * 단일 진실은 호출자의 상태이며, 컨테이너는 사용자의 스와이프·스크림 탭·뒤로 가기로 닫힐 때
 * [onDismiss]를 호출해 그 상태를 되돌리게 한다. 목차 본문은 두 플랫폼이 공유하는 [tocContent]
 * 하나만 쓰므로 항목 구성과 탭 동작이 플랫폼 사이에서 갈라지지 않는다.
 *
 * @param open 목차를 보여줄지 여부.
 * @param onDismiss 사용자가 목차를 직접 닫았을 때 호출되며, 호출자는 [open]을 false 로 되돌려야 한다.
 * @param tocContent 목차 본문. 컨테이너가 제공하는 면(드로어 시트·HIG 시트·사이드바) 안에 그려진다.
 * @param content 목차가 열리거나 닫혀도 상태를 유지해야 하는 리더 콘텐츠.
 */
@Composable
internal expect fun ReaderTocContainer(
    open: Boolean,
    onDismiss: () -> Unit,
    tocContent: @Composable () -> Unit,
    content: @Composable () -> Unit,
)

/**
 * 목차의 항목 한 줄. Android 는 Material 내비게이션 드로어 항목을, iOS 는 HIG 눌림 표시를 쓰는 행을
 * 그려 공유 목차 본문이 Material 에 직접 의존하지 않게 한다.
 *
 * @param title 항목에 표시할 제목.
 * @param onClick 항목이 탭되면 호출된다.
 * @param modifier 항목 행에 적용되는 modifier(들여쓰기와 간격 포함).
 */
@Composable
internal expect fun ReaderTocEntry(
    title: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
)

package com.tedd.teddreader.core.ui.component

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/**
 * 앱의 화면 프레임: 앱 자체 배경이 이미 적용된 플랫폼 스캐폴드. Android 는 Material `Scaffold`를, iOS 는 HIG
 * 스캐폴드를 사용한다.
 *
 * 어떤 화면도 `containerColor`를 설정해야 한다는 것을 기억할 필요가 없도록 존재한다 — 이를 잊은
 * 화면은 플랫폼 스캐폴드의 기본 서피스로 렌더링되는데, 이는 리뷰를 통과할 만큼 앱 배경과 비슷하면서도 다른
 * 화면 옆에 놓이면 눈에 띄게 틀린 색이다.
 *
 * @param modifier scaffold에 적용된다.
 * @param topBar 화면의 상단 바로, 기본값은 비어 있다.
 * @param bottomBar 화면의 하단 바로, 기본값은 비어 있다.
 * @param contentWindowInsets [content]에 패딩으로 전달할 창 인셋. 기본값은 플랫폼별 스캐폴드 인셋이다.
 * @param content 화면 본문. 바들이 남긴 인셋을 전달받으며 반드시 이를 적용해야 한다.
 */
@Composable
expect fun TeddScaffold(
    modifier: Modifier = Modifier,
    topBar: @Composable () -> Unit = {},
    bottomBar: @Composable () -> Unit = {},
    contentWindowInsets: WindowInsets = teddScaffoldWindowInsets(),
    content: @Composable (PaddingValues) -> Unit,
)

/**
 * [TeddScaffold]가 본문에 인셋으로 넘기는 창 인셋의 플랫폼별 기본값.
 *
 * Android 는 Material 스캐폴드가 기본으로 쓰는 인셋을, iOS 는 시스템 바 영역을 그대로 쓴다. 공개
 * 시그니처의 기본값이 플랫폼 컴포넌트를 직접 참조하지 않도록 이 함수 뒤에 둔다.
 *
 * @return 바들이 남긴 영역을 [content]에 전달하는 데 쓰는 창 인셋.
 */
@Composable
internal expect fun teddScaffoldWindowInsets(): WindowInsets

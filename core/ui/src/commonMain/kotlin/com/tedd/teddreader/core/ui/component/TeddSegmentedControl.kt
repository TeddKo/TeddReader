package com.tedd.teddreader.core.ui.component

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/**
 * 서로 배타적인 소수의 선택지를 한 줄에 나란히 보여 주고 하나만 고르게 하는 분할 컨트롤이다. 테마
 * 모드처럼 선택지가 적고 라벨이 짧아 라디오 행 목록이 화면을 과하게 차지하는 설정에 쓰며, 선택 결과는
 * 호출자가 소유하는 [selectedIndex]로만 표현되는 상태 끌어올리기 컴포넌트이다. Android 는 Material 의
 * 단일 선택 분할 버튼 행에 앱 색상 토큰을 고정해 그리고, iOS 는 HIG 분할 컨트롤을 사용한다. 두 구현 모두
 * 각 세그먼트를 선택 상태가 보고되는 하나의 접근성 요소로 노출한다.
 *
 * @param labels 세그먼트에 표시할 라벨 목록. 2개 이상이어야 하며 순서가 곧 인덱스이다.
 * @param selectedIndex 현재 선택된 세그먼트의 인덱스. [labels] 범위 안이어야 한다.
 * @param onSelect 사용자가 세그먼트를 선택하면 그 인덱스와 함께 호출된다. 이미 선택된 세그먼트를
 * 다시 눌러도 호출될 수 있다.
 * @param modifier 컨트롤 루트에 적용되는 modifier.
 * @param enabled 컨트롤이 입력에 반응할지 여부.
 */
@Composable
expect fun TeddSegmentedControl(
    labels: List<String>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
)

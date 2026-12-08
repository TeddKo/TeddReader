package com.tedd.teddreader.core.ui.component

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.runComposeUiTest
import com.tedd.teddreader.core.designsystem.TeddReaderTheme
import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * [TeddSegmentedControl]의 iOS 구현이 세그먼트 탭을 해당 인덱스의 선택 콜백으로 전달하는지 지킨다.
 * 라벨이 인덱스로 잘못 대응되면 테마 선택이 엉뚱한 모드로 저장되므로, 마지막이 아닌 세그먼트를
 * 눌러 인덱스 대응을 확인한다.
 */
class TeddSegmentedControlIosTest {

    /** 세그먼트 라벨을 탭하면 그 세그먼트의 인덱스가 정확히 한 번 전달된다. */
    @OptIn(ExperimentalTestApi::class)
    @Test
    fun tappingSegmentReportsItsIndex() = runComposeUiTest {
        var selected by mutableIntStateOf(0)
        val reported = mutableListOf<Int>()
        setContent {
            TeddReaderTheme {
                TeddSegmentedControl(
                    labels = listOf("System", "Light", "Dark", "Sepia"),
                    selectedIndex = selected,
                    onSelect = {
                        reported += it
                        selected = it
                    },
                )
            }
        }

        onNodeWithText("Dark").performClick()
        waitForIdle()

        assertEquals(listOf(2), reported)
    }
}

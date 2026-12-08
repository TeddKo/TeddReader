package com.tedd.teddreader.core.ui.system

import androidx.compose.ui.geometry.Rect
import io.tedd.cmp.hig.components.adaptive.HigFoldState
import io.tedd.cmp.hig.components.adaptive.HigPosture
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

/** teddcmphig 폴드 상태의 [DisplayFold] 매핑 규칙을 검증한다. */
class DisplayFoldIosTest {
    @Test
    fun returnsNullWithoutRegions() {
        assertNull(displayFoldFrom(HigFoldState.None, 2f))
    }

    @Test
    fun returnsNullWhenClosed() {
        val state = HigFoldState(HigPosture.Closed, divisions = listOf(Rect(400f, 0f, 440f, 1000f)))
        assertNull(displayFoldFrom(state, 2f))
    }

    @Test
    fun ignoresStatusBarOcclusion() {
        val state = HigFoldState(HigPosture.Flat, occlusions = listOf(Rect(1734f, 0f, 1902f, 248f)))
        assertNull(displayFoldFrom(state, 2f))
    }

    @Test
    fun mapsVerticalDivisionToDp() {
        val state = HigFoldState(
            HigPosture.HalfOpened,
            occlusions = listOf(Rect(1734f, 0f, 1902f, 248f)),
            divisions = listOf(Rect(400f, 0f, 440f, 1000f)),
        )
        assertEquals(DisplayFold(200f, 220f, isVertical = true, isSeparating = true), displayFoldFrom(state, 2f))
    }

    @Test
    fun horizontalDivisionIsSeparating() {
        val state = HigFoldState(HigPosture.Flat, divisions = listOf(Rect(0f, 500f, 1000f, 500f)))
        assertEquals(DisplayFold(250f, 250f, isVertical = false, isSeparating = true), displayFoldFrom(state, 2f))
    }
}

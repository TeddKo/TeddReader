package com.tedd.teddreader.feature.reader.impl

import com.tedd.teddreader.core.ui.system.DisplayFold
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class ReaderTocContainerIosTest {
    /** iPhone 세로 폭은 시트, iPad 와 펼친 듀오 폭은 사이드바로 판정되는지 검증한다. */
    @Test
    fun sidebarOnlyForRegularWidth() {
        assertFalse(readerTocUsesSidebar(402f))
        assertFalse(readerTocUsesSidebar(599f))
        assertTrue(readerTocUsesSidebar(600f))
        assertTrue(readerTocUsesSidebar(820f))
    }

    /** 폴드가 없으면 HIG 사이드바 폭을 쓰고 창 폭이 더 좁으면 창 폭으로 제한되는지 검증한다. */
    @Test
    fun sidebarWidthWithoutFold() {
        assertEquals(320f, readerTocSidebarWidthDp(820f, null))
        assertEquals(300f, readerTocSidebarWidthDp(300f, null))
    }

    /** 세로 분리 폴드의 시작 가장자리를 넘지 않도록 폭이 제한되는지 검증한다. */
    @Test
    fun sidebarWidthStaysLeftOfSeparatingFold() {
        val fold = DisplayFold(startDp = 280f, endDp = 296f, isVertical = true, isSeparating = true)
        assertEquals(280f, readerTocSidebarWidthDp(820f, fold))
        val wide = DisplayFold(startDp = 410f, endDp = 426f, isVertical = true, isSeparating = true)
        assertEquals(320f, readerTocSidebarWidthDp(836f, wide))
    }

    /** 분리하지 않거나 수평인 폴드는 사이드바 폭에 영향을 주지 않는지 검증한다. */
    @Test
    fun nonSeparatingOrHorizontalFoldIgnored() {
        val flat = DisplayFold(startDp = 100f, endDp = 116f, isVertical = true, isSeparating = false)
        assertEquals(320f, readerTocSidebarWidthDp(820f, flat))
        val horizontal = DisplayFold(startDp = 100f, endDp = 116f, isVertical = false, isSeparating = true)
        assertEquals(320f, readerTocSidebarWidthDp(820f, horizontal))
    }
}

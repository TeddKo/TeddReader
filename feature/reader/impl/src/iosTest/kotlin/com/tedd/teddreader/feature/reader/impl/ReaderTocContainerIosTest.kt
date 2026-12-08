package com.tedd.teddreader.feature.reader.impl

import kotlin.test.Test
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
}

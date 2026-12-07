package com.tedd.teddreader.core.ui.component

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.runComposeUiTest
import com.tedd.teddreader.core.designsystem.TeddReaderTheme
import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * iOS 의 [TeddTextField]가 HIG 텍스트 입력의 상태 원천과 호출부의 값 사이를 양방향으로 맞추는 계약을
 * 지킨다.
 *
 * 컴파일러에게 보이지 않는 계약이다: 바인딩이 한 방향을 잃어도 화면은 그려지지만 사용자가 입력한 글자가
 * 호출부에 전달되지 않거나, 호출부가 값을 비워도 입력창에 이전 글자가 남는다.
 */
class TeddTextFieldBindingIosTest {

    /** 사용자의 입력은 호출부 콜백으로 전달되고, 호출부가 값을 바꾸면 입력창이 그 값으로 맞춰진다. */
    @OptIn(ExperimentalTestApi::class)
    @Test
    fun userEditIsReportedAndExternalValueIsReflected() = runComposeUiTest {
        var value by mutableStateOf("a")
        val reported = mutableListOf<String>()

        setContent {
            TeddReaderTheme {
                TeddTextField(
                    value = value,
                    onValueChange = {
                        reported += it
                        value = it
                    },
                    label = "Name",
                )
            }
        }

        onNodeWithContentDescription("Name").performTextInput("b")
        waitForIdle()
        assertEquals(listOf("ab"), reported)
        assertEquals("ab", value)

        value = ""
        waitForIdle()
        assertEquals(
            "",
            onNodeWithContentDescription("Name").fetchSemanticsNode().config[SemanticsProperties.EditableText].text,
        )
        assertEquals(listOf("ab"), reported)
    }

    /** 호출부가 편집을 걸러 같은 값을 돌려줘도 입력창에서 거부된 글자가 사라지고 값이 유지된다. */
    @OptIn(ExperimentalTestApi::class)
    @Test
    fun rejectedEditIsRolledBackWhenCallerReturnsSameValue() = runComposeUiTest {
        var value by mutableStateOf("12")

        setContent {
            TeddReaderTheme {
                TeddTextField(
                    value = value,
                    onValueChange = { value = it.filter(Char::isDigit).take(6) },
                    label = "Page",
                )
            }
        }

        onNodeWithContentDescription("Page").performTextInput("a")
        waitForIdle()

        assertEquals("12", value)
        assertEquals(
            "12",
            onNodeWithContentDescription("Page").fetchSemanticsNode().config[SemanticsProperties.EditableText].text,
        )
    }
}

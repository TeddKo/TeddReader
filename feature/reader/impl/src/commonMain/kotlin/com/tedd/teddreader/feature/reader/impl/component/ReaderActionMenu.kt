package com.tedd.teddreader.feature.reader.impl.component

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.tedd.teddreader.core.designsystem.TeddReaderTheme
import com.tedd.teddreader.core.ui.component.TeddBarAction
import com.tedd.teddreader.core.ui.component.TeddBarActionButton
import com.tedd.teddreader.core.ui.component.TeddDropdownMenu
import com.tedd.teddreader.core.ui.generated.resources.*
import com.tedd.teddreader.feature.reader.impl.ReaderMenuAction
import org.jetbrains.compose.resources.stringResource

/**
 * 리더 상단 바의 overflow 메뉴: 탭하면 내비게이션, 외관, 읽기 도구 섹션으로 그룹화된 드롭다운을 여는
 * "더보기" 아이콘 버튼이며, 각 섹션은 [ReaderMenuSection]이 그린다. 모든 항목은 자신이 나타내는
 * [ReaderMenuAction]을 [onActionSelected]로 전달하고 스스로 닫힌다; 이 composable은 선택지를 보여줄
 * 뿐이며 행동이 무엇을 의미하는지는 해석하지 않는다.
 *
 * @param expanded 드롭다운이 현재 열려 있는지 여부.
 * @param isCurrentPageSaved 현재 페이지에 이미 저장된 위치가 있는지 여부로, 토글 액션의 "저장"/"저장된
 *   위치 삭제" 문구를 고르는 데 쓰인다.
 * @param onExpandedChange 메뉴가 열리거나 닫혀야 할 때 호출된다.
 * @param onActionSelected 메뉴가 닫힌 뒤, 사용자가 고른 액션과 함께 호출된다.
 * @param modifier 메뉴의 앵커 [Box]에 적용된다.
 */
@Composable
fun ReaderActionMenu(
    expanded: Boolean,
    isCurrentPageSaved: Boolean,
    onExpandedChange: (Boolean) -> Unit,
    onActionSelected: (ReaderMenuAction) -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier) {
        TeddBarActionButton(
            action = TeddBarAction.More,
            onClick = { onExpandedChange(true) },
            contentDescription = stringResource(Res.string.reader_actions),
        )
        val navigation = readerMenuSection(
            stringResource(Res.string.navigation),
            listOf(
                ReaderMenuAction.TableOfContents,
                ReaderMenuAction.GoToPage,
                ReaderMenuAction.SavedPlaces,
                ReaderMenuAction.Search,
                ReaderMenuAction.DocumentInfo,
            ),
            isCurrentPageSaved,
        )
        val appearance = readerMenuSection(
            stringResource(Res.string.appearance),
            listOf(
                ReaderMenuAction.ViewOptions,
                ReaderMenuAction.FontOptions,
                ReaderMenuAction.ThemeOptions,
                ReaderMenuAction.BrightnessOptions,
                ReaderMenuAction.ControlOptions,
            ),
            isCurrentPageSaved,
        )
        val readingTools = readerMenuSection(
            stringResource(Res.string.reading_tools),
            listOf(
                ReaderMenuAction.ToggleSavedPlace,
                ReaderMenuAction.PageTurnOptions,
                ReaderMenuAction.AutoScrollOptions,
            ),
            isCurrentPageSaved,
        )
        TeddDropdownMenu(
            expanded = expanded,
            onDismissRequest = { onExpandedChange(false) },
        ) {
            listOf(navigation, appearance, readingTools).forEach { menuSection ->
                section(menuSection.title) {
                    menuSection.entries.forEach { (action, label) ->
                        item(text = label) {
                            onExpandedChange(false)
                            onActionSelected(action)
                        }
                    }
                }
            }
        }
    }
}

/**
 * [ReaderActionMenu] 메뉴의 제목이 달린 항목 그룹 하나를 위한 미리 해석된 값: 비컴포저블 메뉴 선언 안에서
 * 쓸 수 있도록 지역화된 제목과 각 액션의 라벨을 컴포지션에서 미리 풀어 둔 것.
 *
 * @property title 섹션의 헤더 텍스트.
 * @property entries 표시 순서대로 나열한 액션과 라벨 쌍.
 */
private class ReaderMenuSectionEntries(val title: String, val entries: List<Pair<ReaderMenuAction, String>>)

/**
 * [actions]의 라벨을 [label]로 풀어 [ReaderMenuSectionEntries] 로 묶는다.
 *
 * @param title 섹션의 헤더 텍스트.
 * @param actions 표시 순서대로 나열할 액션들.
 * @param isCurrentPageSaved 문구가 이 값에 좌우되는 액션을 위해 [label]로 전달된다.
 * @return 라벨이 풀린 섹션 값.
 */
@Composable
private fun readerMenuSection(
    title: String,
    actions: List<ReaderMenuAction>,
    isCurrentPageSaved: Boolean,
): ReaderMenuSectionEntries =
    ReaderMenuSectionEntries(title, actions.map { it to it.label(isCurrentPageSaved) })

/**
 * 리더 액션 메뉴에서 이 액션에 대해 표시할 라벨.
 *
 * @receiver 라벨을 붙일 액션.
 * @param isCurrentPageSaved 현재 페이지에 이미 저장된 위치가 있는지 여부; "저장" 대 "삭제" 문구를
 *   고르는 데는 [ReaderMenuAction.ToggleSavedPlace]만 이 값을 사용한다.
 * @return 이 액션에 대해 표시되는 지역화된 라벨.
 */
@Composable
private fun ReaderMenuAction.label(isCurrentPageSaved: Boolean): String = when (this) {
    ReaderMenuAction.Search -> stringResource(Res.string.search_in_document)
    ReaderMenuAction.ToggleSavedPlace -> if (isCurrentPageSaved) stringResource(Res.string.remove_saved_place) else stringResource(Res.string.save_current_page)
    ReaderMenuAction.SavedPlaces -> stringResource(Res.string.saved_places)
    ReaderMenuAction.TableOfContents -> stringResource(Res.string.table_of_contents)
    ReaderMenuAction.GoToPage -> stringResource(Res.string.jump_to_page)
    ReaderMenuAction.ViewOptions -> stringResource(Res.string.display)
    ReaderMenuAction.FontOptions -> stringResource(Res.string.typography)
    ReaderMenuAction.ThemeOptions -> stringResource(Res.string.theme)
    ReaderMenuAction.PageTurnOptions -> stringResource(Res.string.page_movement)
    ReaderMenuAction.AutoScrollOptions -> stringResource(Res.string.auto_scroll)
    ReaderMenuAction.BrightnessOptions -> stringResource(Res.string.reader_option_brightness)
    ReaderMenuAction.ControlOptions -> stringResource(Res.string.bottom_bar)
    ReaderMenuAction.DocumentInfo -> stringResource(Res.string.document_details)
}

/** IDE 미리보기 패널을 위한, 기본값인 닫힌 상태의 [ReaderActionMenu] Compose 미리보기. */
@Preview
@Composable
private fun ReaderActionMenuPreview() {
    TeddReaderTheme {
        ReaderActionMenu(
            expanded = false,
            isCurrentPageSaved = false,
            onExpandedChange = {},
            onActionSelected = {},
        )
    }
}

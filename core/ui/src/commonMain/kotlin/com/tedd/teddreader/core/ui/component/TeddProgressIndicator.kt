package com.tedd.teddreader.core.ui.component

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/**
 * 진행 정도를 가로 막대로 보여주는 결정형 진행 표시로, 리더의 진행률 바([com.tedd.teddreader.core.ui.reader.ReaderProgressBar])가
 * 사용한다.
 *
 * 그리는 방식만 플랫폼마다 달라 Android 는 Material 의 선형 진행 표시를, iOS 는 HIG 진행 막대를
 * 사용한다. 너비와 위치는 호출부의 modifier 가 정한다.
 *
 * @param progress 0에서 1 사이의 진행 정도.
 * @param modifier 진행 표시 루트에 적용되는 modifier.
 */
@Composable
internal expect fun TeddLinearProgress(progress: Float, modifier: Modifier)

/**
 * 끝나는 시점을 알 수 없는 작업을 기다리는 동안 돌아가는 미정형 로딩 표시로, [TeddLoadingIndicator]가
 * 사용한다.
 *
 * Android 는 Material 의 로딩 표시를, iOS 는 HIG 활동 표시기를 사용한다.
 */
@Composable
internal expect fun TeddActivityIndicator()

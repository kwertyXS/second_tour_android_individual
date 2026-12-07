package ru.nto.guestmanagement.mobile.task.a3
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.magnifier
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import ru.nto.guestmanagement.mobile.model.PassScreenState

/** A3. Индикатор загрузки, ошибка с кнопкой «Повторить», кнопка «Обновить», надпись «Нет связи». */
@Composable
fun PassLoadControls(
    state: PassScreenState,
    onRefresh: () -> Unit,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier) {
        if (state is PassScreenState.InitialLoading || (state is PassScreenState.Content && state.isRefreshing == true))
            Text(text = "Загрузка", modifier = Modifier.testTag("pass_loading"))
        if (state is PassScreenState.InitialError) {
            Text(text = state.message, modifier = Modifier.testTag("pass_error"))
            Button(onClick = onRetry, modifier = Modifier.testTag("pass_retry")) { Text("Повторить") }
        }
        if (state is PassScreenState.Content){
            Button(onClick = onRefresh, enabled = !state.isRefreshing, modifier = Modifier.testTag("pass_refresh")) { Text("Обновить") }
            if (state.isOffline and !state.isRefreshing)
                Text(text = "Нет связи", modifier = Modifier.testTag("pass_offline"))
        }

    }
}

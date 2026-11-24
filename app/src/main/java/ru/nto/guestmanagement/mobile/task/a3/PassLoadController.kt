package ru.nto.guestmanagement.mobile.task.a3
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import ru.nto.guestmanagement.mobile.data.PassRepository
import ru.nto.guestmanagement.mobile.model.PassScreenState

/** A3. Логика загрузки и обновления данных пропуска. */
class PassLoadController(
    private val repository: PassRepository,
    private val scope: CoroutineScope,
) {
    val state: StateFlow<PassScreenState> = MutableStateFlow(PassScreenState.InitialLoading)

    fun start() {
        // TODO A3
    }

    fun refresh() {
        // TODO A3
    }

    fun retry() {
        // TODO A3
    }
}

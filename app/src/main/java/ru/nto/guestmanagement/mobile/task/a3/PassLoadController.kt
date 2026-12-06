package ru.nto.guestmanagement.mobile.task.a3
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import ru.nto.guestmanagement.mobile.data.PassRepository
import ru.nto.guestmanagement.mobile.model.PassData
import ru.nto.guestmanagement.mobile.model.PassDetails
import ru.nto.guestmanagement.mobile.model.PassScreenState

/** A3. Логика загрузки и обновления данных пропуска. */
class PassLoadController(
    private val repository: PassRepository,
    private val scope: CoroutineScope,
) {
    val _state = MutableStateFlow<PassScreenState>(PassScreenState.InitialLoading)
    val state: StateFlow<PassScreenState> = _state.asStateFlow()
    var startEnable = true;
    fun start() {
        if (!startEnable)
            return
        startEnable = false
        initialLoad()
    }

    fun refresh() {
        if (_state.value !is PassScreenState.Content)
            return
        val current = _state.value as? PassScreenState.Content ?: return
        if (current.isRefreshing)
            return
        _state.value = current.copy(isRefreshing = true)
        scope.launch {

            repository.load().onFailure {
                _state.value = current.copy(isRefreshing = false, isOffline = true)
            }.onSuccess {
                _state.value = PassScreenState.Content(data = it.copy(), isRefreshing = false, isOffline = false)
            }
        }

    }

    fun retry() {
        if (_state.value !is PassScreenState.InitialError)
            return
        _state.value = PassScreenState.InitialLoading
        initialLoad()
    }

    private fun initialLoad(){
        val launch = scope.launch {
            repository.load().onFailure {
                _state.value = PassScreenState.InitialError(if (it.message.isNullOrBlank()) "Не удалось загрузить пропуск" else it.message!! )
            }.onSuccess {
                _state.value = PassScreenState.Content(data = it.copy(), isRefreshing = false, isOffline = false)
            }
        }
    }
}

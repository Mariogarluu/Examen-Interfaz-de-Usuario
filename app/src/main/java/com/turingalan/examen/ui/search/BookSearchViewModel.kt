package com.turingalan.examen.ui.search

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.turingalan.examen.data.model.Book
import com.turingalan.examen.data.repository.BookRepository
import com.turingalan.examen.ui.results.ListItemUiState
import com.turingalan.examen.ui.results.asListItemUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class BookSearchViewModel @Inject constructor (
    private val savedStateHandle: SavedStateHandle,
    private val repository: BookRepository
): ViewModel() {
    private val _uiState: MutableStateFlow<ListUiState> = MutableStateFlow(ListUiState.Initial)
    val uiState: StateFlow<ListUiState>
        get() = _uiState.asStateFlow()


    private val _navigationEvent = Channel<NavigationEvent>()
    val navigationEvent = _navigationEvent.receiveAsFlow()

    init {

    }

    fun onSearchClicked() {
        viewModelScope.launch {
            _navigationEvent.send(NavigationEvent.NavigateToResults)
        }
    }
}

sealed class NavigationEvent {
    object NavigateToResults : NavigationEvent()
}



sealed class ListUiState {
    object Initial: ListUiState()
    object Loading: ListUiState()
    data class Success(val Book: List<ListItemUiState>): ListUiState()
}

fun List<Book>.asListUiState():List<ListItemUiState> = this.map(Book::asListItemUiState)

package com.turingalan.examen.ui.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.turingalan.examen.data.model.Book
import com.turingalan.examen.data.repository.BookRepository
import com.turingalan.examen.ui.navigation.Destinations
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ViewModelDetail @Inject constructor(
    private val savedStateHandle: SavedStateHandle,
    private val repository: BookRepository
) : ViewModel() {

    private val _uiState: MutableStateFlow<DetailUiState> = MutableStateFlow(DetailUiState())
    val uiState: StateFlow<DetailUiState>
        get() = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val route = savedStateHandle.toRoute<Destinations.Details>()
            /*repository.readOne(route.bookId.toLong()).collect
            { book ->
                if (book != null) {
                    _uiState.value = book.toDetailUiState()
                }
            }*/
        }
    }
}

fun Book.toDetailUiState(): DetailUiState {
    return DetailUiState(
        this.title,
        this.author,
        this.editorial,
        this.isbn,
        this.editionYear,
        this.publicationYear
    )
}

data class DetailUiState(
    val title: String = "",
    val author: String = "",
    val editorial: String = "",
    val isbn: String = "",
    val editionYear: Int = 0,
    val publicationYear: Int = 0,
)

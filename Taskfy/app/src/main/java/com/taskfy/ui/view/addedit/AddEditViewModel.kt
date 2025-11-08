package com.taskfy.ui.view.addedit;

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.taskfy.data.TaskRepository
import com.taskfy.ui.UiEvent
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import kotlin.text.insert

class AddEditViewModel(
        private val id: Long? = null,
        private val repository: TaskRepository,
) : ViewModel() {
        var title by mutableStateOf("")
                private set

        var description by mutableStateOf<String?>(null)
                private set



        private val _uiEvent = Channel<UiEvent>()
        val uiEvent = _uiEvent.receiveAsFlow()

        init {
                id?.let {
                        viewModelScope.launch {
                                val todo = repository.getBy(it)
                                title = todo?.title ?: ""
                                description = todo?.description
                        }
                }
        }


        fun onEvent(event: AddEditEvent) {
                when (event) {
                        is AddEditEvent.TitleChange -> {
                                title = event.title
                        }
                        is AddEditEvent.DescriptionChange -> {
                                description = event.description
                        }
                        AddEditEvent.Save -> {
                                save()
                        }
                }
        }

        private fun save(){
                viewModelScope.launch {
                        if (title.isBlank()) {
                                _uiEvent.send(UiEvent.ShowSnackbar("Title cannot be empty"))
                                return@launch
                        }

                        repository.insert(title, description,id)
                        _uiEvent.send(UiEvent.NavigateBack)
                }
        }
}

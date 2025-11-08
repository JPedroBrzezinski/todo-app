package com.taskfy.ui.view.addedit

interface AddEditEvent {
    data class TitleChange(val title: String) : AddEditEvent
    data class DescriptionChange(val description: String) : AddEditEvent
    data object Save : AddEditEvent
}
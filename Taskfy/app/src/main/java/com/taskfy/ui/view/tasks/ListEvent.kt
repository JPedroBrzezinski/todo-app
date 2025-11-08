package com.taskfy.ui.view.tasks

interface ListEvent {

    data class Delete(val id: Long) : ListEvent

    data class CompleteChanged(val id: Long, val isComplete: Boolean) : ListEvent

    data class AddEdit(val id: Long?) : ListEvent

}
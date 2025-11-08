package com.taskfy.ui.view.tasks

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.taskfy.data.AppDatabaseProvider
import com.taskfy.data.Task
import com.taskfy.data.TaskRepository
import com.taskfy.data.task1
import com.taskfy.data.task2
import com.taskfy.data.task3

import com.taskfy.ui.UiEvent
import com.taskfy.ui.view.projects.TaskItem
import javax.annotation.meta.When



@Composable
fun ListTaskScreen(navController: NavController){

    val context = LocalContext.current.applicationContext
    val database = AppDatabaseProvider.provide(context)
    val repository = TaskRepository(taskDao = database.taskDao())
    val viewModel = viewModel<ListTaskViewModel>{
        ListTaskViewModel(repository)
    }
    val tasks by viewModel.tasks.collectAsState()

    LaunchedEffect(Unit){
        viewModel.uiEvent.collect { uiEvent ->
            when (uiEvent) {
                is UiEvent.Navigate<*> -> {
                    when (uiEvent.route) {
                         "AddEdit" -> {
                            navController.navigate("AddEdit/"+uiEvent.route.toString())
                        }
                    }

                }

                UiEvent.NavigateBack -> {}

                is UiEvent.ShowSnackbar -> {}
            }
        }
    }
    ListTaskContent(
        tasks = tasks,
        onEvent = viewModel::onEvent

    )

}

@Composable
fun ListTaskContent(
    tasks: List<Task>,
    onEvent: (ListEvent) -> Unit,
){
    Surface (modifier = Modifier.padding(top = 8.dp, bottom = 0.dp, start = 4.dp, end = 4.dp)){
        LazyColumn {
            itemsIndexed(items = tasks){index, task ->
                TaskItem(
                    task = task,
                    onCompleteChange = {
                        onEvent(ListEvent.CompleteChanged(task.id, it))
                    },
                    onItemClick = {
                        onEvent(ListEvent.AddEdit(task.id))
                    },
                    onLongItemClick = {
                        UiEvent.ShowSnackbar("Long click")
                    },
                    onDeleteClick = {
                        onEvent(ListEvent.Delete(task.id))
                    },
                    paddingValues = PaddingValues(0.dp)
                )
                if (index < tasks.lastIndex) {
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
    }
}

@Preview
@Composable
fun ListTaskScreenPreview(){
    ListTaskContent(
        tasks =listOf(task1, task2, task3),
        onEvent = {},
    )
}
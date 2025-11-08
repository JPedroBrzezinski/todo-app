package com.taskfy.ui.view.addedit

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun AddEditScreen( id: String?){

        AddEditContent(
            title = "title",
            description = "description",
//            snackbarHostState = snackbarHostState,
//            onEvent = viewModel::onEvent,
        )
}

@Composable
fun AddEditContent(
    title: String,
    description: String,
//    snackbarHostState: SnackbarHostState,
//    onEvent: (AddEditEvent) -> Unit
){
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
//                    onEvent(AddEditEvent.Save)
                }
            ) {
                Icon(imageVector = Icons.Default.Check, contentDescription = "Save")
            }
        },
        snackbarHost = {
//            SnackbarHost(hostState = snackbarHostState)
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .consumeWindowInsets(paddingValues = paddingValues)
                .padding(16.dp)
        ) {
            OutlinedTextField(
                modifier = Modifier
                    .fillMaxWidth(),
                value = title,
                onValueChange = {
//                    onEvent(AddEditEvent.TitleChange(it))
                },
                placeholder = {
                    Text(text = "Title")
                }
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                modifier = Modifier
                    .fillMaxWidth(),
                value = description ,
                onValueChange = {
//                    onEvent(AddEditEvent.DescriptionChange(it))
                },
                placeholder = {
                    Text(text = "Description (optional)")
                }
            )
        }
    }
}

@Preview
@Composable
fun AddEditScreenPreview(){
    AddEditContent(
        title = "Title",
        description = "Description",
    )
}
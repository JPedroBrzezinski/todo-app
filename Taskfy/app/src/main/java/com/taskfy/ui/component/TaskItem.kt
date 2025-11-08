package com.taskfy.ui.view.projects

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.taskfy.data.Task
import com.taskfy.data.task1
import com.taskfy.ui.theme.Yellow


@Composable
fun TaskItem(
    task: Task,
    onCompleteChange: (Boolean) -> Unit,
    onItemClick: () -> Unit,
    onDeleteClick: () -> Unit,
    onLongItemClick: () -> Unit,
    paddingValues: PaddingValues
){

    Row(
        modifier = Modifier
            .consumeWindowInsets(paddingValues = paddingValues)
            .fillMaxWidth()
            .height(60.dp)
            .background(
                color = Yellow,
                shape = RoundedCornerShape(10.dp)
            )
            .padding(7.dp)
            .clickable(
                onClick = {
//                    navController.navigate("AddEdit/" + task.id.toString())
                }
            ),
        horizontalArrangement = Arrangement.SpaceBetween

    ){
        Row {
            Checkbox(
                checked = task.isCompleted,
                onCheckedChange = onCompleteChange
            )
            Column {
                Text(
                    text = task.title,
                    fontWeight = FontWeight.Medium,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = task.description ?: "",
                    overflow = TextOverflow.Ellipsis,
                    fontSize = 12.sp)
            }

        }
//        Row {
//            Text(
//                text = task.date,
//                fontSize = 12.sp,
//                modifier = Modifier
//                    .padding(top = 2.dp)
//
//                )
            IconButton(
                onClick = {

                }
            ) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Deletar"
                )
            }
//        }
    }
}




@Preview
@Composable
fun TaskPreview(){
    TaskItem(
        task = task1,
        onCompleteChange = {},
        onItemClick = {},
        onLongItemClick = {},
        onDeleteClick = {},
        paddingValues = PaddingValues(0.dp)

    )
}
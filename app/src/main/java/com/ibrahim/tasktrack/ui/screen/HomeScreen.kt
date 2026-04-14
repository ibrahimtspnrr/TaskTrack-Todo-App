package com.ibrahim.tasktrack.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ibrahim.tasktrack.viewmodel.TaskViewModel
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.FilterChip
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import com.ibrahim.tasktrack.ui.components.TaskItem
import androidx.compose.material3.Switch
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.material3.Card
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HomeScreen(
    viewModel: TaskViewModel,
    modifier: Modifier = Modifier,
    isDarkMode:Boolean,
    onThemeToggle : (Boolean)-> Unit,  //Kullanıcı switch’i değiştirince dışarı haber vermek için.

) {
    val tasks by viewModel.tasks.collectAsStateWithLifecycle()
    val selectedFilter by viewModel.selectedFilter.collectAsStateWithLifecycle()
    var taskTitle by remember { mutableStateOf("") } //kullanıcı "Ders çalış" yazıyor bu değer anlık olarak ekranda tutulmalı

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)

    )
    {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "TaskTrack",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Günlük görevlerini düzenli takip et",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (isDarkMode) "Koyu tema aktif" else "Açık tema aktif",
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Switch(
                        checked = isDarkMode,
                        onCheckedChange = { newValue ->
                            onThemeToggle(newValue)
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))


        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ){
            OutlinedTextField(
                value = taskTitle,
                onValueChange = { taskTitle = it },
                modifier = Modifier.weight(1f).height(56.dp),
                placeholder = { Text("Görev ekle") },
                singleLine = true,
                shape = RoundedCornerShape(18.dp)
            )

            Button(
                onClick = {
                    viewModel.addTask(taskTitle)
                    taskTitle = ""
                },
                modifier = Modifier.height(56.dp),
                shape = RoundedCornerShape(18.dp)
            ) {
                Text("Ekle")
            }

        }
        Spacer(modifier = Modifier.height(16.dp))

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        )
        {

            FilterChip(
                selected = selectedFilter == TaskFilter.ALL,   //o filtrenin şu anda seçili olup olmadığını belirliyor.
                onClick = {viewModel.setFilter(TaskFilter.ALL)},
                label = {Text("Tümü")}

            )

            FilterChip(
                selected = selectedFilter == TaskFilter.COMPLETED, //o filtrenin şu anda seçili olup olmadığını belirliyor.
                onClick = {viewModel.setFilter(TaskFilter.COMPLETED)},
                label = {Text("Tamamlananlar")}
            )

            FilterChip(
                selected = selectedFilter == TaskFilter.PENDING,  //o filtrenin şu anda seçili olup olmadığını belirliyor.
                onClick = {viewModel.setFilter(TaskFilter.PENDING)},
                label = {Text("Bekleyenler")}
            )

        }

        Spacer(modifier = Modifier.height(16.dp))

        if(tasks.isEmpty()){

            Column (
                modifier= Modifier.fillMaxWidth().padding(top=48.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)

            ){
                Text(
                    "Henüz görev yok",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text("Yukarıdan yeni görev ekleyebilirsiniz",
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center
                )
            }

        }

        else {
            LazyColumn (
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            )
            {
                items(tasks){ task->
                    TaskItem(
                        task=task,
                        onToggleCompletion = {
                            viewModel.toggleTaskCompletion(task)},
                        onDeleteClick = {
                            viewModel.deleteTask(task)
                        }
                    )

                }
            }
        }



    }

}
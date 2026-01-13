package com.example.viikkotehtava

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.viikkotehtava.domain.Task
import com.example.viikkotehtava.domain.mockTasks
import com.example.viikkotehtava.domain.addTask
import com.example.viikkotehtava.domain.filterByDone
import com.example.viikkotehtava.domain.toggleDone
import com.example.viikkotehtava.domain.sortByDueDate


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HomeScreen()
        }
    }
}

@Composable
fun HomeScreen() {
    val taskList = remember { 
        mutableStateListOf<Task>().apply { addAll(mockTasks) } 
    }

    // Inputti statet
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var priority by remember { mutableStateOf("") }
    var dueDate by remember { mutableStateOf("") }


    //lisätään huvin vuoksi yksi taski listaan aluksi
    LaunchedEffect(Unit) {
        taskList.addTask(Task(6, "Task 6", "Description 6", 6, "2025-10-31", false))
    }

    Column(
        modifier = Modifier
            .padding(16.dp)
            .padding(top = 32.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "Tehtävälista", fontSize = 20.sp)
            
            // nappi sorttaukselle
            OutlinedButton(
                onClick = {
                    val sorted = sortByDueDate(taskList)
                    taskList.clear()
                    taskList.addAll(sorted)
                },
                shape = RectangleShape
            ) {
                Text("Järjestä päivämäärän mukaan", fontSize = 12.sp)
            }
        }


        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            //nappi filterausta varten
            OutlinedButton(
                onClick = {
                    val filtered = filterByDone(taskList)
                    taskList.clear()
                    taskList.addAll(filtered)
                },
                shape = RectangleShape
            ) {
                Text(
                    "Näytä vain tehdyt tehtävät", fontSize = 12.sp
                )
            }

        }
        
        Spacer(modifier = Modifier.height(8.dp))
        
        //taski lista
        taskList.forEach { task ->
            Text(
                fontSize = 12.sp,
                text = "${task.id} - Title: ${task.title} - Description: ${task.description} - Priority: ${task.priority} - Due Date: ${task.dueDate} - Done: ${task.done}",
                modifier = Modifier.padding(4.dp)
            )
            
            //toggle done buttoni
            Button(
                modifier = Modifier.padding(4.dp),
                onClick = {
                    taskList.toggleDone(task.id)
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Gray),
                shape = RectangleShape
            ) {
                Text(
                    fontSize = 12.sp,
                    text = if (task.done) "Mark as undone" else "Mark as done"
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Lisää uusi tehtävä", fontSize = 18.sp)

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Otsikko") },
            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
        )
        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Kuvaus") },
            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
        )
        OutlinedTextField(
            value = priority,
            onValueChange = { priority = it },
            label = { Text("Prioriteetti (numero)") },
            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
        )
        OutlinedTextField(
            value = dueDate,
            onValueChange = { dueDate = it },
            label = { Text("Eräpäivä (YYYY-MM-DD)") },
            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
        )

        Button(
            onClick = {
                if (title.isNotBlank()) {
                    val nextId = (taskList.maxOfOrNull { it.id } ?: 0) + 1
                    val newTask = Task(
                        id = nextId,
                        title = title,
                        description = description,
                        priority = priority.toIntOrNull() ?: 0,
                        dueDate = dueDate,
                        done = false
                    )
                    taskList.addTask(newTask)
                    
                    // Tyhjennetään kentät
                    title = ""
                    description = ""
                    priority = ""
                    dueDate = ""
                }
            },
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
            shape = RectangleShape
        ) {
            Text(text = "Lisää uusi task")
        }
    }
}

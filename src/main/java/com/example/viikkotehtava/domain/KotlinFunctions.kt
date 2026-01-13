package com.example.viikkotehtava.domain

fun MutableList<Task>.addTask(task: Task) {
    this.add(task)
}

fun MutableList<Task>.toggleDone(taskId: Int) {
    val index = this.indexOfFirst { it.id == taskId }
    if (index != -1) {
        // Create a copy of the task with the new 'done' value
        // and replace it in the list to trigger a UI update
        val task = this[index]
        this[index] = task.copy(done = !task.done)
    }
}

fun sortByDueDate(tasks: List<Task>): List<Task> {
    //jos taskit on sortattu, näytä päinvastoin sorttaus
    if (tasks.sortedBy { it.dueDate } == tasks) {
        return tasks.sortedByDescending { it.dueDate }
    }
    return tasks.sortedBy { it.dueDate }
}

fun filterByDone(tasks: List<Task>): List<Task> {
    return tasks.filter { it.done }
}
package model.entities;

import java.util.Arrays;

import model.utils.LinkedList;

public class TaskList {
    private LinkedList<Task> tasks;

    public TaskList() {
        this.tasks = new LinkedList<Task>();
    }

    public Task[] getTasks() {
        return Arrays.stream(tasks.toArray()).map(x -> (Task) x).toArray(Task[]::new);
    }

    public void addTask(Task task, Integer index) {
        if (index == null) {
            this.tasks.addAtEnd(task);
            return;
        }
        if (this.tasks.get(index) == null) {
            return;
        }
        this.tasks.addAtPosition(index, task);
    }

    @Override
    public String toString() {
        return "TaskList [tasks=" + tasks + ", toString()=" + super.toString() + "]";
    }

    
}

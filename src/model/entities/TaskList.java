package model.entities;

import java.util.Arrays;
import java.util.Iterator;

import model.utils.LinkedList;

public class TaskList implements Iterable<Task>{
    private LinkedList<Task> tasks;

    public TaskList() {
        this.tasks = new LinkedList<Task>();
    }

    public Task[] getTasks() {
        return Arrays.stream(tasks.toArray()).map(x -> (Task) x).toArray(Task[]::new);
    }

    public Task getFirst(){
        return tasks.get(0);
    }

    public Task getLast(){
        return tasks.get(tasks.size() - 1);
    }

    public void addTask(Task task, Integer index) {
        if (index == null) {
            this.tasks.addAtEnd(task);
            return;
        }
        if (index < 0 || index > tasks.size()) {
            return;
        }
        this.tasks.addAtPosition(index, task);
    }

    @Override
    public String toString() {
        return "TaskList [tasks=" + tasks + ", toString()=" + super.toString() + "]";
    }

    @Override
    public Iterator<Task> iterator() {
        return tasks.iterator();
    }
}

package model.entities;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

import model.utils.LinkedList;

public class TaskList implements Iterable<Task>{
    private LinkedList<Task> tasks;

    public TaskList() {
        this.tasks = new LinkedList<Task>();
    }

    public Task getTaskById(int id){
        Task current = this.tasks.get(0);
        int i = 1;
        while(current != null){
            if(current.getId() == id){
                return current;
            }
            current = this.tasks.get(i);
            i++;
        }
        return null;
    }

    public Task[] getTasks() {
        return Arrays.stream(tasks.toArray()).map(x -> (Task) x).toArray(Task[]::new);
    }

    public Task[] getTasksByTag(String tag){
        Task current = this.tasks.get(0);
        int i = 0;
        ArrayList<Task> tasksByTag = new ArrayList<>();
        while(current != null){
            if(current.getTag().toLowerCase().equals(tag.toLowerCase())){
                tasksByTag.add(current);
                i++;
            }
            current = this.tasks.get(i);
            i++;
        }
        return Arrays.stream(tasksByTag.toArray()).map(x -> (Task) x).toArray(Task[]::new);
    }

    public Task getFirst(){
        return tasks.get(0);
    }

    public Task getLast(){
        return tasks.get(tasks.size() - 1);
    }

    public void addTask(Task task) {
        this.tasks.addAtEnd(task);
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

    public Boolean removeTaskById(int id){
        Task taskItem = this.getTaskById(id);
        if(taskItem != null){
            return this.tasks.remove(taskItem);
        }
        return null;
    }

    @Override
    public String toString() {
        return "TaskList [tasks=" + tasks + "]";
    }

    @Override
    public Iterator<Task> iterator() {
        return tasks.iterator();
    }
}

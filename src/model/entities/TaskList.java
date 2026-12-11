package model.entities;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

import model.enums.TaskStatus;
import model.utils.LinkedList;

public class TaskList implements Iterable<Task>{
    private LinkedList<Task> tasks;

    public TaskList() {
        this.tasks = new LinkedList<Task>();
    }
    /**
     * Get the Task by Id. If Id is invalid will return null.
     * @param id
     * @return Task
     */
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
    /**
     * Get the Tasks in an Array
     * @return Task[]
     */
    public Task[] getTasks() {
        return Arrays.stream(tasks.toArray()).map(x -> (Task) x).toArray(Task[]::new);
    }
    /**
     * Returns an Array of Taks by Tag. If Tag is invalid the array will be empty.
     * @param tag
     * @return Task[]
     */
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
    /**
     * Returns the first Task on the list.
     * @return Task
     */
    public Task getFirst(){
        return tasks.get(0);
    }
    /**
     * Returns the last Task on the list.
     * @return Task
     */
    public Task getLast(){
        return tasks.get(tasks.size() - 1);
    }

    /**
     * Add a Task at the end of this.
     * @param task
     */
    public void addTask(Task task) {
        this.tasks.addAtEnd(task);
    }

    /**
     * Add a Task at the position, if the position is null will add at end of the list, else if will add on the right position, else return nothing.
     * @param task
     * @param index
     */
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
    /**
     * Moves the Task by id to another position. If the operation was sucessed will return true, else if the task position is equal to the target position will return false. If target index is less than zero or higher the list size will throw IndexOutOfBoundsException. 
     * @param id
     * @param targetIndex
     * @return boolean
     * @throws IndexOutOfBoundsException
     */
    public boolean move(int id, int targetIndex){
        if(targetIndex < 0 || targetIndex > this.tasks.size()){
            throw new IndexOutOfBoundsException(String.format("targetIndex %d is out of bounds of lenght %d", targetIndex, this.tasks.size()));
        }
        Task taskItem = this.getTaskById(id);
        Integer sourceIndex = this.tasks.indexOf(taskItem);
        if(sourceIndex != null && sourceIndex != targetIndex){
            this.tasks.removeAtPosition(sourceIndex);
            this.tasks.addAtPosition(targetIndex, taskItem);
            return true;
        }
        return false;
    }

    /**
     * Set a Task status to complete by id. If id is invalid, return null. Else return Task object. 
     * @param id
     * @return Task
     */
    public Task setTaskToComplete(int id){
        Task taskItem = this.getTaskById(id);
        if(taskItem == null){
            return null;
        }
        taskItem.setStatus(TaskStatus.COMPLETED);
        return taskItem;
    }
    /**
     * Set the data in Task fields Description, Tag and Status by id. If id is invalid will return Task object without modifications, else will set the data by the item param and return a Task object with the new data.
     * @param id
     * @param item
     * @return Task
     */
    public Task setTaskDataById(int id, Task item){
        Task taskItem = this.getTaskById(id);
        if(taskItem == null){
            return taskItem;
        }
        taskItem.setDescription(item.getDescription());
        taskItem.setTag(item.getTag());
        taskItem.setStatus(item.getStatus());
        return taskItem;
    }
    /**
     * Removes a Task by id
     * @param id
     * @return true if id is valid, else false
     */
    public boolean removeTaskById(int id){
        Task taskItem = this.getTaskById(id);
        if(taskItem != null){
            return this.tasks.remove(taskItem);
        }
        return false;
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

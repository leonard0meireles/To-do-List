package model.entities;

import model.enums.TaskStatus;

public class Task {
    private Integer id;
    private String description;
    private String tag;
    private TaskStatus status;

    public Task(Integer id, String description, String tag){
        this.id = id;
        this.description = description;
        this.tag = tag;
        this.status = TaskStatus.PENDING;
    }

    public Task(Integer id, String description, String tag, TaskStatus status){
        this.id = id;
        this.description = description;
        this.tag = tag;
        this.status = status;
    }

    public Integer getId(){
        return this.id;
    }

    public String getDescription(){
        return this.description;
    }

    public void setDescription(String desc){
        this.description = desc;
    }

    public String getTag(){
        return this.tag;
    }

    public void setTag(String tag){
        this.tag = tag;
    }

    public TaskStatus getStatus(){
        return this.status;
    }

    public void setStatus(TaskStatus status){
        this.status = status;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder("Task ");
        builder.append(String.format("%d: %s | Tag: %s | Status: %s", this.id, this.description, this.tag, this.status.getValue()));
        return builder.toString();
    }

}

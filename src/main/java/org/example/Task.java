package org.example;

public class Task {
    static int idCount=0;
    private int taskId;
    private String title,description,status;

    public Task(){
        idCount++;
        taskId=idCount;
    }
    public Task(String title,String description,String status){
        idCount++;
        taskId=idCount;
        this.title = title;
        this.description = description;
        this.status = status;
    }
    public int getTaskId() {
        return taskId;
    }
    public String getTitle(){
        return title;
    }
    public String getDescription() {
        return description;
    }
    public String getStatus() {
        return status;
    }

    public void setTaskId(int id){
        this.taskId = id;
    }
    public void setTitle(String title){
        this.title = title;
    }
    public void setDescription(String description){
        this.description = description;
    }
    public void setStatus(String status){
        this.status = status;
    }
}

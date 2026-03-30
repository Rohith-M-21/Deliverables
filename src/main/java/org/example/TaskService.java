package org.example;

import java.util.ArrayList;

public class TaskService {
    public static void addTask(Task t, ArrayList<Task> tasks){
        tasks.add(t);
//        return tasks;
    }

    public static void viewTasks(ArrayList<Task> tasks) {
        for(Task t:tasks){
            System.out.println("Task ID: "+t.getTaskId());
            System.out.println("Task Title: "+t.getTitle());
            System.out.println("Task Description: "+t.getDescription());
            System.out.println("Task Status: "+t.getStatus());
        }
    }

    public static String markCompleted(int id,ArrayList<Task> tasks) {
        for(Task t:tasks){
            if(t.getTaskId()==id){
                t.setStatus("COMPLETED");
                return "Task marked as completed!";
            }
        }
        return "Task not found!!";
    }

    public static String deleteTask(ArrayList<Task> tasks, int id) {
        ArrayList<Task> res = tasks;
        boolean deleted = false;
        for(int i=0;i<tasks.size();i++){
            if(tasks.get(i).getTaskId()==id){
                res.remove(i);
                deleted = true;
            }
        }
        tasks = res;
        return deleted ? "Task deleted successfully!" : "Task not found!!";
    }
}

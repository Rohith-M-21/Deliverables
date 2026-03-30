package org.example;

import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Task> tasks = new ArrayList<>();
        boolean running = true;
        while(running){
            System.out.println("1 -> Add a task");
            System.out.println("2 -> View all tasks");
            System.out.println("3 -> Mark a task as completed");
            System.out.println("4 -> Delete a task");
            System.out.println("5 -> Exit");

            System.out.print("Enter a choice: ");
            int choice = sc.nextInt();
            switch (choice){
                case 1:
                    System.out.print("title: ");
                    sc.nextLine();
                    String title= sc.nextLine();
                    System.out.print("description: ");
                    String description = sc.nextLine();
                    System.out.print("status: ");
                    String status = sc.nextLine();
                    Task t = new Task(title,description,status);
//                    tasks = TaskService.addTask(t,tasks);
                    TaskService.addTask(t,tasks);
                    System.out.println("Task added successfully!");
                    break;

                case 2:
                    TaskService.viewTasks(tasks);
                    break;

                case 3:
                    System.out.print("ID to mark as completed: ");
                    int id = sc.nextInt();
                    String dis1 = TaskService.markCompleted(id,tasks);
                    System.out.println(dis1);
                    break;

                case 4:
                    System.out.print("ID to delete the task: ");
                    id = sc.nextInt();
                    String dis2 = TaskService.deleteTask(tasks,id);
                    System.out.println(dis2);
                    break;

                case 5:
                    running=false;
                    System.out.println("Application Closed.");
                    break;

                default:
                    System.out.println("Enter a valid choice!!");
            }
            System.out.println("=".repeat(15));
        }
    }
}
package com.taskManager;
import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        TaskDAO d= new TaskDAO();
        d.read(0);
        Scanner sc= new Scanner(System.in);
        int choice, SortChoice=0;//sorting by id
        Boolean Exit=true;
        while(Exit){
            System.out.println("--------------------------------------------------------------");
            System.out.println("Enter your choice from the below");
            System.out.println("1. Add Task");
            System.out.println("2. Mark as done");
            System.out.println("3. Sort by Creation date: ");
            System.out.println("4. Sort by Due date");
            System.out.println("5. add priority to a task");
            System.out.println("6. Sort by priority");
            System.out.println("7. delete a task");
            System.out.println("8. End Your List or Mark all done");
            System.out.println("choice= ");
            choice= sc.nextInt();
            sc.nextLine();
            switch( choice){
                case 1:
                    System.out.println("Enter title");
                    String Title = sc.nextLine();
                    System.out.println("Enter description");
                    String description= sc.nextLine();
                    System.out.println("Enter due Date(YYYY-MM-DD)");
                    String input= sc.nextLine();
                    java.sql.Date date= java.sql.Date.valueOf(input);
                    task t= new task(Title,description,date);
                    d.addTask(t);
                    System.out.println("--------------------------------------------------------------");
                    d.read(SortChoice);
                    break;
                case 2:
                    System.out.println("ID of task: ");
                    int id= sc.nextInt();
                    d.completed(id);
                    System.out.println("--------------------------------------------------------------");
                    d.read(SortChoice);
                    break;
                case 3:
                    SortChoice=3;
                    System.out.println("--------------------------------------------------------------");
                    d.read(SortChoice);break;
                case 4:
                    SortChoice=4;
                    System.out.println("--------------------------------------------------------------");
                    d.read(SortChoice);break;
                case 6:
                    SortChoice=6;
                    System.out.println("--------------------------------------------------------------");
                    d.read(SortChoice);break;
                case 5:
                    System.out.println("Enter the ID of the task");
                    int ID= sc.nextInt();
                    System.out.println("Enter the priority you want to set:");
                    int pos= sc.nextInt();
                    d.addPriority(pos,ID);
                    System.out.println("--------------------------------------------------------------");
                    SortChoice=6;
                    d.read(6);break;
                case 7:
                    System.out.println("Enter the task ID that should be deleted");
                    ID=sc.nextInt();
                    d.delete(ID);
                    System.out.println("--------------------------------------------------------------");
                    d.read(SortChoice);break;
                case 8:  Exit=false;
                    System.out.println("--------------------------------------------------------------");
                d.exit(); break;
                default:
                    System.out.println("Wrong choice");
            }
        }
    }
}

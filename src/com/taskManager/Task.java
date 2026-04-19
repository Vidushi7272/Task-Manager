package com.taskManager;
import java.sql.*;
public class Task {
    int id, pos;
    String title, description;
    Boolean status;
    Date due_date;
    Timestamp Creation_date;
    Task(String title,String description,Date due_date){
        pos=id;
    this.title=title;
    this.description=description;
    this.due_date=due_date;
    }
}

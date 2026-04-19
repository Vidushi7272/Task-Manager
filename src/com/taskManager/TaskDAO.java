package com.taskManager;
import java.sql.*;

public class TaskDAO {

    public void addTask(task t){
        try{
            Connection con= DBconnection.getConnection();

            String query= "insert into tasks(title,description,due_date) values (?,?,?)";
            PreparedStatement ps= con.prepareStatement(query);
            ps.setString(1,t.title);
            ps.setString(2,t.description);
            ps.setDate(3,t.due_date);
            ps.executeUpdate();

            String fixQuery = "UPDATE tasks SET position = id WHERE position IS NULL";
            ps = con.prepareStatement(fixQuery);
            ps.executeUpdate();

            System.out.println("Task Added");
            con.close();
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    public void read(int s) {
        try {
            Connection con = DBconnection.getConnection();
            String query = "";

            if(s==0){
                query="select * from tasks order by id asc";
            }
            else if(s==3){
                query="select * from tasks order by created_at asc";
            }
            else if(s==4){
                query="select * from tasks order by due_date asc";
            }
            else if(s==6){
                query="select * from tasks order by position IS NULL, position asc";
            }

            PreparedStatement ps= con.prepareStatement(query);
            ResultSet rs= ps.executeQuery();

            int i=1;
            System.out.println("    Sno |  ID |  Due Date  | task");

            while(rs.next()){
                if(rs.getBoolean("status")==false){
                    System.out.println("[ ]  "+ i+ " | " +rs.getInt("id")+"   | " +
                            rs.getDate("due_date")+
                            " | "+rs.getString("title") );
                    System.out.println("     desc: "+rs.getString("description"));
                }
                else{
                    System.out.println("[✔]  "+ i+ " | " +rs.getInt("id")+"   | " +
                            rs.getDate("due_date")+
                            " | "+rs.getString("title") );
                    System.out.println("     desc: "+rs.getString("description"));
                }
                i++;
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void completed(int id){
        try{
            Connection con= DBconnection.getConnection();
            String query= "update tasks set status=true where id=?";
            PreparedStatement ps= con.prepareStatement(query);
            ps.setInt(1,id);
            ps.executeUpdate();
            con.close();
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public void addPriority(int newPos, int id) {
        try {
            Connection con = DBconnection.getConnection();

            String fixQuery = "UPDATE tasks SET position = id WHERE position IS NULL";
            PreparedStatement ps = con.prepareStatement(fixQuery);
            ps.executeUpdate();

            String getQuery = "SELECT position FROM tasks WHERE id = ?";
            ps = con.prepareStatement(getQuery);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("Task not found!");
                return;
            }

            int oldPos = rs.getInt("position");
            if (rs.wasNull()) {
                oldPos = Integer.MAX_VALUE;
            }

            if (oldPos == newPos) {
                System.out.println("Already at that position.");
                return;
            }

            if (newPos < oldPos) {
                String shiftQuery = "UPDATE tasks SET position = position + 1 WHERE position >= ? AND position < ?";
                ps = con.prepareStatement(shiftQuery);
                ps.setInt(1, newPos);
                ps.setInt(2, oldPos);
                ps.executeUpdate();
            } else {
                String shiftQuery = "UPDATE tasks SET position = position - 1 WHERE position > ? AND position <= ?";
                ps = con.prepareStatement(shiftQuery);
                ps.setInt(1, oldPos);
                ps.setInt(2, newPos);
                ps.executeUpdate();
            }

            String updateQuery = "UPDATE tasks SET position = ? WHERE id = ?";
            ps = con.prepareStatement(updateQuery);
            ps.setInt(1, newPos);
            ps.setInt(2, id);
            ps.executeUpdate();

            System.out.println("Priority updated successfully!");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(int id){
        try{
            Connection con= DBconnection.getConnection();
            String query= "delete from tasks where id =?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);
            ps.executeUpdate();
            con.close();
        }
        catch(Exception e ){
            e.printStackTrace();
        }
    }

    public void exit(){
        try{
            Connection con = DBconnection.getConnection();
            String query="truncate table tasks";
            PreparedStatement ps= con.prepareStatement(query);
            ps.executeUpdate();
            con.close();
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
}
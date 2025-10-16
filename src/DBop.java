import java.sql.*;
import java.sql.PreparedStatement;

import java.util.Scanner;

public class DBop {

    public static void insert(){
        try(Connection con = DBConnection.getConnection(); Scanner sc=new Scanner(System.in)){
            String sql = "insert into student(rollno, name, batch) values(?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            int id=sc.nextInt();
            sc.nextLine();
            ps.setInt(1, id);
            String name=sc.nextLine();
            ps.setString(2, name);
            String batch=sc.nextLine();
            ps.setString(3, batch);

            int i = ps.executeUpdate();
            if(i>0){
                System.out.println("insert successful");
            }

        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void  select(){
        try(Connection con = DBConnection.getConnection(); Scanner sc=new Scanner(System.in)){
            String sql = "select * from student";
            PreparedStatement ps = con.prepareStatement(sql);


            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                int id = rs.getInt(1);
                String name = rs.getString(2);
                String batch = rs.getString(3);
                System.out.println(id + " " + name + " " + batch);
            }

        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void select(int id){
        try(Connection con = DBConnection.getConnection(); Scanner sc=new Scanner(System.in)){
            String sql = "select * from student where rollno=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                int sid = rs.getInt(1);
                String name = rs.getString(2);
                String batch = rs.getString(3);
                System.out.println(sid + " " + name + " " + batch);
            }

        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    public static  void delete(int id){
        try(Connection con = DBConnection.getConnection(); Scanner sc=new Scanner(System.in)){
            String sql = "delete from student where rollno=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            int i = ps.executeUpdate();
            if(i>0){
                System.out.println("delete successful");
            }
        }
        catch(Exception e){}
    }

    public static void update(int id){
        try(Connection con = DBConnection.getConnection(); Scanner sc=new Scanner(System.in)){
            String sql = "update student set name=? and set batch=? where rollno=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            System.out.println("Enter the new name: ");
            ps.setString(2, sc.nextLine());
            System.out.println("Enter the new batch: ");
            ps.setString(3, sc.nextLine());

            int i = ps.executeUpdate();
            if(i>0){
                System.out.println("update successful");
            }
        }
        catch(Exception e){}
    }

}




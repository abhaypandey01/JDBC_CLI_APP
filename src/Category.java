import java.sql.*;
import java.util.*;

public class Category {
    private String name;
    private HashSet<DBop> items;

    public Category(String name) {
        this.name = name;
        items = new HashSet<>();
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public HashSet<DBop> getItems() {
        return items;
    }

    public void add(DBop p){
        try(Connection con = DBConnection.getConnection()){
            Statement stmt = con.createStatement();
            String sql = "insert into test1(name, salary, age) values ('Arav', 34000, 19)";
            int success =  stmt.executeUpdate(sql);
            if(success != 0){
                System.out.println("Error: adding product failed");
            } else {
                System.out.println("Success: adding product successful");
            }
        }catch(Exception e){
            System.out.println("Error: adding product failed");
        }

    }
}

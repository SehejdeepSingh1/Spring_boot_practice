import com.sun.security.jgss.GSSUtil;

import java.sql.*;

public class JDBCDemo {
    //details of the database connection
    private static final String URL="jdbc:mysql://localhost:3306/demo_db";
    private static final String USER="root";
    private static final String PASSWORD="MyNewPass@123";
    public static void main(String[] args) {
        Connection conn=null;
        try {
            conn= DriverManager.getConnection(URL,USER,PASSWORD);
            System.out.println("Database is connected");
        } catch (SQLException e) {
            e.printStackTrace();
        }finally{
            try {
                conn.close();
                System.out.println("Connection closed");
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }
    private static void insertStudent(Connection conn,String name,String email){
        String sql="INSERT INTO student(name,email) VALUES ('"+name+"','"+email+"')";
        try(Statement stmt=conn.createStatement()){
            int rows=stmt.executeUpdate(sql);
            System.out.println("INSERTED: "+rows);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void selectStudent(Connection conn){
        String sql="SELECT * FROM STUDENT";
        try(Statement stmt=conn.createStatement()){
            ResultSet resultSet=stmt.executeQuery(sql);
            System.out.println("Students List:");
            while(resultSet.next()){
                int id=resultSet.getInt("id");
                String name=resultSet.getString("name");
                String email=resultSet.getString("email");
                System.out.println(id+" : "+name+" : "+email);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    private static void updateStudent(Connection conn,String name,String email){
        String sql="UPDATE student SET name = '"+name+"', email = '"+email+"' WHERE id = "+id;
        try(Statement stmt=conn.createStatement()){
            int rows=stmt.executeUpdate(sql);
            System.out.println("UPDATED: "+rows);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    private static void deleteStudent(Connection conn,int id){
        String sql="DELETE FROM WHERE id="+id;
        try(Statement stmt=conn.createStatement()){
            int rows=stmt.executeUpdate(sql);
            System.out.println("DELETED: "+rows);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    private static void preparedUpdateStudent(Connection conn,String name,String email,int id){
        String sql="UPDATE student SET name = ? email = ? WHERE id =?";
        try(PreparedStatement pstmt=conn.prepareStatement(sql)){
            pstmt.setString(1,name);
            pstmt.setString(2,email);
            pstmt.setInt(3,id);
            int rows=pstmt.executeUpdate();
            System.out.println("UPDATED: "+rows);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
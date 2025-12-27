package Banking;
import java.sql.*;

public class UserDAO{
    public static Users login(String email,String pass){
        String sql="SELECT * FROM users WHERE email=? AND password=?";

        try(Connection con = DBConnection.getConnection();
        PreparedStatement ps=con.prepareStatement(sql)){
            ps.setString(1, email);
            ps.setString(2, pass);
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                int id=rs.getInt("user_id");
                String name=rs.getString("name");
                String role=rs.getString("role");
                String phone = rs.getString("phone");
                if(role.equals("MANAGER")){
                    return new Manager(id, name, email, pass, phone);
                }else{
                    return new Customer(id, name, email, pass, phone);
                }
            }
        }catch(Exception e){
             e.printStackTrace();
        }
        return null;
    }
}
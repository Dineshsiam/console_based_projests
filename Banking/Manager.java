package Banking;
import java.sql.*;
import java.util.*;
public class Manager extends Users{
    Scanner sc;
    Manager(int userId, String name, String email, String password, String phone){
        
        super(userId,name,email,password,phone);
        sc=new Scanner(System.in);
    }

    public String role(){
        return "Manager";
    }
    public void ListCustomer(){
        String sql="SELECT user_id,name,phone FROM users where role='CUSTOMER'";
        try(Connection cn=DBConnection.getConnection();
        PreparedStatement ps=cn.prepareStatement(sql)){
            System.out.println("The List of all Customers :");
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                System.out.println(rs.getInt("user_id") +" "+ rs.getString("name")
            +" "+rs.getString("phone"));
            }
        }catch(Exception e){
           e.printStackTrace();
        }
    }
    public void removeCustomer(){
        System.out.println("Enter the name of the Customer to Remove :");
        String name=sc.nextLine();
        System.out.println("Enter the Email of the Customer to Remove :");
        String email=sc.nextLine();
        String getId="SELECT user_id FROM users where name=? AND email=? AND role ='CUSTOMER'";
        String deleteTransaction="DELETE FROM transactions where account_id=?";
        String deleteAccount="DELETE from accounts where user_id=?";
        String deleteUser="DELETE from users where user_id=?";
        // try(Connection cn=DBConnection.getConnection();PreparedStatement ps=cn.prepareStatement(sql)){
        //     ps.setString(1,name);
        //     ps.setString(2, email);
        //     int row =ps.executeUpdate();
        //     if(row>0){
        //         System.out.println("Customer"+name +"Removed SuccessFully!");
        //     }else{
        //         System.out.println("No Such Customer ");
        //     }
        // }catch(Exception e){
        //     e.printStackTrace();
        // }
        Connection cn=null;
        try{
            cn=DBConnection.getConnection();
            cn.setAutoCommit(false);
            int id=-1;
            try(PreparedStatement ps=cn.prepareStatement(getId)){
                ps.setString(1, name);
                ps.setString(2,email);
                ResultSet set=ps.executeQuery();
                if(set.next()){
                    id=set.getInt("user_id");
                }
                if(id==-1){
                    System.out.println("No such Customer Found ");
                    return;
                }
            }

            try(PreparedStatement ps=cn.prepareStatement(deleteTransaction)){
                ps.setInt(1, id);
                ps.executeUpdate();
            }try(PreparedStatement ps=cn.prepareStatement(deleteAccount)){
                ps.setInt(1, id);
                ps.executeUpdate();
            }try(PreparedStatement ps=cn.prepareStatement(deleteUser)){
                 ps.setInt(1, id);
                ps.executeUpdate();
            }
            cn.commit();
            System.out.println("Customer Removed Successfully ");
        }catch(Exception e){
            try{
                if(cn!=null){
                    cn.rollback();
                }
            }catch(Exception ee){
                ee.printStackTrace();
            }
            e.printStackTrace();;
        }
    }

    public void addCustomer(){
        System.out.println("Enter the Name :");
        String name=sc.nextLine();
        System.out.println("Enter the Mail ID :");
        String email=sc.nextLine();
        String pass=name;
        System.out.println("Enter the Phone :");
        String phone=sc.nextLine();
        String addUser ="INSERT INTO users (name, email, password, phone, role) " +"VALUES (?, ?, ?, ?, 'CUSTOMER')";
        String addAccount="Insert INTO accounts (user_id,balance,status) VALUES(?,?,'ACTIVE')";

        try(Connection cn=DBConnection.getConnection()){
            cn.setAutoCommit(false);
            int user_id=-1;
        try(PreparedStatement ps=cn.prepareStatement(addUser,Statement.RETURN_GENERATED_KEYS)){
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, pass);
            ps.setString(4, phone);
            ps.executeUpdate();
            ResultSet val=ps.getGeneratedKeys();
            if(val.next()){
                user_id=val.getInt(1);
            }else{
                throw new SQLException("Fail to generate id");
            }
        }
        try(PreparedStatement ps=cn.prepareStatement(addAccount)){
            System.out.println("Enter the initial deposit ammount");
            double amount=sc.nextInt();
            sc.nextLine();
            ps.setInt(1, user_id);
            ps.setDouble(2,amount);
            ps.executeUpdate();
        }
        cn.commit();
    }catch(Exception e){
        e.printStackTrace();
    }
    }
}

package Banking;
import java.sql.*;
public class AccountDAO {
    
    public static Account getAccount(int user_id) {
        String sql="SELECT account_id,user_id,balance,status from accounts where user_id=?";
        Connection cn=null;
        try{
            cn=DBConnection.getConnection();
            PreparedStatement ps=cn.prepareStatement(sql);
            ps.setInt(1,user_id);
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                int account_id=rs.getInt("account_id");
                double amount=rs.getDouble("balance");
                String status=rs.getString("status");
                return new Account(account_id, user_id, amount, status);
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        return null;
    }

    public static boolean deposit(int id,double amount) {
        Account user=getAccount(id);
        if(user==null) return false;
        user.addBalance(amount);

        String sql="UPDATE accounts set balance=? where account_id=?";
        Connection cn=null;
        try{
            cn=DBConnection.getConnection();
            PreparedStatement ps=cn.prepareStatement(sql);
            ps.setDouble(1,user.getBalance());
            ps.setInt(2,user.getAccountId());
            int rs=ps.executeUpdate();
            if(rs>0){
                transaction(user.getAccountId(),amount,"Deposited");
                return true;
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }

    public static boolean withDrawal(int id,double amount){
        Account user=getAccount(id);
        if(user==null) return false;
        if(user.getBalance()<amount) return false;
        user.removeBalance(amount);
        String sql="UPDATE accounts set balance=? where account_id=?";
        Connection cn=null;
        try{
            cn=DBConnection.getConnection();
            PreparedStatement ps=cn.prepareStatement(sql);
            ps.setDouble(1,user.getBalance());
            ps.setInt(2,user.getAccountId());
            int rs=ps.executeUpdate();
            if(rs>0){
                transaction(user.getAccountId(),amount,"WithDraw");
                return true;
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }

    public static boolean send(int sender,int reciver,double amount){
        Account u1=getAccount(sender);
        Account u2=getAccount(reciver);
        if(u1==null || u2==null) return false;
        if(u1.getBalance()<amount){
            return false;
        }
       Connection cn=null;
       try{
        cn=DBConnection.getConnection();
        cn.setAutoCommit(false);

        String sql="UPDATE accounts set balance=? where account_id=?";
        u1.removeBalance(amount);
        try(PreparedStatement ps=cn.prepareStatement(sql)){
            ps.setDouble(1,u1.getBalance());
            ps.setInt(2,u1.getAccountId());
            ps.executeUpdate();
        }
        u2.addBalance(amount);
        try(PreparedStatement ps=cn.prepareStatement(sql)){
            ps.setDouble(1,u2.getBalance());
            ps.setInt(2,u2.getAccountId());
            ps.executeUpdate();
        }
        cn.commit();
        transaction(u1.getAccountId(),amount,"Money-out");
        transaction(u2.getAccountId(),amount,"Money-in");
        return true;
       }catch(Exception e){
            e.printStackTrace();
            try{
                if(cn!=null){
                    cn.rollback();
                }
            }catch(Exception a){
                a.printStackTrace();
            }
       }finally{
        try{
            if(cn!=null){
                cn.setAutoCommit(true);
            }
        }catch(Exception e){
            e.printStackTrace();
        }
    }
        return false;
    }
    public static void transaction(int account_id,double amount,String type ){
        String sql="INSERT INTO transactions(account_id,type,amount) Values(?,?,?)";
        try(Connection cn=DBConnection.getConnection();PreparedStatement ps=cn.prepareStatement(sql)){
            ps.setInt(1,account_id);
            ps.setString(2,type);
            ps.setDouble(3,amount);
            ps.executeUpdate();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    public static void show_transactions(int id){
        String sql="SELECT * FROM transactions where account_id=?";
        try(Connection cn=DBConnection.getConnection();PreparedStatement ps=cn.prepareStatement(sql)){
           ps.setInt(1,id);
           ResultSet result=ps.executeQuery();
           while(result.next()){
            System.out.println(result.getDouble("amount") +" | "+result.getString("type")+" | "+result.getTimestamp("txn_date"));
           }
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}

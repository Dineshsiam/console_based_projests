package Banking;
import java.util.*;

public class Customer extends Users{
    Scanner sc;
    Customer(int userId, String name, String email, String password, String phone){
        super(userId,name,email,password,phone);
        sc=new Scanner(System.in);
    }
    public String role(){
        return "Customer";
    }

    public void getBalance(){
        try{
            Account account=AccountDAO.getAccount(getUserId());
            if(account!=null){
                System.out.println("Balance ->"+" "+account.getBalance());
            }else{
                System.out.println("Account not Found");
            }
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public void depositAmount(){
        System.out.println("Enter the Ammount to deposit");
        double amount=sc.nextDouble();
        if(AccountDAO.deposit(getUserId(),amount))
            System.out.println("Deposited Successfully");
        else
            System.out.println("Failed to deposit money");
    }

    public void withDrawAmount(){
        System.out.println("Enter the Amount to WithDraw");
        double amount=sc.nextDouble();
        if(AccountDAO.withDrawal(getUserId(),amount)){
            System.out.println("Amount withdrawn successfully");
        }else{
            System.out.println("Insufficient Ballance");
        }
    }

    public void sendAmount(){
        System.out.println("Enter the ID of the Receiver :");
        int id=sc.nextInt();
        System.out.println("Enter the Amount to Transfer");
        double amount=sc.nextDouble();
        if(AccountDAO.send(getUserId(),id,amount))
        {
            System.out.println("Amount sent Successfully");
        }else{
            System.out.println("Fail to transfer Amount");
        }
    }

    public void history(){
        Account account=AccountDAO.getAccount(getUserId());
        AccountDAO.show_transactions(account.getAccountId());
    }
}
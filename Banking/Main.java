package Banking;
import java.util.*;
public class Main {
    static Scanner sc=new Scanner(System.in);
    UserDAO us=new UserDAO();
    public static void main(String[] args){
        
        System.out.println("Welcome to DD Bank");
        System.out.println("Enter your Choice");
        while(true){
            System.out.println("1.Login as Manager");
            System.out.println("2.Login as Customer");
            System.out.println("3.Bank Detail");
            System.out.println("4.Exit");
            int choice=sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    login("MANAGER");
                    break;
                case 2:
                    login("CUSTOMER");
                    break;
                case 3:
                   aboutBank();
                    break;
                case 4:
                    System.out.println("Thankyou for Banking!");
                    return;
                default:
                    System.out.println("Invalid Input");
                    break;
            }
        }
    }

     public static void aboutBank(){
            System.out.println("Our bank located in London");
            System.out.println("TO contact : 9909090");
    }

    public static void login(String role){
        System.out.println("Enter the Email id; ");
        String email=sc.nextLine();
        System.out.println("Enter the PassWord: ");
        String pass=sc.nextLine();
        Users user=UserDAO.login(email,pass);
        
        if(user==null || (!user.role().toLowerCase().equals(role.toLowerCase()))){
            System.out.println("Invalid Credentials");
            return;
        }
        System.out.println("Welcome "+" "+user.getName()+ ","+user.role());

        if(user instanceof Manager){
            menu((Manager)user);
        }else{
            menu((Customer)user);
        }
    }

    public static void menu(Customer customer){
        System.out.println("Enter the choice: ");
        while (true) {
            System.out.println("1.Check Balance ");
            System.out.println("2.Money withDrawal");
            System.out.println("3.Money Deposit");
            System.out.println("4.Send Money");
            System.out.println("5.History");
            System.out.println("6.Exit");
            System.out.println("Enter the choice: ");
            int choice=sc.nextInt();
            sc.nextLine();
            switch(choice){
                case 1:
                    customer.getBalance();
                    break;
                case 2:
                    customer.withDrawAmount();
                    break;
                case 3:
                    customer.depositAmount();
                    break;
                case 4:
                    customer.sendAmount();
                    break;
                case 5:
                    customer.history();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid Input");
            }
        }
    }

    public static void menu(Manager manager){
        while (true) {
            System.out.println("1.Add Customer");
            System.out.println("2.list All customer");
            System.out.println("3.Remove customer");
            System.out.println("4.Exit");
            System.out.println("Enter the choice: ");
            int choice=sc.nextInt();
            sc.nextLine();
            switch(choice){
                case 1:
                    manager.addCustomer();;
                    break;
                case 2:
                    manager.ListCustomer();
                    break;
                case 3:
                    manager.removeCustomer();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid Input");
            }
        }
    }
}

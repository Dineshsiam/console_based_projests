import java.time.LocalDate;
import java.util.*;
class Book{
    private String id;
    private String bookName;
    private String author;
    private int availableCopies;
    Book(String id,String bookName, String author,int copies){
        this.id=id;
        this.bookName=bookName;
        this.author=author;
        this.availableCopies=copies;
    }
    public String bookID(){
        return id;
    }
    public String bookName(){
        return bookName;
    }
    public String bookAuthor(){
        return author;
    }
    public boolean borrowBook(){
        if(availableCopies>0){
            availableCopies--;
            return true;
        }
        return false;
    }
    public void returnBook(){
        availableCopies++;
    }
    public boolean availibility(){
        return availableCopies>0;
    }
}

class Borrowed{
    Book book;
    LocalDate borrowDate;
    LocalDate returnDate;
    Borrowed(Book b){
        book=b;
        borrowDate=LocalDate.now();
    }
    public void returnDate(){
        returnDate=LocalDate.now();
    }
}

class Member{
    private String id;
    private String name;
    private List<Borrowed> borrowedBooks=new ArrayList<>();
    Member(String id,String name){
        this.id=id;
        this.name=name;
    }
     public void borrow(Book b) {
        Borrowed record = new Borrowed(b);
        borrowedBooks.add(record);
    }
    public List<Borrowed> getHistory() { return borrowedBooks; }
    public String getName() { return name; }
    public String getId() { return id; }
}

class LibrarySystem{
    HashMap<String,Book> books=new HashMap<>();
    HashMap<String,Member> members =new HashMap<>();
    Scanner sc=new Scanner(System.in);
    public void menu(){
        while(true){
            System.out.println("\n Library menu");
            System.out.println("1.Add book");
            System.out.println("2.Register member");
            System.out.println("3.Borrow Book");
            System.out.println("4.Return Book");
            System.out.println("5.List Books");
            System.out.println("6.Member History");
            System.out.println("7.Exit");
            int val=sc.nextInt();
            sc.nextLine();
            switch(val){
                case 1:
                    addBook();
                    break;
                case 2:
                    registerMember();
                    break;
                case 3:
                    borrowBook();
                    break;
                case 4:
                    returnBook();
                    break;
                case 5:
                    listBook();
                    break;
                case 6:
                    memberHistory();
                    break;
                case 7:
                    return;
                default:
                    System.out.println("Invalid Input");
                    break;
            }
        }
    }
    
    public void addBook(){
        System.out.println("Enter the book id : ");
        String id= sc.nextLine();
        System.out.println("Enter the BookName : ");
        String name=sc.nextLine();
        System.out.println("Enter the Author Name : ");
        String authorName=sc.nextLine();
        System.out.println("Enter the number of Books : ");
        int num=sc.nextInt();
        sc.nextLine();
        books.put(id,new Book(id,name,authorName,num));
        System.out.println("Book added");
    }

    public void registerMember(){
        System.out.println("Enter the ID : ");
        String id= sc.nextLine();
        System.out.println("Enter the Name : ");
        String name=sc.nextLine();
        members.put(id,new Member(id,name));
        System.out.println("Member added");
    }

    public void borrowBook(){
        System.out.println("Enter the member ID : ");
        String memberID=sc.nextLine();
        Member m=members.get(memberID);
        if(m==null){
            System.out.println("Invalid Member ID : ");
                return;
        }
        listBook();
        System.out.println("Enter the Book iD : ");
        String id=sc.nextLine();
        Book book=books.get(id);
        if(book==null || !book.availibility()){
            System.out.println("Book not Avilable");
        }
        if(book.borrowBook()){
            m.borrow(book);
        }
    }

   public void listBook() {
    System.out.println("\n--- Library Books ---");
    for (Map.Entry<String, Book> entry : books.entrySet()) {
        Book b = entry.getValue();
        System.out.println("Book ID: " + entry.getKey() +" | Name: " + b.bookName() +" | Author: " + b.bookAuthor());
    }
    }
    public void memberHistory(){
        System.out.println("Enter the ID :");
        String id=sc.nextLine();
        Member m=members.get(id);
        List<Borrowed> list=m.getHistory();
        for(int i=0;i<list.size();i++){
            System.out.println(list.get(i).book.bookName() +"|Borrowed Date "+list.get(i).borrowDate +"|Returned Date "+ list.get(i).returnDate);
        }
    }

    public void returnBook(){
        System.out.println("Enter the ID :");
        String id=sc.nextLine();
        Member m=members.get(id);
        List<Borrowed> list = m.getHistory();
        System.out.print("Enter Book Name to Return: ");
        String bookName = sc.nextLine();
        for(Borrowed br : list){
            if(br.book.bookName().equals(bookName)){
                br.book.returnBook();
                br.returnDate();
                System.out.println("✔ Book Returned Successfully!");
                break;
            }
        }
    }
}
public  class LibraryManagementSystem{
    public static void main(String args[]){
        LibrarySystem sys= new LibrarySystem();
        sys.menu();
    }
}
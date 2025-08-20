package miniProject;
import java.util.*;

class Book{
    private int bookId;
    private String title;
    private String author;
    private boolean isAvailable;

    Book(int bookId,String title, String author ){
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }

    public int getBookId(){ return bookId;}
    public String getTitle(){return title;}
    public String getAuthor(){return author;}
    public boolean isAvailable(){return isAvailable;}

    public void borrowBook(){
        this.isAvailable = false;
    }
    public void returnBook(){
        this.isAvailable = true;
    }

    public String toString(){
        return bookId + " : " + title + " by " + author + " ["+ (isAvailable? "Available" : " Not Available")+ "]";    }

}

 class User{
    private int userId;
    private String Name;

    User(int userId, String Name){
        this.userId = userId;
        this.Name = Name;
    }

    public int getuserId(){return userId;}
    public String getuserName(){return Name;}

    
    public String toString(){
        return userId + ": " + Name;
    }

}

class Library{
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<User> users = new ArrayList<>();

    public void addBook(Book book){
        books.add(book);
    }

    public void registerUser(User user){
        users.add(user);
    }

    public void displayBooks(){
        for(Book book :books){
            System.out.println(book);
        }
    }

    public Book findBookById(int id){
        for(Book book : books){
            if(book.getBookId() == id){
                return book;
            }
        }
        return null;
    }

    public User findUserById(int id){
        for(User user : users){
            if(user.getuserId() == id) return user;
        }
        return null;
    }

    public boolean borrowBook(int bookId){
        Book book = findBookById(bookId);
        if(book != null && book.isAvailable()){
            book.borrowBook();
            return true;
        }
        return false;
    }

    public boolean returnBook(int bookId){
        Book book = findBookById(bookId);
        if(book != null && !book.isAvailable()){
            book.returnBook();
            return true;
        }
        return false;
    }

}

public class librarySystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library =  new Library();
        library.addBook(new Book(123,"Maths 1","ABc"));
        library.addBook(new Book(456,"Maths 2","XYZ"));
        library.addBook(new Book(789,"Maths 3","DEF"));
        library.registerUser(new User(16,"Anirudh"));
        library.registerUser(new User(116,"Vadiraj"));
        library.registerUser(new User(45,"Gotti"));

        int choice;
        do{
            System.out.println("\n----- Library Menu -----");
            System.out.println("1: Display Books");
            System.out.println("2: Borrow book");
            System.out.println("3: Return Book");
            System.out.println("4: Add Book");
            System.out.println("5: Register user");
            System.out.println("6: Exit");
            System.out.println("Enter Choice: ");
            choice = sc.nextInt();

            switch(choice){
                case 1 :
                library.displayBooks();
                break;
                
                case 2:
                System.out.println("Enter Book ID to borrow: ");
                int bid = sc.nextInt();
                if(library.borrowBook(bid)){
                    System.out.println("Book borrowed Successfully");
                }
                else{
                    System.out.println("Book not available or Invalid ID.");

                }
                break;

                case 3:
                System.out.println("Enter Book ID to Return: ");
                int rid = sc.nextInt();
                if(library.returnBook(rid)){
                    System.out.println("Book returned Successfully ");

                }
                else{
                    System.out.println("Invalid Book ID or Book not Borrowed ");
                }
                break;

                case 4:
                System.out.println("Enter new Book ID");
                int newId = sc.nextInt();
                sc.nextLine();
                System.out.println("Enter title : ");
                String title = sc.nextLine();
                System.out.println("Enter author: ");
                String author =  sc.nextLine();
                library.addBook(new Book(newId,title,author));
                System.out.println("Book added Successfully");
                break;

                case 5:
                System.out.println("Enter new User Id: ");
                int newUId = sc.nextInt();
                sc.nextLine();
                System.out.println("Enter User name :");
                String name = sc.nextLine();
                library.registerUser(new User(newUId,name));
                System.out.println("User registered Successfully");
                break;

                case 6:
                System.out.println("Exiting Library System..........");
                break;

                default:
                System.out.println("Invalid Choice!!");


            }
            
        }
        while( choice != 6);


    }
}

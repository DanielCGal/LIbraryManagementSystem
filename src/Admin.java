import java.util.Scanner;

public class Admin extends Book implements ModifyDetails, ModifyLibrary, SearchUser, SearchBook{

    Scanner scanner = new Scanner(System.in);

    App app = new App();

    private String Title;
    private String Author, newattribute;
    private String ISBN;
    private int setattribute;

    private String username;

    @Override
    public void addBooks() {

        System.out.println("------------------------------------------------");
        System.out.println("                   Add Book                     ");
        System.out.println("------------------------------------------------");

        System.out.print("Name of the Book: ");
        Title = scanner.nextLine();
        System.out.print("\nName of the Author: ");
        Author = scanner.nextLine();
        System.out.print("\nISBN Code: ");
        ISBN = scanner.nextLine();
    

        setbook(ISBN, Title, Author);

    }

    @Override
    public void removebook() {

        System.out.println("------------------------------------------------");
        System.out.println("                 Remove Book                    ");
        System.out.println("------------------------------------------------");

        System.out.print("Name of the Book you want to remove: ");
        Title = scanner.nextLine();

        removebooks(Title);

    }

    @Override
    public void setBookDetail() {

        System.out.println("------------------------------------------------");
        System.out.println("                 Set Book Details               ");
        System.out.println("------------------------------------------------");

        System.out.print("Name of the Book you want to Edit: ");
        Title = scanner.nextLine();
        System.out.print("\nWhat attribute of the Book you want to Modify?: \n1-ISBN\n2-Title\n3-Author\n");
        setattribute = scanner.nextInt();
        scanner.nextLine();
        System.out.print("\nPut Changes: ");
        newattribute = scanner.nextLine();


        setBookDetails(Title,setattribute,newattribute);

    }

    @Override
    public void searchbook(){

        System.out.println("------------------------------------------------");
        System.out.println("                  Search Book                   ");
        System.out.println("------------------------------------------------");

        System.out.println("Title of the book you want to Search");
        Title = scanner.nextLine();
        isBookexist(Title);

        
    }

    @Override
    public void searchuser() {

        System.out.println("------------------------------------------------");
        System.out.println("                  Search User                   ");
        System.out.println("------------------------------------------------");

        System.out.println("Name of the User you want to search.");
        username = scanner.nextLine();
        App.user.isUserExist(username);
        
    }

    public void deleteuser(){

        System.out.println("------------------------------------------------");
        System.out.println("                  Delete User                   ");
        System.out.println("------------------------------------------------");

        System.out.println("Name of the User you want to delete.");
        username = scanner.nextLine();
        App.user.deleteuser(username);


    }

    public void listofuser(){

        App.user.listofuser();

    }
    
    public void booklist() {
        
        listofbooks(true);

    }

    public void activitylog(){

        App.user.activityhistory();
        
    }

}
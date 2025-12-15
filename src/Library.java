import java.io.Serializable;
import java.util.ArrayList;

public class Library implements Serializable{

    //Available Books
    static ArrayList<Integer> BookID = new ArrayList<Integer>();
    static ArrayList<String> ISBN = new ArrayList<String>();
    static ArrayList<String> BookTitle = new ArrayList<String>();
    static ArrayList<String> BookAuthor = new ArrayList<String>();
    static ArrayList<String> BookStatus = new ArrayList<String>();

    //Borrowed Boooks
    static ArrayList<Integer> BorrowedBookID = new ArrayList<Integer>();
    static ArrayList<String> BorrowedISBN = new ArrayList<String>();
    static ArrayList<String> BorrowedBookTitle = new ArrayList<String>();
    static ArrayList<String> BorrowedBookAuthor = new ArrayList<String>();
    static ArrayList<String> BorrowedBookStatus = new ArrayList<String>();

    //Available Books for serialized
    ArrayList<Integer> SerBookID = new ArrayList<Integer>();
    ArrayList<String> SerISBN = new ArrayList<String>();
    ArrayList<String> SerBookTitle = new ArrayList<String>();
    ArrayList<String> SerBookAuthor = new ArrayList<String>();
    ArrayList<String> SerBookStatus = new ArrayList<String>();

    //Borrowed Boooks
    ArrayList<Integer> SerBorrowedBookID = new ArrayList<Integer>();
    ArrayList<String> SerBorrowedISBN = new ArrayList<String>();
    ArrayList<String> SerBorrowedBookTitle = new ArrayList<String>();
    ArrayList<String> SerBorrowedBookAuthor = new ArrayList<String>();
    ArrayList<String> SerBorrowedBookStatus = new ArrayList<String>();

    public void deseriallizationstatic(){

        BookID = SerBookID;
        ISBN = SerISBN;
        BookTitle = SerBookTitle;
        BookAuthor = SerBookAuthor;
        BookStatus = SerBookStatus;

        BorrowedBookID = SerBorrowedBookID;
        BorrowedISBN = SerBorrowedISBN;
        BorrowedBookTitle = SerBorrowedBookTitle;
        BorrowedBookAuthor = SerBorrowedBookAuthor;
        BorrowedBookStatus = SerBorrowedBookStatus;

    }

    public void serializationstatic(){

        SerBookID = BookID;
        SerISBN = ISBN;
        SerBookTitle = BookTitle;
        SerBookAuthor = BookAuthor;
        SerBookStatus = BookStatus;

        SerBorrowedBookID = BorrowedBookID;
        SerBorrowedISBN = BorrowedISBN;
        SerBorrowedBookTitle = BorrowedBookTitle;
        SerBorrowedBookAuthor = BorrowedBookAuthor;
        SerBorrowedBookStatus = BorrowedBookStatus;

    }

    User user = new User();

    public static int updatesize(){ return BookID.size(); };

    public void isBookexist(String booktitle){

        int size = updatesize();
        for(int x = 0; x<size; x++){

            if(booktitle.equals(Library.BookTitle.get(x))){

                System.out.println("----------------------------------");
                System.out.println("      Book Existed in the list    ");
                System.out.println("----------------------------------");
                System.out.println("Book Attribute: ");
                System.out.printf("Book Title: %s\n", Library.BookTitle.get(x));
                System.out.printf("Book Author: %s\n", Library.BookAuthor.get(x));
                System.out.printf("Book ISBN: %s\n", Library.ISBN.get(x));
                System.out.printf("Book ID: %d\n", Library.BookID.get(x));
                System.out.printf("Book Status: %s\n", Library.BookStatus.get(x));
                return;

            }

        }

        System.out.println("----------------------------------");
        System.out.println("   Book not Existed in the list   ");
        System.out.println("----------------------------------");

    }

    public void addBooks(int BookID, String ISBN, String BookTitle, String BookAuthor){

        Library.BookID.add(BookID);
        Library.ISBN.add(ISBN);
        Library.BookTitle.add(BookTitle);
        Library.BookAuthor.add(BookAuthor);
        Library.BookStatus.add("Available");

        App.user.activityHistory.add("Admin: " + App.user.currentlyusename + " added " + BookTitle + " at " + App.user.timestamp + "\n");

        System.out.printf("Book %s Added! \n", BookTitle);

    }

    public void removebooks(String title){

        int size = updatesize();

        for(int x = 0; x<size; x++){

            if(title.equals(BookTitle.get(x))){

                System.out.printf("Book %s Removed!\n", BookTitle.get(x));
                App.user.activityHistory.add("Admin: " + App.user.currentlyusename + " remove " + BookTitle.get(x) + " at " + App.user.timestamp + "\n" );

                Library.BookID.remove(x);
                Library.ISBN.remove(x);
                Library.BookTitle.remove(x);
                Library.BookAuthor.remove(x);
                Library.BookStatus.remove(x);
                break;

            }

        }


    }

    public void borrowBook(String wantedbook, String name){

        int size = updatesize();
        boolean found = false;
        
        for(int x = 0; x<size; x++){
            
            if(wantedbook.equals(BookTitle.get(x))){ 

                App.user.activityHistory.add("Student: " + App.user.currentlyusename + " Borrowed " + BookTitle.get(x) + " at " + App.user.timestamp + "\n" );

                System.out.println("--------------------------------------------");
                System.out.printf("Borrowed Book: %s by %s Sucessfully!\n", Library.BookTitle.get(x), Library.BookAuthor.get(x));
                System.out.println("--------------------------------------------");
                BorrowedBookID.add(Library.BookID.get(x));
                BorrowedBookAuthor.add(Library.BookAuthor.get(x));
                BorrowedBookTitle.add(Library.BookTitle.get(x));
                BorrowedISBN.add(Library.ISBN.get(x));
                BorrowedBookStatus.add("Borrowed Book By: " + name);

                Library.BookID.remove(x);
                Library.BookTitle.remove(x);
                Library.BookAuthor.remove(x);
                Library.ISBN.remove(x);
                Library.BookStatus.remove(x);

                found = true;
                break;

            }
            
        }

        if(!(found)){

            System.out.println("--------------------------------------------");
            System.out.println("           Book Title does not exist        ");
            System.out.println("--------------------------------------------");

        }

    }

    public void returnBook(String Title){

        int size = BorrowedBookTitle.size();
        boolean found = false;

        for(int x = 0; x<size; x++){

            if(Title.equals(Library.BorrowedBookTitle.get(x))){

                App.user.activityHistory.add("Student: " + App.user.currentlyusename + " Returned " + BookTitle.get(x) + " at " + App.user.timestamp + "\n" );

                System.out.println("--------------------------------------------");
                System.out.printf("Returned Book: %s by %s Sucessfully!\n", Library.BorrowedBookTitle.get(x), Library.BorrowedBookAuthor.get(x));
                System.out.println("--------------------------------------------");
                BookID.add(Library.BorrowedBookID.get(x));
                BookAuthor.add(Library.BorrowedBookAuthor.get(x));
                BookStatus.add("Available");
                BookTitle.add(Library.BorrowedBookTitle.get(x));
                ISBN.add(Library.BorrowedISBN.get(x));

                Library.BorrowedBookID.remove(x);
                Library.BorrowedBookTitle.remove(x);
                Library.BorrowedBookAuthor.remove(x);
                Library.BorrowedISBN.remove(x);
                Library.BorrowedBookStatus.remove(x);

                found = true;

            }
            
        }

        if(!(found)){

            System.out.println("--------------------------------------------");
            System.out.println("   Book is not registered in this Library   ");
            System.out.println("--------------------------------------------");

        }

        
    }

    public void listofbooks(boolean ifadmin){

        int size = updatesize();
        int size2 = Library.BorrowedBookTitle.size();
        int count = 1;
        boolean isbook = false;

        if(ifadmin){

            System.out.println("--------------------------------------------");
            System.out.println("       List of Available/Borrowed Books     ");
            System.out.println("--------------------------------------------");

            for(int x = 0; x<size; x++){

                System.out.printf("%d. Book Title: %s | Book Author: %s | Book Status: %s\n", count, Library.BookTitle.get(x), Library.BookAuthor.get(x),Library.BookStatus.get(x));
                count++;
                
            }

            for(int x = 0; x<size2; x++){

                System.out.printf("%d. Book Title: %s | Book Author: %s | Book Status: %s\n", count, Library.BorrowedBookTitle.get(x), Library.BorrowedBookAuthor.get(x),Library.BorrowedBookStatus.get(x));
                count++;


            }

            isbook = true;
    
        } else {

            System.out.println("--------------------------------------------");
            System.out.println("          List of Available Books           ");
            System.out.println("--------------------------------------------");

            for(int x = 0; x<size; x++){

                if(Library.BookStatus.get(x).equals("Available")){

                    System.out.printf("%d. Book Title: %s | Book Author: %s | Book Status: %s\n", count, Library.BookTitle.get(x), Library.BookAuthor.get(x),Library.BookStatus.get(x));
                    count++;

                } 

                
            }

            isbook = true;

        }
        
        if(!(isbook)){

            System.out.println("--------------------------------------------");
            System.out.println("          No Books in the Library           ");
            System.out.println("--------------------------------------------");

        }

    }

    public  void setBookISBN(int index, String newISBN){

        Library.ISBN.set(index, newISBN);

    }

    public void setBookTitle(int index, String newTitle){

        Library.BookTitle.set(index, newTitle);


    }

    public void setBookAuthor(int index, String newAuthor){

        Library.BookAuthor.set(index, newAuthor);

    }


}
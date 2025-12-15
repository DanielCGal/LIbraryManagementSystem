import java.util.Scanner;

public class Borrower extends Library implements Borrowbooks, SearchBook{

    Scanner scan = new Scanner(System.in);

    private String Title;

    @Override
    public void Borrowbook(String name) {

        System.out.println("------------------------------------------------");
        System.out.println("                   Borrow Book                  ");
        System.out.println("------------------------------------------------");
        System.out.println("What Title of the Book you want to Borrow?");
        Title = scan.nextLine();

        borrowBook(Title, name);

    }

    @Override
    public void returnbook() {

        System.out.println("------------------------------------------------");
        System.out.println("                   Return Book                  ");
        System.out.println("------------------------------------------------");
        System.out.println("Title of the Book you want to Return?");
        Title = scan.nextLine();

        returnBook(Title);
        
    }

    @Override
    public void searchbook() {

        System.out.println("------------------------------------------------");
        System.out.println("                   Search Book                  ");
        System.out.println("------------------------------------------------");
        System.out.println("Title of the book you want to Search");
        Title = scan.nextLine();

        isBookexist(Title);
        
    }

    public void booklist() {

        listofbooks(false);
    }

}

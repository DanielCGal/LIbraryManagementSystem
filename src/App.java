import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Scanner;

public class App extends User implements Serializable{

    Scanner scan = new Scanner(System.in);
    static Admin adminclass = new Admin();
    static Borrower borrowerclass = new Borrower();
    static User user = new User();
    static Library library = new Library();
    private String username;
    private String password;
    private boolean check;
    private boolean endprogram = false;
    private boolean isregistered = false;

    public static void main(String[] args) throws Exception {

        //new GUI();

        App app = new App();
        app.deserialized();
        app.maincode();
        app.serialize();
        System.out.println("Thank you for using Library Management System!");

    }

    public void serialize()throws Exception{

        library.serializationstatic();
        FileOutputStream LibraryFileOut = new FileOutputStream("LibraryInfo.ser");
        FileOutputStream UserFileOut = new FileOutputStream("UserInfo.ser");
        ObjectOutputStream out1 = new ObjectOutputStream(LibraryFileOut);
        ObjectOutputStream out2 = new ObjectOutputStream(UserFileOut);
        out1.writeObject(library);
        out2.writeObject(user);
        out1.close();
        out2.close();
        LibraryFileOut.close();
        UserFileOut.close();

    }

    public void deserialized() throws Exception{

            FileInputStream LibraryFileIn = new FileInputStream("LibraryInfo.ser");
            FileInputStream UserFileIn = new FileInputStream("UserInfo.ser");
            ObjectInputStream in1 = new ObjectInputStream(LibraryFileIn);
            ObjectInputStream in2 = new ObjectInputStream(UserFileIn);
            library = (Library) in1.readObject();
            user = (User) in2.readObject();
            in1.close();
            in2.close();
            LibraryFileIn.close();
            UserFileIn.close();

            library.deseriallizationstatic();


    }

    private void maincode(){

        do{
            do{

                isregistered = false;

                System.out.println("-----------------------------------------------");
                System.out.println("Enter username or Email.\nNote: Type register for new User Creation. Type end for end program");
                username = scan.nextLine();
    
                if(username.toLowerCase().equals("register")){
                    
                    register();
                    isregistered = true;
    
                } else if(username.toLowerCase().equals("end")){

                    endprogram = true;
                    break;

                }
    
                if(!(isregistered)){

                    System.out.println("Enter password");
                    password = scan.nextLine();

                    check = user.loginverify(username, password);

                }
            
            } while (!(check) || isregistered);
            
            if(endprogram) break;

            check = user.isAdmin(username);
    
            if(check){
    
                admin();
    
            } else {
    
                borrower();
    
            }

        } while(!(endprogram));


    }

    private void register(){

        System.out.println("----------------------------");
        System.out.println("        USER CREATION       ");
        System.out.println("----------------------------");

        String NewUsername;
        String NewEmail;
        String NewPassword;
        String NewRole;
        long NewContactInfo;

        System.out.println("Type your username: ");
        NewUsername = scan.nextLine(); 
        System.out.println("Type your Email: ");
        NewEmail = scan.nextLine();
        System.out.println("Type your Password: ");
        NewPassword = scan.nextLine();

        do{

            System.out.println("Role of the new User?\nAdmin or Student?");
            NewRole = scan.nextLine();

            if(NewRole.toLowerCase().equals("admin")){

                break;

            } else if (NewRole.toLowerCase().equals("student")){

                break;

            }

        } while (true);
        
        System.out.println("Type your ContactInfo");
        NewContactInfo = scan.nextLong();
        scan.nextLine();
        
        user.addUser(NewUsername, NewEmail, NewContactInfo, NewPassword, NewRole.toUpperCase());

    }

    private void admin(){

        boolean logout = false;
        String choose;

        do{

            System.out.println("---------------------------------------------------------------------------");
            System.out.printf("                      Welcome Admin %s!                                \n", user.currentlyusename);
            System.out.println("---------------------------------------------------------------------------");
            System.out.printf("Choose option: \n1: Add Books\n2: Set Book Details\n3: Remove Book\n4: Search Book\n5. List of Books\n6. Search User\n7. Delete User\n8. List of User\n9. Activity Log\n10. Logout\n");
            choose = scan.nextLine();

            switch(choose){

                case "1":
                adminclass.addBooks();
                break;

                case "2":
                adminclass.setBookDetail();
                break;

                case "3":
                adminclass.removebook();
                break;

                case "4":
                adminclass.searchbook();
                break;

                case "5":
                adminclass.booklist();
                break;

                case "6":
                adminclass.searchuser();
                break;

                case "7":
                adminclass.deleteuser();
                break;

                case "8":
                adminclass.listofuser();
                break;

                case "9":
                adminclass.activitylog();
                break;

                case "10":
                logout = true;
                currentlyusename = null;
                break;

            }

        } while (!(logout));

    }

    private void borrower(){

        boolean logout = false;
        String choose;

        do{

            System.out.println("---------------------------------------------------------------------------");
            System.out.printf("                      Welcome Student %s!                            \n", user.currentlyusename);
            System.out.println("---------------------------------------------------------------------------");
            System.out.printf("Choose option: \n1: Borrow Books\n2: Return Books\n3: Searchbook\n4: List of Books\n5: Logout\n");
            choose = scan.nextLine();
            //scan.nextLine();

            switch(choose){

                case "1":
                borrowerclass.Borrowbook(user.currentlyusename);
                break;

                case "2":
                borrowerclass.returnbook();
                break;

                case "3":
                borrowerclass.searchbook();
                break;

                case "4":
                borrowerclass.booklist();
                break;

                case "5":
                logout = true;
                currentlyusename = null;
                break;

            }

        } while (!(logout));


    }
}

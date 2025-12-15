import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;

public class User implements Serializable{

    Date timestamp = new Date();

    public ArrayList<String> userName = new ArrayList<String>();
    private ArrayList<String> userEmail = new ArrayList<String>();
    private ArrayList<Long> userContactInfo = new ArrayList<Long>();
    private ArrayList<String> userPassword = new ArrayList<String>();
    private ArrayList<String> userRole = new ArrayList<String>();
    protected ArrayList<String> activityHistory = new ArrayList<String>();
    public String currentlyusename;

    public int updatesize(){ return userName.size(); };

    public boolean loginverify(String usernameoremail, String password){

        int size = userName.size();

        for(int x = 0; x<size; x++){

            if((usernameoremail.equals(userName.get(x))) || usernameoremail.equals(userEmail.get(x))){

                if(password.equals(userPassword.get(x))){

                    System.out.println("Password Valid!");
                    currentlyusename = this.userName.get(x);
                    return true;


                } else {

                    System.out.println("Password Invalid!");

                    return false;

                }


            }


        }

        System.out.println("Username not found!");
        return false;

    }
    
    public void addUser(String newUsername, String newUserEmail, long newUserContactinfo, String newPassword, String newRole){

        userName.add(newUsername);
        userEmail.add(newUserEmail);
        userContactInfo.add(newUserContactinfo);
        userPassword.add(newPassword);

        if(newRole.equals("ADMIN")){

            userRole.add("Admin");

        } else {

            userRole.add("Borrower");


        }

        System.out.println("-----------------------------------------------");
        System.out.println(newUsername + " officialy Registered");
       
    }

    public void isUserExist(String username){

        int size = updatesize();
        for(int x = 0; x<size; x++){

            if(username.equals(userName.get(x))){

                System.out.println("----------------------------------");
                System.out.println("            User Details          ");
                System.out.println("----------------------------------");
                System.out.printf("Name: %s\n", userName.get(x));
                System.out.printf("Email: %s\n", userEmail.get(x));
                System.out.printf("Contact Info: %d\n", userContactInfo.get(x));
                System.out.printf("User Role: %s\n", userRole.get(x));
                return;

            }

        }

        System.out.println("----------------------------------");
        System.out.println("          User Not Exist          ");
        System.out.println("----------------------------------");

    }

    public void deleteuser(String username){

        int size = updatesize();

        for(int x = 0; x<size; x++){

            if(username.equals(userName.get(x))){

                System.out.printf("User %s Delete!\n", userName.get(x));
                activityHistory.add("Admin: " + currentlyusename + " deleted " + userName.get(x) + " at " + timestamp);

                userName.remove(x);
                userEmail.remove(x);
                userContactInfo.remove(x);
                userPassword.remove(x);
                userRole.remove(x);

                
                break;

            }

        }


    }

    public void listofuser(){

        int size = updatesize();
        int count = 1;

        if(size == 0){

            System.out.println("--------------------------------------------");
            System.out.println("               No User for now              ");
            System.out.println("--------------------------------------------");

            return;

        }

            System.out.println("--------------------------------------------");
            System.out.println("           List of Registerd Users          ");
            System.out.println("--------------------------------------------");

        for(int x = 0; x<size; x++){

            System.out.printf("%d. User Name: %s | User Email: %s | User Role: %s\n", count, userName.get(x), userEmail.get(x), userRole.get(x));
            count++;
            
        }




    }
    
    public boolean isAdmin(String userName){

        int size = this.userName.size();

        for(int x = 0; x<size; x++){

            if(userName.equals(this.userName.get(x)) || userName.equals(this.userEmail.get(x))){

                boolean result = (userRole.get(x).equals("Admin")) ? true : false;
                return result;

            }


        }
        System.out.println("Not Existed Username!");
        return false;


    }

    public void activityhistory(){

        int size = activityHistory.size();

        System.out.println("--------------------------------------------");
        System.out.println("              Activity History              ");
        System.out.println("--------------------------------------------");

        for(int x = 0; x<size; x++){

            System.out.print(activityHistory.get(x));

        }

    }

}

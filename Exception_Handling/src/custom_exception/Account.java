
package custom_exception;

import java.util.Scanner;

public class Account {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("Enter UserName:");
        String username = scan.nextLine();

        System.out.println("Enter Password:");
        String password = scan.nextLine();

        if (username.equals("Sujith")) {

            if (password.equals("Sujith@2004")) {

                System.out.println("Login Successfull");

            } else {

                try {
                    //InvalidPasswordException p = new InvalidPasswordException();
                	throw new InvalidPasswordException();
                   // throw p;
                }
                catch (InvalidPasswordException e) {
                    System.out.println("Invalid Password");
                }
            }

        } else {

            try {
               // InvalidUsernameException e = new InvalidUsernameException();
            	throw new InvalidUsernameException();
                //throw e;
            }
            catch (InvalidUsernameException e) {
                System.out.println("Invalid Username");
            }
        }
    }
}

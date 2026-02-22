
/**
 * Write a description of class NameAndInitials here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class NameAndInitials
{
    public static void main(String [] args){
        String firstName;
        String midName;
        String lastName;
        
        char firstInit;
        char midInit;
        char lastInit;
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your fisrt name: ");
        firstName = scanner.next();
        System.out.println("Enter your middle name: ");
        midName = scanner.next();
        System.out.println("Lastly, enter your last name: ");
        lastName = scanner.next();
        System.out.println("Your name is: " + firstName + " " + midName + " " + lastName);
        System.out.println("Your initials are: " + firstName.charAt(0) + "." + midName.charAt(0) + "." + lastName.charAt(0) + ".");
        
        
    }
}
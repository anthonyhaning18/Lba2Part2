
/**
 * Write a description of class FavoriteCity here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class FavoriteCity
{
    public static void main(String [] args){
        String city;
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a city name: ");
        city = scanner.nextLine();
        System.out.println("The city entered has: " + city.length() + " chars");
        
        String upperCaseCity = city.toUpperCase();
        String lowerCaseCity = city.toLowerCase();
        char firstLetter = city.charAt(0);
        
        System.out.println("In upper case: " + city.toUpperCase());
        System.out.println("In lower case: " + city.toLowerCase());
        System.out.println("The first character is: " + firstLetter);
        
    }
}
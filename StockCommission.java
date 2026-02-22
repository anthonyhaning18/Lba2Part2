/**
 * Write a description of class StockCommission here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class StockCommission
{
   public static void main(String [] args){
       int numShares;
       double pricePerShare;
       double amountPaidForStock;
       double commissionAmount;
       double totalPaid;
       final double COMM_RATE = 0.02;
       
       Scanner scanner = new Scanner(System.in);
       
       System.out.println("Enter number of shares purchased: ");
       numShares = scanner.nextInt();
       System.out.println("Enter price per share: ");
       pricePerShare = scanner.nextDouble();
       
       amountPaidForStock = numShares * pricePerShare;
       commissionAmount = amountPaidForStock * COMM_RATE;
       totalPaid = amountPaidForStock + commissionAmount;
       
       System.out.printf("Amount paid for the stock: $%.2f%n", amountPaidForStock);
       System.out.printf("Commission: $%.2f%n", commissionAmount);
       System.out.printf("Total amount paid: $%.2f%n", totalPaid);
           
    }
}

/**
 * The program "MovieTheaterCalculator" can calculates the total cost of a movie theater visit.
 *
 * Author: My Tu Le
 * Date: 3 February, 2026
 */
public class MovieTheaterCalculator
{
    /*Step 1: Create a Java class named MovieTheaterCalculator.*/
    public static void main(String[]args)
    {
        /*Step 2: Declare and initialize variables for the following.*/
        double priceOfOneMovieTicket = 19.11;
        int numberOfTicketsPurchased = 4;
        double priceOfOneSnack = 8.60;
        int numberOfSnacksPurchased = 5;
        double salesTaxRate = 10;
        
        /*Step 3: Use arithmetic expressions to calculate.*/
        double totalTicketCost =0;
        totalTicketCost += priceOfOneMovieTicket * numberOfTicketsPurchased;
        
        double totalSnackCost =0;
        totalSnackCost += priceOfOneSnack * numberOfSnacksPurchased;
        
        double subtotal = totalTicketCost + totalSnackCost;
        double salesTaxAmount = subtotal * salesTaxRate;
        double finalTotalCost = subtotal + salesTaxAmount;        
        
        /*Display all results*/
        System.out.println("Ticket Cost: $" + totalTicketCost);
        System.out.println("Snack Cost: $" + totalSnackCost);
        System.out.println("Subtotal: $" + subtotal);
        System.out.println("Sales Tax: $" + salesTaxAmount);
        System.out.println("Final Total: $" + finalTotalCost);
    }
    
}
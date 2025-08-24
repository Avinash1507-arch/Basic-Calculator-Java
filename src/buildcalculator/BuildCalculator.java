/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package buildcalculator;
import java.util.Scanner;

/**
 *
 * @author Avinash Arepaka
 */
public class BuildCalculator {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
       String again ;
        do{
            // TODO: Ask user for two numbers
            System.out.print("Enter the first number:");
            int num1 = input.nextInt();
            System.out.print("Enter the Second number:");
            int num2 = input.nextInt();
            input.nextLine(); // Fix 1: Clear newline
            System.out.println("Enter the Calculation type:");
            String Cal = input.nextLine();            
            System.out.println(Cal);
            // scanner.close();
            switch (Cal) {
                case "+":
                    System.out.println(num1 + num2);
                    break;
                case "-":
                    System.out.println(num1 - num2);
                    break;
                case "*":
                    System.out.println(num1 * num2);
                    break;
                case "/":                    
                    if (num2 == 0) {
                        System.out.println("Cannot divide by Zero"); 
                    } else {
                        System.out.println(num1 / num2);
                    }                    
                    break;                    
                default:
                    System.out.println("Invalid Calculation chosen by end user");
            }
        // TODO code application logic here
        // TODO: Use a while loop to keep calculating while 'again' is 'y'
        // TODO: Ask user for two numbers
        // TODO: Ask user for the operation (+, -, *, /)
        // TODO: Use if-else to perform the operation
        // TODO: Handle division by zero case
        // TODO: Ask if user wants to continue
        System.out.println("Do you want to calculate again?");
        again = input.nextLine();
        // scanner.close();
        } while(again.equalsIgnoreCase("Y"));
        System.out.println("Thank you for using the calculator.");
    }
}

import java.util.Scanner;

/**
 * Write a description of class qno7 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class qno7
{
 public static void main(String[] args){
     
        
        Scanner sc = new Scanner(System.in);
        char choice ='y';
       

        while ( choice=='y' || choice=='Y') {

            
            System.out.print("Enter first number: ");
            double num1 = sc.nextDouble();
            
            System.out.print("Enter second number: ");
            double num2 = sc.nextDouble();

         
            System.out.print("Choose an operation (+, -, *, /): ");
            char operation = sc.next().charAt(0);

            double result;

           
            switch (operation) {
                case '+':
                    result = num1 + num2;
                    System.out.println("Result: " + result);
                    break;

                case '-':
                    result = num1 - num2;
                    System.out.println("Result: " + result);
                    break;

                case '*':
                    result = num1 * num2;
                    System.out.println("Result: " + result);
                    break;

                case '/':
                    if (num2 != 0) {
                        result = num1 / num2;
                        System.out.println("Result: " + result);
                    } 
                    break;

                default:
                    System.out.println("Invalid operation! Please try again.");
                    break;
            }

          
            System.out.print("Do you want to perform another calculation? (yes/no): ");
            choice=sc.next().charAt(0);
        }
            

        System.out.println("stopped");
        
    }
}
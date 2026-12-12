package Exception;
import java.io.FileReader;
import java.io.IOException;

public class Tutorial1 {
    static void main() {
        int balance = 2000;
        int withdrawal = 5000;
        int remaining = balance - withdrawal;
        System.out.println("Remaining balance: " + remaining);
        System.out.println("Transaction completed");
        /*Remaining balance: -3000
        Transaction completed
        It's not show any exception,but it's not a valid logic */
        /*Example of runtime exception(Checked Exception)*/
        int a = 10;
        int b = 0;
        int result = a / b;
        System.out.println(result);
        System.out.println("Program completed");
        /*Example of compileTime exception(Unchecked Exception)*/
                //FileReader file = new FileReader("data.txt");

            }
        }
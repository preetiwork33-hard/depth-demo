package Exception;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

/*Here we learn the handle exception by try catch mechanism*/
public class HandelEx {
    static void main() {
/*Use try catch or throws to handle exceptions or only declare the Exceptions*/
        /*try{
            int result = 10/0;

        }
        catch(ArithmeticException e){
            System.out.println("not divided by zero");
        }*/
       /* try{
       FileReader file = new FileReader("data.txt");
        }
        catch (FileNotFoundException e) {
            System.out.println("File not found");
        }
        catch (IOException e){
            System.out.println("Error reading file");
        }
        here we use the two catch blocks this is replaced  by try with resources(feature of java)
        (only for implementing the Closable it's sub interface (Autocloseable))
          */
        try (BufferedReader reader =
                     new BufferedReader(
                             new FileReader("data.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        }
        catch (FileNotFoundException e){
            System.out.println("File not found");
        } catch (IOException e) {
            System.out.println("I/O Error");
        }


    }
}
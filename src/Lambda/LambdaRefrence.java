

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//here we discuss the method reference
public class LambdaRefrence {
   public static void print(String s){
        System.out.println(s);
    }
    static void main() {
        List<String > list = Arrays.asList("Preeti","Rahul","Anaya","Deepti");
              for (String s: list) {
                  System.out.println(s);
              }
 }
/*s)->System.out.println(s) this block of code just same as System.out.println(s);
* but  how  they decide type of data its use the target typing */

}
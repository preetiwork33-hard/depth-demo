package practice;

import java.util.ArrayList;
import java.util.List;

public class User {
    static void main() {
        ArrayList students = new ArrayList();

        students.add("Preeti");
        students.add("Rahul");
        students.add(100); // Accidentally added
        String name = (String) students.get(2);
    }
}
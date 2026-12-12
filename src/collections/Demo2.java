package collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;

public class Demo2 {
    static void main() {
        Collection<Integer> c = new ArrayList<>();
        c.add(10);
        c.add(11);
        c.add(12);
        c.add(13);
        c.add(15);
//        size inside the collection class
        System.out.println(c.size());
        //contains(Object o)
        System.out.println(c.contains(10));//true  O(N)
        /*ToArray*/
        Integer[] arr = c.toArray(new Integer[0]);
        System.out.println();//arr is refrence of the Integer class so we cant directly print use Arrays Class ToString method
        System.out.println(Arrays.toString(arr));
        //use boolean to add because in case of set not accept duplicate so return false
       boolean b=c.add(109);
        System.out.println(b);
        /*AddAll*/
        c.addAll(Set.of(123,32,243,4,34,43 ,323 , 54));
        System.out.println(c);
        boolean res=c.containsAll(Set.of(123,32,243,4,34,43));
        System.out.println(res);
        c.retainAll(Set.of(123,32,4,43));
        System.out.println(c);
        c.clear();
        System.out.println(c.isEmpty());
        System.out.println(c);

    }
}
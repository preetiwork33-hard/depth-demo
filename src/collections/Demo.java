package collections;

import java.util.*;
/*Iterable interface methods */
public class Demo {
    static void main() {

        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        System.out.println(list);//internally used toString()//[1, 2, 3, 4, 5]
        /*use iterable interface properties with collection class List*/
        Iterator<Integer>itration1=list.iterator();
      /*  System.out.println(itration1.next());
        while(itration1.hasNext()){
            System.out.println(itration1.next());
        }*/
        /*difference between simple traversing or iterable */
        while(itration1.hasNext()){
           Integer n=itration1.next();
           if(n%2==0){
             itration1.remove();
             //not use like list.remove(arg) show concurrent modification error
           }
        }
        System.out.println(list);
    }
}
package generics;

/*Generics with interfaces */
interface  Personal<T>{
    void priavacy();

}
/*class Person implements Personal<String>{
    @Override
    public void priavacy() {
        System.out.println("privacy Concern");
    }
}*/

public class Samplecode {
    public static void main(String[] args) {
/*Person person = new Person();
person.priavacy();*/
/*        //use anonymous for same code
        Personal<String> personal =new Personal<String>(){
            @Override
            public void priavacy() {
                System.out.println("privacy Concern by anonymous implementation");
            }
        };personal.priavacy();*/

        //now we can see the interface can be a functional so use Lambda
        Personal<String> personal2 = ()->{
           String gmail="preti@3274394";
            System.out.println("mail is"+gmail);

        };
        personal2.priavacy();



    }


}
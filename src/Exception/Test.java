package Exception;
/**/
class RepresentError{
    static void display() {
        display(); // Infinite recursion
    }

}
public class Test {

    public static void main(String[] args) {
        RepresentError r = new RepresentError();
        RepresentError.display();
    }
}
package generics;
//It is simple generics
class Coordinate<T>{
    private T x;
    private T y;
    Coordinate(T x, T y){
        this.x=x;
        this.y=y;
    }
    public void getCoordinate(){
        System.out.println(x+ ","+y);
    }
}
class UserData<T,U>{
    T Name ;
    U age ;
    UserData(T Name,U age){
        this.Name=Name;
        this.age=age;
    }

    @Override
    public String toString() {
        return " {name is "
                +Name+
                " age is "
                 +age;

    }
}

public class Test {
}
package easy;

public interface Car {

    void drive();
    default void stop(){}
    static void print(){}
}

interface Mdc{
    void prints();
}
class Bolero implements Car, Mdc{

    @Override
    public void drive() {
        System.out.println("Bolero is driving");
    }

    @Override
    public void stop() {
        Car.super.stop();
        System.out.println("Bolero is stopped");
    }
     static void print(){
        System.out.println("Bolero is printing");
    }

    @Override
    public void prints() {
        System.out.println("i'm printing");
    }
}

class BMW{
    static void main() {
        Bolero bolero=new Bolero();
        bolero.drive();
        bolero.stop();
        Bolero.print();
        bolero.prints();
    }
}
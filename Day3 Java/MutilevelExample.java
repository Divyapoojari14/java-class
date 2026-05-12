class Vehicle{
    Vehicle(){
        System.out.println("This is a vehicle");
    }
}
class FourWheeler extends Vehicle{
    FourWheeler(){
        System.out.println("4 Wheeler vehicles");
    }
}
class Car extends FourWheeler{
    Car(){
        System.out.println("This 4 Wheeler Vehicle is a car");
    }
}
public class MutilevelExample{
    public static void main(String[]arg){
        new Car();
    }
}
class Animal{
  Animal(){
    System.out.println("Animal eats");
  }  
}
class Dog extends Animal{
    Dog(){
        System.out.println("Dog barks");
    }
}
class Puppy extends Dog{
    Puppy(){
        System.out.println("Puppy weeps");
    }
}
class Cat extends Animal{
    Cat(){
        System.out.println("Cat meows");
    }
}
public class HybridExample{
    public static void main(String[]args){
        new Puppy();
        new Cat();
        new Dog();
    }
}
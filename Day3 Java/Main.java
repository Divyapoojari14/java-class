abstract class Student{
    abstract void study();//abstract method
    void attendClass(){ //concrete method
        System.out.println("Attending class...");
    }
}
class Section extends Student{
    void study(){
        System.out.println("Studying for exams...");
    }
}
public class Main{
    public static void main(String[]args){
        Section section = new Section();
        section.attendClass();//calling concrete method
        section.study();//calling abstract method implemented in section
    }
}
package b;
import a.ClassA;
public class ClassB extends ClassA {
    public static void main(String[] args) {
        ClassA ob = new ClassA();
        ob.setID(399);
         System.out.println("ID"+ob.getID());
        ob.methodA();
    }
    public void methodB() {
        

       
    }
    

}
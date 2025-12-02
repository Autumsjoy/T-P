// used to bind the data members of a class into a single unit
class mobile{
    private boolean power= false;
    public void power(){
        power = !power;
        System.out.println("power is on");
    }
     public void useApp(String App){
        if(power){
            System.out.println("App is: "+App);
        }
         else  {System.out.println("press the power button");}
     }
}
//   laptop class with pvt variables  brand, price , provide getter setter show encapsulation

class laptop{
    private String brand;
     private int price;
    public void setbrand(String brand){
  this.brand = brand;
    }
    public String getbrand(){ 
        return brand;


    }
     public void setPrice(int price)
     {
        this.price = price;

     }
      public int getPrice(){
 return price;
      }
}
public class encapsulation {
    public static void main(String[] args) {
        mobile obj = new mobile();
        obj.power();
        obj.useApp("instagram");
        laptop obj1 = new laptop();
        obj1.setPrice(456);
        obj1.setbrand("hp");
        System.out.println(obj1.getPrice());
        System.out.println(obj1.getbrand());
    }
}

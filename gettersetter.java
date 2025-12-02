// getter setter in java
// to access and modify private filedsof a class
// setter means to set the values
// and getter returns the value
class human{
    private int age=34;;
    private String name;
    public void setAge(int age){
        this.age = age;
    }
    // setter
    public int getAge(){
        return age;
    }
}
class  person{
     private String name;
        public void setName(String name){
            this.name = name;
        }
        public String getName(){
            return name;
        }
         private int id;
         public void setID(int id){
            this.id = id;
         }
         public int getID(){
            return id;
         }
          private String password;
           public void setPassword(String password)
           {

             this.password = password;
           }
            public String getPassword(){
                return password;
            }
}
 public class gettersetter {
    public static void main(String[] args) {
        human obj = new human();
        obj.setAge(45);
        System.out.println(obj.getAge());
        //  wap for id, name and password using getter setter
        person ob = new person();
         ob.setID(34555);
         ob.setName("stuti");
         ob.setPassword("67908");
         System.out.println(ob.getID());
         System.out.println(ob.getName());
         System.out.println(ob.getPassword());
    }
 }
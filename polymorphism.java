class Music{
    String  Songname;
    int songs;
    void Player (String name)
    {
        System.out.println(name);
    }
     void Player(String name, int songs)
     {
        System.out.println("Song name"+name+ "songs"+songs);
     }
     void Player(String singer, String name, int songs)
     {
     System.out.println("Singer name "+ singer+ "Song name "+name+"songs"+songs);
     }
    void camera()
    {};
}
// create a prog to explain compile time polymorphism
   

public class polymorphism  extends Music{
    public static void main(String[] args) {
        // /when obj can perform multiple functions with same name 
        // method overloading 
        void camera()
        {
        
        }
        @Override
       Music k = new polymorphism();

       polymorphism obj = new polymorphism();
         obj.Player("tum hi ho");
         obj.Player("arijit singh",5);
         obj.Player("arijit singh", "tum hi ho", 5);
    }
}

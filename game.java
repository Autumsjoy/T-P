public class game {
    public void play(){
        System.out.println("playing game");
    }
}
class football extends game{
    public static void main(String[] args) {
        game a = new game();
     
         game b = new cricket();
       
          game c = new chess ();
         
          game d  = new football();
         
 game[] arr = {a,b,c,d};
     for (int i=0; i<arr.length; i++)
     {
        arr[i].play();
     }
    }

}

class cricket extends game{
    @Override
    public void play(){
        System.out.println("playing cricket");
    }
}

class chess extends game{
    @Override
    public void play(){
        System.out.println("playing chess");
    }
}
public class Cricket {
    int run;
    String player;
    int w;
    Cricket(int run, String player, int w){
        this.run =run;
        this.player=player;
        this.w =w;
    }
     Cricket(Cricket another)
     {
        this.run = another.run;
        this.player =another.player;

     }
    // wap tp put values in the copy constructor using this keyword
    
    public static void main(String[] args) {
        
    }
}

public class order {
    String item;
     int quantity;
     String paymode;
     order(String item , int qn)
     {
       this("sfd", 23, "googlepay");
     } 
    //  You cant have const with same parameters
     order(String item)
     {
        this.item = item;
        this.quantity= 24;
        this.paymode= "cash";
     }
     order(String item, int qn, String paymode)
     {
      System.out.println("YES, i ahve done it");
     }
       void print(){
        System.out.println("The item is" +item+"and quantity"+quantity+"Paymode"+paymode);

     }
    
}
   class hello{
        public static void main(String args[])
        {
            order obj= new order ("pixxa");
            order obj2= new order ("burger", 22);
         print();

        }
     }
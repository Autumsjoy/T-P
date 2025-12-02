class movie {
    String title;
    int rating;
    String ReleaseYear;
    movie(String title)
    {
      this("YJHD", 8, "2013");
    }
     movie(String title, int rating)
     {
        this.title= title;
        this.rating = rating;

     }
     movie(String title, int rating, String ReleaseYear)
     {
        System.out.println("Yes , the movie has been inputted");

     }

     void print()
     {
        System.out.println("Title"+title+"rating"+rating+"ReleaseYear"+ReleaseYear);
     }

    public class Theatre{
        public static void main (String args[])
        {
          movie o1= new movie("YJHD");
          movie o2 = new movie("YJHD",8);
          movie.print();

        }
      }

}

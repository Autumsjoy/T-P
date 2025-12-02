package a;
public class ClassA {
    private int id;
        protected String name ="java";
        protected String course = "btech";
        public void setID(int id)
        {
            this.id = id;

        }
        public int getID()
        {
            return id;
        }
    public void methodA() {
        System.out.println("Method in ClassA from package a");
        System.out.println(name);
        System.out.println(course);
    }
}   
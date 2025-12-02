public class Employee {
    public void work() {
        System.out.println("To identify work given :");
    }

    public static void main(String[] args) {
        Employee e = new Employee();
        e.work();

        Manager m = new Manager();
        m.work(101, "Plan project", 5);

        Intern i = new Intern();
        i.work(201, "Assist development", 4);
    }
}
class Manager extends Employee {
    public void work(int empid, String task, int performance) {
        System.out.println("empid " + empid + " task " + task + " performance " + performance);
    }
}
class Intern extends Employee {
    public void work(int internid, String task, int performance) {
        System.out.println("internid " + internid + " task " + task + " performance " + performance);
    }
}
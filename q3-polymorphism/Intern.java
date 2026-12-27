// Name: Anastasia Akwaako Sakyi | Student ID: 22482932 | Question 3
public class Intern extends Employee {
    public Intern(String name, String staffId) {
        super(name, staffId, 1200);
    }

    @Override
    public String getRole() { return "Intern"; }
}

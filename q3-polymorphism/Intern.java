// Name: Nsiah Priscilla Owusuwaa | Student ID: 22450985 | Question 3
public class Intern extends Employee {
    public Intern(String name, String staffId) {
        super(name, staffId, 1200.0);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}

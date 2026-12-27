// Name: Anastasia Akwaako Sakyi | Student ID: 22482932 | Question 2
public class IntercityBus extends Vehicle {
    private String company;

    public IntercityBus(String reg, int capacity, double baseFare, String company) {
        super(reg, capacity, baseFare);
        this.company = company;
    }

    public String getCompany() { return company; }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Company: " + company;
    }
}

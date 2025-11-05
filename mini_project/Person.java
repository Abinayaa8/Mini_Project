package mini_project;

public class Person {
	private final String name;
    private double paid;    // total amount this person has paid
    private double share;   // computed equal share
    private double balance; // paid - share

    public Person(String name) {
        this.name = name;
        this.paid = 0.0;
        this.share = 0.0;
        this.balance = 0.0;
    }

    // Called when this person pays some amount
    public void addPayment(double amount) {
        this.paid += amount;
    }

    // Setters used by ExpenseManager when computing shares
    public void setShare(double share) { this.share = share; }
    public void computeBalance() { this.balance = this.paid - this.share; }

    // getters
    public String getName() { return name; }
    public double getPaid() { return paid; }
    public double getShare() { return share; }
    public double getBalance() { return balance; }
}

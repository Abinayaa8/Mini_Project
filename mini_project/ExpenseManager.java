package mini_project;

import java.util.ArrayList;
import java.util.List;

public class ExpenseManager {
	private final ArrayList<Person> persons = new ArrayList<>();

    // Add a person (ignore duplicates)
    public void addPerson(String name) {
        if (!personExists(name)) {
            persons.add(new Person(name));
        }
    }

    // Check if a person exists by name (case-insensitive)
    public boolean personExists(String name) {
        if (name == null) return false;
        for (Person p : persons) {
            if (p.getName().equalsIgnoreCase(name.trim())) return true;
        }
        return false;
    }

    // Called when someone pays an expense. Finds the person and increases their paid total.
    // If payer not found, optionally add them and then add payment (keeps UI forgiving).
    public void addExpense(String payerName, double amount) {
        if (payerName == null) return;
        String name = payerName.trim();
        Person payer = null;
        for (Person p : persons) {
            if (p.getName().equalsIgnoreCase(name)) {
                payer = p;
                break;
            }
        }
        if (payer == null) {
            // If payer not already present, add and use that person
            payer = new Person(name);
            persons.add(payer);
        }
        payer.addPayment(amount);
    }

    // Compute equal share and balances, then return a snapshot list of persons
    // This also mutates each Person's share and balance fields so the table can read them.
    public List<Person> calculateShares() {
        double total = 0.0;
        int n = 0;
        for (Person p : persons) {
            total += p.getPaid();
            n++;
        }
        double share = (n > 0) ? (total / n) : 0.0;

        // Update each person object
        for (Person p : persons) {
            p.setShare(share);
            p.computeBalance();
        }

        // Return a new List snapshot to avoid exposing internal list for modification
        return new ArrayList<>(persons);
    }

    // Optional helper: get a list of names (useful for populating dropdowns)
    public List<String> getPersonNames() {
        List<String> names = new ArrayList<>();
        for (Person p : persons) names.add(p.getName());
        return names;
    }
}

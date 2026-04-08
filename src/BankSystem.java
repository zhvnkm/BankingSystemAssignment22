import java.util.*;

public class BankSystem {

    LinkedList<BankAccount> accounts = new LinkedList<>();
    Stack<String> history = new Stack<>();
    Queue<String> billQueue = new LinkedList<>();
    Queue<BankAccount> requests = new LinkedList<>();

    public BankAccount find(String username) {
        for (BankAccount acc : accounts) {
            if (acc.username.equals(username)) return acc;
        }
        return null;
    }

    public void addAccount(BankAccount acc) {
        accounts.add(acc);
    }

    public void deposit(String username, double amount) {
        BankAccount acc = find(username);
        if (acc != null) {
            acc.balance += amount;
            history.push("Deposit " + amount + " to " + username);
            System.out.println("New balance: " + acc.balance);
        }
    }

    public void withdraw(String username, double amount) {
        BankAccount acc = find(username);
        if (acc != null && acc.balance >= amount) {
            acc.balance -= amount;
            history.push("Withdraw " + amount + " from " + username);
            System.out.println("New balance: " + acc.balance);
        } else {
            System.out.println("Not enough money");
        }
    }

    public void showLast() {
        if (!history.isEmpty())
            System.out.println("Last: " + history.peek());
    }

    public void undo() {
        if (!history.isEmpty())
            System.out.println("Undo: " + history.pop());
    }

    public void addBill(String bill) {
        billQueue.add(bill);
    }

    public void processBill() {
        System.out.println("Processing: " + billQueue.poll());
    }

    public void addRequest(BankAccount acc) {
        requests.add(acc);
    }

    public void processRequest() {
        BankAccount acc = requests.poll();
        if (acc != null) {
            accounts.add(acc);
            System.out.println("Approved: " + acc.username);
        }
    }
}

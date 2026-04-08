import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankSystem bank = new BankSystem();

        // стартовые аккаунты
        bank.addAccount(new BankAccount(1, "Ali", 150000));
        bank.addAccount(new BankAccount(2, "Sara", 220000));

        while (true) {
            System.out.println("\n1 Bank\n2 ATM\n3 Admin\n4 Exit");
            int choice = sc.nextInt();

            switch (choice) {

                case 1: // BANK
                    System.out.println("1 Deposit\n2 Withdraw\n3 Request Account");
                    int b = sc.nextInt();

                    if (b == 1) {
                        System.out.print("Username: ");
                        String u = sc.next();
                        System.out.print("Amount: ");
                        double a = sc.nextDouble();
                        bank.deposit(u, a);
                    }

                    if (b == 2) {
                        System.out.print("Username: ");
                        String u = sc.next();
                        System.out.print("Amount: ");
                        double a = sc.nextDouble();
                        bank.withdraw(u, a);
                    }

                    if (b == 3) {
                        System.out.print("New username: ");
                        String u = sc.next();
                        bank.addRequest(new BankAccount(0, u, 0));
                        System.out.println("Request submitted");
                    }
                    break;

                case 2: // ATM
                    System.out.print("Username: ");
                    String u = sc.next();
                    BankAccount acc = bank.find(u);

                    if (acc != null) {
                        System.out.println("Balance: " + acc.balance);
                    } else {
                        System.out.println("Not found");
                    }
                    break;

                case 3: // ADMIN
                    System.out.println("1 Process account\n2 Process bill");
                    int a = sc.nextInt();

                    if (a == 1) bank.processRequest();
                    if (a == 2) bank.processBill();
                    break;

                case 4:
                    return;
            }
        }
    }
}
public class Task6 {
    public static void main(String[] args) {

        BankAccount[] arr = new BankAccount[3];

        arr[0] = new BankAccount(1, "Ali", 150000);
        arr[1] = new BankAccount(2, "Sara", 220000);
        arr[2] = new BankAccount(3, "John", 100000);

        for (BankAccount acc : arr) {
            acc.display();
        }
    }
}

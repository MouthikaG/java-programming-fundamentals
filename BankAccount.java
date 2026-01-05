class BankAccount {
    int accNo;
    double balance;

    void show() {
        System.out.println(accNo + " Balance: " + balance);
    }

    public static void main(String[] args) {
        BankAccount b = new BankAccount();
        b.accNo = 123;
        b.balance = 5000;
        b.show();
    }
}

class SimpleBankingSystem {
    double balance = 1000;

    void deposit(double amt){balance+=amt;}
    void display(){System.out.println(balance);}

    public static void main(String[] args){
        SimpleBankingSystem b = new SimpleBankingSystem();
        b.deposit(500);
        b.display();
    }
}

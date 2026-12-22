class Account{
    private double balance;

    public void deposit(double amount){
        if (amount > 0){
            balance = balance + amount;
            System.out.println("Amount deposited : " + amount);
        }
        else{
            System.out.println("Invalid");
        }
    }

    public void withdraw(double amount){
        if (amount > 0 && amount <= balance){
            balance = balance - amount;
            System.out.println("Amount withdrawed : " + amount);
        }else{
            System.out.println("Invalid");
        }
    }

    public void displayBlance(){
        System.out.println("Current Balance : " + balance);
    }
    public static void main(String[] args) {
        Account account = new Account();
        account.deposit(5000);
        account.withdraw(2000);
        account.displayBlance();
    }
} 
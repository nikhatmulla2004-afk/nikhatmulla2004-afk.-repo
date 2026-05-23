 interface Bank {
    void deposit(int amount);
    void withdraw(int amount);
    int getBalance();
}
class HDFC implements Bank {
    private int balance;

    HDFC(int amount){
        this.balance = amount;
    }
    
    public void deposit(int amount){
        balance += amount;
    }
    
    public void withdraw(int amount){
        balance -= amount;
    }
    
    public int getBalance(){
        return balance;
    }
}

public class BankImp1 {
    public static void main(String[] args) {
        HDFC user1 = new HDFC(100);
        System.out.println("Initial Balance: " + user1.getBalance()); // 100
        
        user1.withdraw(40);
        System.out.println("After first withdrawal: " + user1.getBalance()); // 90
        
        user1.withdraw(10);
        System.out.println("After second withdrawal: " + user1.getBalance()); // 80
    }
}




 
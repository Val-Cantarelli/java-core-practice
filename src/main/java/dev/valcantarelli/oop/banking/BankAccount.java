package dev.valcantarelli.oop.banking;

public class BankAccount {
    private String owner;
    private double balance;

    public BankAccount(String owner, double balance){
        if(owner == null || owner.isBlank()){throw new IllegalArgumentException("Owner cannot be null or blank");}
        this.owner = owner;

        if(balance < 0.0){throw new IllegalArgumentException("Initial balance cannot be negative");}
        this.balance = balance;
    }

    public void deposit(double amount){
        if (amount <= 0.0){throw new IllegalArgumentException("The deposit need to be greater than 0.00");}
        this.balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0.0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero");
        }

        if (amount > this.balance) {
            throw new IllegalArgumentException("Insufficient funds");
        }

        this.balance -= amount;
    }
    public double getBalance(){
        return this.balance;
    }
    public String getOwner(){
        return this.owner;
    }
}

public class accounts{

    protected String name;
    protected String surName;
    protected String accountType;

    public accounts(String name, String surName, String accountType) {
        this.name = name;
        this.surName = surName;
        this.accountType = accountType;
    }

    public boolean deposit(double amount) {
        return accountData.deposit(name, surName, accountType, amount);
    }

    public boolean withdraw(double amount) {
        return accountData.withdraw(name, surName, accountType, amount);
    }

    public double getBalance() {
        return accountData.getBalance(name, surName, accountType);
    }
}
abstract class Account {
    protected double interestRate;
    protected double amount;
    
    public abstract double calculateInterest() throws InvalidAmountException;
    
    // Getters and Setters
    public double getInterestRate() {
        return interestRate;
    }
    
    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }
    
    public double getAmount() {
        return amount;
    }
    
    public void setAmount(double amount) throws InvalidAmountException {
        if (amount < 0) {
            throw new InvalidAmountException("Amount cannot be negative");
        }
        this.amount = amount;
    }
}
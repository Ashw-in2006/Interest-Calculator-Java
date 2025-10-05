class SBAccount extends Account {
    private String accountType; // "Normal" or "NRI"
    
    public SBAccount(double amount, String accountType) throws InvalidAmountException {
        setAmount(amount);
        this.accountType = accountType;
        setInterestRate();
    }
    
    private void setInterestRate() {
        if ("NRI".equalsIgnoreCase(accountType)) {
            this.interestRate = 6.0;
        } else {
            this.interestRate = 4.0;
        }
    }
    
    @Override
    public double calculateInterest() throws InvalidAmountException {
        if (amount < 0) {
            throw new InvalidAmountException("Amount cannot be negative");
        }
        return (amount * interestRate) / 100;
    }
    
    public String getAccountType() {
        return accountType;
    }
    
    public void setAccountType(String accountType) {
        this.accountType = accountType;
        setInterestRate();
    }
}
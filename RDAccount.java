class RDAccount extends Account {
    private int noOfMonths;
    private double monthlyAmount;
    
    public RDAccount(double monthlyAmount, int noOfMonths, int ageOfACHolder) throws InvalidAmountException {
        setMonthlyAmount(monthlyAmount);
        setNoOfMonths(noOfMonths);
        setInterestRate(ageOfACHolder);
    }
    
    private void setInterestRate(int ageOfACHolder) throws InvalidAmountException {
        boolean isSeniorCitizen = ageOfACHolder >= 60;
        
        switch (noOfMonths) {
            case 6:
                interestRate = isSeniorCitizen ? 8.00 : 7.50;
                break;
            case 9:
                interestRate = isSeniorCitizen ? 8.25 : 7.75;
                break;
            case 12:
                interestRate = isSeniorCitizen ? 8.50 : 8.00;
                break;
            case 15:
                interestRate = isSeniorCitizen ? 8.75 : 8.25;
                break;
            case 18:
                interestRate = isSeniorCitizen ? 9.00 : 8.50;
                break;
            case 21:
                interestRate = isSeniorCitizen ? 9.25 : 8.75;
                break;
            default:
                throw new InvalidAmountException("Invalid number of months for RD. Must be 6, 9, 12, 15, 18, or 21 months.");
        }
    }
    
    @Override
    public double calculateInterest() throws InvalidAmountException {
        if (monthlyAmount < 0 || noOfMonths < 0) {
            throw new InvalidAmountException("Values cannot be negative");
        }
        
        // For RD, interest is calculated on monthly deposits
        // Simple calculation: total amount * interest rate for the period
        double totalAmount = monthlyAmount * noOfMonths;
        return (totalAmount * interestRate) / 100;
    }
    
    // Getters and Setters
    public int getNoOfMonths() {
        return noOfMonths;
    }
    
    public void setNoOfMonths(int noOfMonths) throws InvalidAmountException {
        if (noOfMonths < 0) {
            throw new InvalidAmountException("Number of months cannot be negative");
        }
        this.noOfMonths = noOfMonths;
    }
    
    public double getMonthlyAmount() {
        return monthlyAmount;
    }
    
    public void setMonthlyAmount(double monthlyAmount) throws InvalidAmountException {
        if (monthlyAmount < 0) {
            throw new InvalidAmountException("Monthly amount cannot be negative");
        }
        this.monthlyAmount = monthlyAmount;
        this.amount = monthlyAmount * noOfMonths; // Total amount
    }
}
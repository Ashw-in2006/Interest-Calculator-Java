class FDAccount extends Account {
    private int noOfDays;
    private int ageOfACHolder;
    
    public FDAccount(double amount, int noOfDays, int ageOfACHolder) throws InvalidAmountException {
        setAmount(amount);
        setNoOfDays(noOfDays);
        setAgeOfACHolder(ageOfACHolder);
        setInterestRate();
    }
    
    private void setInterestRate() throws InvalidAmountException {
        boolean isSeniorCitizen = ageOfACHolder >= 60;
        boolean isAboveOneCrore = amount >= 10000000; // 1 crore = 10,000,000
        
        if (isAboveOneCrore) {
            // For amounts above 1 crore
            if (noOfDays >= 7 && noOfDays <= 14) {
                interestRate = 6.50;
            } else if (noOfDays >= 15 && noOfDays <= 29) {
                interestRate = 6.75;
            } else if (noOfDays >= 30 && noOfDays <= 45) {
                interestRate = 6.75;
            } else if (noOfDays >= 46 && noOfDays <= 60) {
                interestRate = 8.00;
            } else if (noOfDays >= 61 && noOfDays <= 184) {
                interestRate = 8.50;
            } else if (noOfDays >= 185 && noOfDays <= 365) {
                interestRate = 10.00;
            } else {
                throw new InvalidAmountException("Invalid number of days for FD. Must be between 7 and 365 days.");
            }
        } else {
            // For amounts below 1 crore
            if (noOfDays >= 7 && noOfDays <= 14) {
                interestRate = isSeniorCitizen ? 5.00 : 4.50;
            } else if (noOfDays >= 15 && noOfDays <= 29) {
                interestRate = isSeniorCitizen ? 5.25 : 4.75;
            } else if (noOfDays >= 30 && noOfDays <= 45) {
                interestRate = isSeniorCitizen ? 6.00 : 5.50;
            } else if (noOfDays >= 46 && noOfDays <= 60) {
                interestRate = isSeniorCitizen ? 7.50 : 7.00;
            } else if (noOfDays >= 61 && noOfDays <= 184) {
                interestRate = isSeniorCitizen ? 8.00 : 7.50;
            } else if (noOfDays >= 185 && noOfDays <= 365) {
                interestRate = isSeniorCitizen ? 8.50 : 8.00;
            } else {
                throw new InvalidAmountException("Invalid number of days for FD. Must be between 7 and 365 days.");
            }
        }
    }
    
    @Override
    public double calculateInterest() throws InvalidAmountException {
        if (amount < 0 || noOfDays < 0 || ageOfACHolder < 0) {
            throw new InvalidAmountException("Values cannot be negative");
        }
        return (amount * interestRate * noOfDays) / (365 * 100);
    }
    
    // Getters and Setters
    public int getNoOfDays() {
        return noOfDays;
    }
    
    public void setNoOfDays(int noOfDays) throws InvalidAmountException {
        if (noOfDays < 0) {
            throw new InvalidAmountException("Number of days cannot be negative");
        }
        this.noOfDays = noOfDays;
    }
    
    public int getAgeOfACHolder() {
        return ageOfACHolder;
    }
    
    public void setAgeOfACHolder(int ageOfACHolder) throws InvalidAmountException {
        if (ageOfACHolder < 0) {
            throw new InvalidAmountException("Age cannot be negative");
        }
        this.ageOfACHolder = ageOfACHolder;
    }
}
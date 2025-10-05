import java.util.Scanner;

public class InterestCalculatorMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;
        
        do {
            displayMenu();
            System.out.print("Enter your option (1..4): ");
            choice = scanner.nextInt();
            
            try {
                switch (choice) {
                    case 1:
                        calculateSBInterest(scanner);
                        break;
                    case 2:
                        calculateFDInterest(scanner);
                        break;
                    case 3:
                        calculateRDInterest(scanner);
                        break;
                    case 4:
                        System.out.println("Exiting... Thank you!");
                        break;
                    default:
                        System.out.println("Invalid option! Please choose between 1-4.");
                }
            } catch (InvalidAmountException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error: Invalid input. Please enter valid values.");
                scanner.nextLine(); // Clear the buffer
            }
            
            System.out.println();
        } while (choice != 4);
        
        scanner.close();
    }
    
    private static void displayMenu() {
        System.out.println("MAIN_MENU");
        System.out.println("---");
        System.out.println("1. Interest Calculator - SB");
        System.out.println("2. Interest Calculator - FD");
        System.out.println("3. Interest Calculator - RD");
        System.out.println("4. Exit");
    }
    
    private static void calculateSBInterest(Scanner scanner) throws InvalidAmountException {
        System.out.print("Enter the Average amount in your account: ");
        double amount = scanner.nextDouble();
        
        System.out.print("Enter account type (Normal/NRI): ");
        String accountType = scanner.next();
        
        SBAccount sbAccount = new SBAccount(amount, accountType);
        double interest = sbAccount.calculateInterest();
        
        System.out.printf("Interest gained: Rs. %.2f\n", interest);
    }
    
    private static void calculateFDInterest(Scanner scanner) throws InvalidAmountException {
        System.out.print("Enter the FD amount: ");
        double amount = scanner.nextDouble();
        
        System.out.print("Enter the number of days: ");
        int days = scanner.nextInt();
        
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        
        FDAccount fdAccount = new FDAccount(amount, days, age);
        double interest = fdAccount.calculateInterest();
        
        System.out.printf("Interest gained is: Rs. %.2f\n", interest);
    }
    
    private static void calculateRDInterest(Scanner scanner) throws InvalidAmountException {
        System.out.print("Enter the monthly amount: ");
        double monthlyAmount = scanner.nextDouble();
        
        System.out.print("Enter the number of months (6,9,12,15,18,21): ");
        int months = scanner.nextInt();
        
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        
        RDAccount rdAccount = new RDAccount(monthlyAmount, months, age);
        double interest = rdAccount.calculateInterest();
        
        System.out.printf("Interest gained is: Rs. %.2f\n", interest);
    }
}
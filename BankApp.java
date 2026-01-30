import com.bank.finance.InterestRate; 
class SavingsAccount implements InterestRate { 
    public double calculateInterest(double amount) { 
        return amount * 0.04; 
    } 
} 
class LoanAccount implements InterestRate { 
    public double calculateInterest(double amount) { 
        return amount * 0.10; 
    } 
} 
public class BankApp { 
    public static void main(String[] args) { 
        SavingsAccount sa = new SavingsAccount(); 
        LoanAccount la = new LoanAccount(); 
        System.out.println("Savings Interest: " + sa.calculateInterest(10000)); 
        System.out.println("Loan Interest: " + la.calculateInterest(10000)); 
        } 
} 
Class InsufficientFundsException extends Exception { 
    Public InsufficientFundsException(String msg) { 
        Super(msg); 
    } 
} 
Class NegativeAmountException extends Exception { 
    Public NegativeAmountException(String msg) { 
        Super(msg); 
    } 
} 
Public class Checkout { 
    Public static void main(String[] args) { 
        Double balance = 5000; 
        Double cartAmount = 6000; 
        Try { 
            If (cartAmount < 0) Throw new NegativeAmountException(“Amount cannot be negative”); 
            If (cartAmount > balance) 
                Throw new InsufficientFundsException(“Insufficient balance”); 
            System.out.println(“Payment Successful”); 
        } 
        Catch (Exception e) { 
            System.out.println(“Error: “ + e.getMessage()); 
        } 
        Finally { 
            System.out.println(“Database connection closed”); 
        } 
    } 
} 
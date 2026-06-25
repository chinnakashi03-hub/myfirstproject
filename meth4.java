public class meth4 {
    // 1. Method Definition: With arguments (double price, double taxRate) and return type (double)
    public static double calculateTotal(double price, double taxRate) {
        double taxAmount = price * taxRate;
        double finalPrice = price + taxAmount;
        
        return finalPrice; // Sends the result back to the caller
    }

    public static void main(String[] args) {
        double itemPrice = 100.0;
        double currentTax = 0.05; // 5% tax

        // 2. Method Call: Passing actual variables as arguments
        double totalToPay = calculateTotal(itemPrice, currentTax);

        // 3. Using the returned value
        System.out.println("The total price is: $" + totalToPay);
    }
}

    


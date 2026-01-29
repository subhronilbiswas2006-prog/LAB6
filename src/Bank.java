class Bank {
    String bankName = "State Bank";   // non-static member
    static double rate = 5.0;         // static member

    // Static nested class
    static class InterestCalculator {
        static void calculateInterest(double p, int t) {
            double si = (p * rate * t) / 100;
            System.out.println("Simple Interest: " + si);

            // bankName cannot be accessed directly (non-static)
            // System.out.println(bankName);  // ❌ ERROR
        }
    }

    public static void main(String[] args) {
        InterestCalculator.calculateInterest(1000, 2);
    }
}

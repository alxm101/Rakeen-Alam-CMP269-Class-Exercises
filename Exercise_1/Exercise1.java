import java.util.ArrayList;

public class Exercise1 {

    // Payable
    interface Payable {
        void processPayment(double amount);
        String getPaymentStatus();
    }

    // PaymentMethod implements Payable
    static abstract class PaymentMethod implements Payable {

        protected String accountHolder;
        protected double balance;

        public static int totalTransactions = 0;

        protected String paymentStatus;

        public PaymentMethod(String accountHolder, double balance) {
            this.accountHolder = accountHolder;
            this.balance = balance;
            this.paymentStatus = "NOT PROCESSED";
        }

        public abstract void validateAccount();

        @Override
        public String getPaymentStatus() {
            return paymentStatus;
        }
    }

    // CreditCard extends PaymentMethod
    static class CreditCard extends PaymentMethod {

        private double creditLimit;

        public CreditCard(String accountHolder, double balance, double creditLimit) {
            super(accountHolder, balance); // must be first line
            this.creditLimit = creditLimit;
            validateAccount();
        }

        @Override
        public void validateAccount() {
            if (accountHolder == null || accountHolder.trim().isEmpty()) {
                throw new IllegalArgumentException("CreditCard account holder name cannot be empty.");
            }
            if (creditLimit < 0) {
                throw new IllegalArgumentException("CreditCard credit limit cannot be negative.");
            }
        }

        @Override
        public void processPayment(double amount) {
            System.out.println("\n[CreditCard] Processing payment of $" + amount + " for " + accountHolder);

            if (amount <= 0) {
                throw new IllegalArgumentException("Payment amount must be greater than 0.");
            }

            double availableFunds = balance + creditLimit;
            System.out.println("[CreditCard] Available funds (balance + limit): $" + availableFunds);

            if (amount > availableFunds) {
                System.out.println("Transaction Declined.");
                paymentStatus = "DECLINED";
            } else {
                balance = balance - amount;
                PaymentMethod.totalTransactions++;

                System.out.println("Transaction Approved.");
                System.out.println("[CreditCard] New balance: $" + balance);
                paymentStatus = "APPROVED";
            }
        }
    }

    // 4) MealPlan extends PaymentMethod
    static class MealPlan extends PaymentMethod {

        public MealPlan(String accountHolder, double balance) {
            super(accountHolder, balance);
            validateAccount();
        }

        @Override
        public void validateAccount() {
            if (accountHolder == null || accountHolder.trim().isEmpty()) {
                throw new IllegalArgumentException("MealPlan account holder name cannot be empty.");
            }
            if (balance < 0) {
                throw new IllegalArgumentException("Meal plan balances cannot be negative.");
            }
        }

        @Override
        public void processPayment(double amount) {
            System.out.println("\n[MealPlan] Processing payment of $" + amount + " for " + accountHolder);

            if (amount <= 0) {
                throw new IllegalArgumentException("Payment amount must be greater than 0.");
            }

            if (amount > balance) {
                System.out.println("Transaction Declined. Not enough meal plan balance.");
                paymentStatus = "DECLINED";
            } else {
                balance = balance - amount;
                PaymentMethod.totalTransactions++;

                System.out.println("Transaction Approved.");
                System.out.println("[MealPlan] New balance: $" + balance);
                paymentStatus = "APPROVED";
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Lehman Campus Payment System (Exercise 1 - Single File) ===");

        ArrayList<Payable> paymentQueue = new ArrayList<Payable>();

        Payable cc = new CreditCard("Jordan Student", 100.0, 200.0);
        Payable mp = new MealPlan("Casey Student", 75.0);

        paymentQueue.add(cc);
        paymentQueue.add(mp);

        System.out.println("\n--- Processing paymentQueue ---");
        for (Payable p : paymentQueue) {
            p.processPayment(50.0);
            System.out.println("Status after payment: " + p.getPaymentStatus());
            System.out.println("------------------------------");
        }

        System.out.println("\nFinal totalTransactions (using class name): " + PaymentMethod.totalTransactions);
    }
}

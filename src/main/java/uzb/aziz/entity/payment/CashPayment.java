package uzb.aziz.entity.payment;

import uzb.aziz.entity.interfaces.PaymentMethod;

import java.util.Locale;

public class CashPayment implements PaymentMethod {
    private String currency;
    private double amount;   // cash handed over

    public CashPayment(String currency, double amount) {
        this.currency = currency;
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    /** Returns a receipt line, or throws if the cash does not cover the amount due. */
    @Override
    public String pay(double amountDue) {
        if (amount < amountDue) {
            throw new IllegalArgumentException(String.format(Locale.US,
                    "Not enough cash: %.2f given, %.2f due.", amount, amountDue));
        }
        return String.format(Locale.US, "Paid %.2f %s in cash. Change: %.2f",
                amountDue, currency, amount - amountDue);
    }

}
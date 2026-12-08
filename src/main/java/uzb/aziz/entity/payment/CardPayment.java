package uzb.aziz.entity.payment;

import uzb.aziz.entity.interfaces.PaymentMethod;

import java.util.Locale;

public class CardPayment implements PaymentMethod {
    private long cardNumber;
    private int pinCode;

    public CardPayment(long cardNumber, int pinCode) {
        this.cardNumber = cardNumber;
        this.pinCode = pinCode;
    }

    public long getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(long cardNumber) {
        this.cardNumber = cardNumber;
    }

    public int getPinCode() {
        return pinCode;
    }

    public void setPinCode(int pinCode) {
        this.pinCode = pinCode;
    }

    /** Returns a receipt line, or throws if the card details are invalid. */
    @Override
    public String pay(double amount) {
        String number = String.valueOf(cardNumber);
        if (number.length() != 16) {
            throw new IllegalArgumentException("Card number must have 16 digits.");
        }
        if (pinCode < 0 || pinCode > 9999) {
            throw new IllegalArgumentException("PIN must be 4 digits.");
        }
        return String.format(Locale.US, "Paid %.2f by card ending %s.", amount, number.substring(12));
    }

}

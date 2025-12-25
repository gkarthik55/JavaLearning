package com.java.ch01basics.enums;

/**
 * Interview-focused enum example using the Payment Processing domain:
 * shows enum fields, constructors, getters, values(), and safe selection.
 */
public class PaymentMethodEnumDemo {

    enum PaymentMethod {
        CASH("Payment made through Cash."),
        DEBIT_CARD("Payment made through Debit Card."),
        UPI("Payment made through UPI.");

        private final String description;

        PaymentMethod(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    public static void main(String[] args) {
        System.out.println("Available payment methods:");
        for (PaymentMethod method : PaymentMethod.values()) {
            System.out.println(method + " - " + method.getDescription());
        }

        System.out.println();
        processSelection(1); // CASH
        processSelection(2); // UPI
        processSelection(9); // invalid option
    }

    private static void processSelection(int mode) {
        PaymentMethod selected;
        switch (mode) {
            case 1:
                selected = PaymentMethod.CASH;
                break;
            case 2:
                selected = PaymentMethod.UPI;
                break;
            case 3:
                selected = PaymentMethod.DEBIT_CARD;
                break;
            default:
                selected = null;
                break;
        }

        // '==' is null-safe for enums (calling selected.equals(...) would throw NPE if selected is null).
        if (selected == PaymentMethod.CASH) {
            System.out.println("Selected CASH: " + selected.getDescription());
        } else if (selected == PaymentMethod.UPI) {
            System.out.println("Selected UPI: " + selected.getDescription());
        } else if (selected == PaymentMethod.DEBIT_CARD) {
            System.out.println("Selected DEBIT_CARD: " + selected.getDescription());
        } else {
            System.out.println("Invalid payment mode (" + mode + "). Payment not completed.");
        }
    }
}

package com.java.ch01basics.controlflow;

/**
 * Demonstrates classic switch with break, fall-through case grouping,
 * and null-safety when switching on a String using the Order Management domain.
 */
public class SwitchCaseExample {

    public static void main(String[] args) {
        describeOrderStage(2); // CONFIRMED -> Active
        describeOrderStage(5); // DELIVERED -> Closed
        describeOrderStage(9); // Invalid code -> avoids NullPointerException on String switch
    }

    private static void describeOrderStage(int stageCode) {
        String stageName;

        switch (stageCode) {
            case 1:
                stageName = "CREATED";
                break;
            case 2:
                stageName = "CONFIRMED";
                break;
            case 3:
                stageName = "PACKED";
                break;
            case 4:
                stageName = "SHIPPED";
                break;
            case 5:
                stageName = "DELIVERED";
                break;
            case 6:
                stageName = "CANCELLED";
                break;
            case 7:
                stageName = "REFUNDED";
                break;
            default:
                stageName = null;
                break;
        }

        // Switching on a null String throws NullPointerException at runtime.
        if (stageName == null) {
            System.out.println("Stage " + stageCode + ": Invalid order stage code (expected 1-7).");
            return;
        }

        String category;
        // Intentional fall-through groups multiple cases sharing one result.
        switch (stageName) {
            case "CREATED":
            case "CONFIRMED":
            case "PACKED":
            case "SHIPPED":
                category = "Active";
                break;
            case "DELIVERED":
            case "CANCELLED":
            case "REFUNDED":
                category = "Closed";
                break;
            default:
                category = "Unknown";
                break;
        }

        System.out.println("Stage " + stageCode + " -> " + stageName + " (" + category + ")");
    }
}

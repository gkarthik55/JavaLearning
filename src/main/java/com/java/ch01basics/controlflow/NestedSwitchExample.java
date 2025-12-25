package com.java.ch01basics.controlflow;

/**
 * Demonstrates nested switch statements using Support Ticket routing.
 *
 * Interview pitfall (when reading input with Scanner):
 * Calling nextInt() leaves the trailing newline in the buffer, so a following nextLine()
 * returns an empty string. Prefer Integer.parseInt(scanner.nextLine()) or consume the newline.
 */
public class NestedSwitchExample {

    public static void main(String[] args) {
        routeTicket(1, "EMAIL");
        routeTicket(2, "PHONE");
        routeTicket(2, "CHAT");
        routeTicket(2, "PORTAL");
        routeTicket(3, "EMAIL");
    }

    private static void routeTicket(int severityLevel, String channel) {
        switch (severityLevel) {
            case 1:
                System.out.println("Severity 1 (Critical): Route immediately to On-Call Escalation Team");
                break;
            case 2:
                if (channel == null) {
                    System.out.println("Severity 2: Channel is required");
                    break;
                }
                switch (channel) {
                    case "PHONE":
                    case "CHAT":
                        System.out.println("Severity 2 (" + channel + "): Route to Priority Support Queue");
                        break;
                    case "EMAIL":
                        System.out.println("Severity 2 (EMAIL): Route to Tier-2 Support Queue");
                        break;
                    default:
                        System.out.println("Severity 2 (" + channel + "): Route to General Support Queue");
                        break;
                }
                break;
            default:
                System.out.println("Severity " + severityLevel + ": Route to Standard Support Queue");
                break;
        }
    }
}

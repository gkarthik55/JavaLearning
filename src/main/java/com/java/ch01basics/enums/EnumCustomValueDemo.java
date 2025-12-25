package com.java.ch01basics.enums;

/**
 * Demonstrates assigning custom immutable values to enum constants via a private constructor
 * using the Support Ticket Management domain.
 */
public class EnumCustomValueDemo {

    enum TicketPriority {
        LOW("48h SLA"),
        MEDIUM("24h SLA"),
        HIGH("4h SLA"),
        CRITICAL("1h SLA");

        // Keep enum fields final because enum constants are shared singleton instances.
        private final String slaTarget;

        // Enum constructors are implicitly private and cannot be public or protected.
        private TicketPriority(String slaTarget) {
            this.slaTarget = slaTarget;
        }

        public String getSlaTarget() {
            return slaTarget;
        }
    }

    public static void main(String[] args) {
        TicketPriority[] priorities = TicketPriority.values();

        for (TicketPriority priority : priorities) {
            System.out.println("priority: " + priority.name() + ", SLA: " + priority.getSlaTarget());
        }
    }
}

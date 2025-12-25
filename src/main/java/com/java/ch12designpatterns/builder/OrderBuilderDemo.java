package com.java.ch12designpatterns.builder;

/**
 * Demonstrates the Builder pattern using Order Management:
 * required fields go in the builder constructor, optional fields use fluent methods,
 * and build() validates and creates an immutable Order.
 *
 * Interview rules:
 * - Use a builder when a class has several optional fields; it avoids telescoping constructors
 *   (new Order(id, customer, null, false, true)) whose argument order is easy to get wrong.
 * - The Order constructor is private and its fields are final, so a built order is never half-initialized
 *   and cannot change afterwards.
 * - Validate in build(), the single point where an object becomes visible to callers.
 */
public class OrderBuilderDemo {

    static final class Order {
        // Required.
        private final String orderId;
        private final String customerId;
        // Optional.
        private final String couponCode;
        private final boolean giftWrap;
        private final boolean expressDelivery;

        private Order(Builder builder) {
            this.orderId = builder.orderId;
            this.customerId = builder.customerId;
            this.couponCode = builder.couponCode;
            this.giftWrap = builder.giftWrap;
            this.expressDelivery = builder.expressDelivery;
        }

        @Override
        public String toString() {
            return "Order{orderId='" + orderId + "', customerId='" + customerId
                    + "', couponCode=" + couponCode
                    + ", giftWrap=" + giftWrap
                    + ", expressDelivery=" + expressDelivery + "}";
        }

        static final class Builder {
            private final String orderId;
            private final String customerId;
            private String couponCode;
            private boolean giftWrap;
            private boolean expressDelivery;

            Builder(String orderId, String customerId) {
                this.orderId = orderId;
                this.customerId = customerId;
            }

            Builder withCouponCode(String couponCode) {
                this.couponCode = couponCode;
                return this;
            }

            Builder withGiftWrap(boolean giftWrap) {
                this.giftWrap = giftWrap;
                return this;
            }

            Builder withExpressDelivery(boolean expressDelivery) {
                this.expressDelivery = expressDelivery;
                return this;
            }

            Order build() {
                if (orderId == null || orderId.trim().isEmpty()) {
                    throw new IllegalStateException("Order ID is required");
                }
                if (customerId == null || customerId.trim().isEmpty()) {
                    throw new IllegalStateException("Customer ID is required");
                }
                return new Order(this);
            }
        }
    }

    public static void main(String[] args) {
        Order order = new Order.Builder("ORD-101", "C101")
                .withCouponCode("WELCOME10")
                .withExpressDelivery(true)
                .build();
        System.out.println(order);

        try {
            new Order.Builder("ORD-102", " ").build();
        } catch (IllegalStateException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }
}

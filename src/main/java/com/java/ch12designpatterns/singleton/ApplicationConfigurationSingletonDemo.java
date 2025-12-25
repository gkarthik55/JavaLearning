package com.java.ch12designpatterns.singleton;

/**
 * Demonstrates the Singleton pattern with ApplicationConfiguration:
 * lazy, thread-safe creation using the initialization-on-demand holder idiom.
 *
 * Interview rules:
 * - Singleton = one instance per class loader, with a global access point and a private constructor.
 * - The holder class is loaded only on the first getInstance() call, and the JVM guarantees that class
 *   initialization is thread-safe. No synchronized or double-checked locking is needed.
 * - A single-element enum is the simplest way to protect against reflection and serialization attacks.
 * - Use carefully: a singleton is global state, which makes tests harder and couples callers to it.
 *   In Spring-style applications prefer a container-managed single bean injected into its users.
 */
public class ApplicationConfigurationSingletonDemo {

    static final class ApplicationConfiguration {

        private final String environment;

        private ApplicationConfiguration() {
            System.out.println("Loading configuration (runs only once)");
            this.environment = "PRODUCTION";
        }

        private static final class Holder {
            private static final ApplicationConfiguration INSTANCE = new ApplicationConfiguration();
        }

        static ApplicationConfiguration getInstance() {
            return Holder.INSTANCE;
        }

        String getEnvironment() {
            return environment;
        }
    }

    public static void main(String[] args) {
        System.out.println("Before first getInstance()");

        ApplicationConfiguration first = ApplicationConfiguration.getInstance();
        ApplicationConfiguration second = ApplicationConfiguration.getInstance();

        System.out.println("Environment: " + first.getEnvironment());
        System.out.println("Same instance: " + (first == second));
    }
}

package com.java.ch01basics.controlflow;

/**
 * Demonstrates key interview subtleties of the Java for loop:
 * optional clauses, multiple init variables, redeclaration rules, and loop scope.
 */
public class ForLoopTrickyCases {

    public static void main(String[] args) {
        // 1. All three clauses in for(init; condition; update) are optional.
        //    for(;;) behaves like while(true) unless exited with break/return.
        int attempts = 0;
        for (;;) {
            attempts++;
            System.out.println("Retry loop iteration: " + attempts);
            if (attempts == 3) {
                break;
            }
        }

        // 2. Multiple variables of the SAME type can be initialized with commas.
        int x = 2;
        for (int y = 0, z = 4; x < 6 && y < 6; x++, y++) {
            System.out.println("y=" + y + ", z=" + z + ", x=" + x);
        }
        System.out.println("x after loop: " + x);

        // 3. Cannot redeclare an already declared local variable inside the for init block,
        //    and cannot mix different types in one init declaration.
        int count = 0;
        // for (long count = 0; count < 3; count++) {} // compile error: duplicate local variable 'count'
        // for (int a = 0, long b = 0; a < 3; a++) {}  // compile error: mixed types not allowed
        for (long idx = 1; count < 3; count++, idx++) {
            System.out.println("count=" + count + ", idx=" + idx);
        }

        // 4. Variables declared in the init block are scoped strictly to that loop.
        for (int i = 0; i < 3; i++) {
            System.out.println("Loop scope i=" + i);
        }
        // System.out.println(i); // compile error: cannot resolve symbol 'i'
    }
}

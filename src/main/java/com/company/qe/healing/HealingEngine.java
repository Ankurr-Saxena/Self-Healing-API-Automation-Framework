
package com.company.qe.healing;
public class HealingEngine {
    public String heal(String expected, String actual) {
        if (!expected.equals(actual)) {
            return actual;
        }
        return expected;
    }
}

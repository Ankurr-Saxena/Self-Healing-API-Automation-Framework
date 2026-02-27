
package com.company.qe.validation;
import com.company.qe.healing.HealingEngine;

public class ResponseValidator {
    private final HealingEngine engine = new HealingEngine();
    public void validate(String expected, String actual) {
        String healed = engine.heal(expected, actual);
        if (!healed.equals(actual)) {
            throw new AssertionError("Validation failed");
        }
    }
}

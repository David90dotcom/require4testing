package de.example.require4testing.model;

public enum ExecutionResult {
    NOT_RUN("Not Run"),
    PASS("Pass"),
    FAIL("Fail");

    private final String label;

    ExecutionResult(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
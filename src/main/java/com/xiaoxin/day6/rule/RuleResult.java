package com.xiaoxin.day6.rule;

public record RuleResult(boolean passed, String reason) {
    public static RuleResult ok() { return new RuleResult(true, "通过"); }
    public static RuleResult fail(String reason) { return new RuleResult(false, reason); }
}
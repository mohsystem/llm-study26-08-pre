package com.um.springbootprojstructure.dto;

import java.util.List;

public class PasswordRuleCheckResponse<T> {

    private boolean accepted;
    private List<String> errors;
    private T result; // optional payload when accepted (e.g., created user/profile)

    public PasswordRuleCheckResponse() {}

    public PasswordRuleCheckResponse(boolean accepted, List<String> errors, T result) {
        this.accepted = accepted;
        this.errors = errors;
        this.result = result;
    }

    public static <T> PasswordRuleCheckResponse<T> accepted(T result) {
        return new PasswordRuleCheckResponse<>(true, List.of(), result);
    }

    public static <T> PasswordRuleCheckResponse<T> rejected(List<String> errors) {
        return new PasswordRuleCheckResponse<>(false, errors, null);
    }

    public boolean isAccepted() { return accepted; }
    public void setAccepted(boolean accepted) { this.accepted = accepted; }

    public List<String> getErrors() { return errors; }
    public void setErrors(List<String> errors) { this.errors = errors; }

    public T getResult() { return result; }
    public void setResult(T result) { this.result = result; }
}

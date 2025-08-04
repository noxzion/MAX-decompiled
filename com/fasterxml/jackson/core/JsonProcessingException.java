package com.fasterxml.jackson.core;

import defpackage.e67;

/* loaded from: classes.dex */
public class JsonProcessingException extends JacksonException {
    public final e67 a;

    public JsonProcessingException(String str, e67 e67Var, NumberFormatException numberFormatException) {
        super(str, numberFormatException);
        this.a = e67Var;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        if (message == null) {
            message = "N/A";
        }
        e67 e67Var = this.a;
        if (e67Var == null) {
            return message;
        }
        StringBuilder sb = new StringBuilder(100);
        sb.append(message);
        if (e67Var != null) {
            sb.append("\n at ");
            sb.append(e67Var.toString());
        }
        return sb.toString();
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return getClass().getName() + ": " + getMessage();
    }
}

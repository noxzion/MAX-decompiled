package ru.ok.android.api.json;

import defpackage.ct0;

/* loaded from: classes2.dex */
public final class JsonStateException extends IllegalStateException {
    public static JsonStateException a(int i) {
        return new JsonStateException("Expected " + ct0.M(93) + " was " + ct0.M(i));
    }

    public static JsonStateException b(int i) {
        return new JsonStateException("Expected " + ct0.M(125) + " was " + ct0.M(i));
    }

    public static JsonStateException c(int i) {
        return new JsonStateException("Expected " + ct0.M(39) + " was " + ct0.M(i));
    }

    public static JsonStateException d(int i) {
        return new JsonStateException("Expected value was ".concat(ct0.M(i)));
    }
}

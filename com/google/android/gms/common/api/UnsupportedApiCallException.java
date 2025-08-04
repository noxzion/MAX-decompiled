package com.google.android.gms.common.api;

import defpackage.ib5;

/* loaded from: classes.dex */
public final class UnsupportedApiCallException extends UnsupportedOperationException {
    public final ib5 a;

    public UnsupportedApiCallException(ib5 ib5Var) {
        this.a = ib5Var;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return "Missing ".concat(String.valueOf(this.a));
    }
}

package com.google.android.exoplayer2.upstream;

import defpackage.xz3;

/* loaded from: classes.dex */
public final class HttpDataSource$InvalidContentTypeException extends HttpDataSource$HttpDataSourceException {
    /* JADX WARN: Illegal instructions before constructor call */
    public HttpDataSource$InvalidContentTypeException(String str, xz3 xz3Var) {
        String strValueOf = String.valueOf(str);
        super(strValueOf.length() != 0 ? "Invalid content type: ".concat(strValueOf) : new String("Invalid content type: "), xz3Var, 2003);
    }
}

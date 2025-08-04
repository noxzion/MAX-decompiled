package com.google.android.exoplayer2.upstream;

import defpackage.m4b;
import defpackage.xz3;
import java.util.Map;

/* loaded from: classes.dex */
public final class HttpDataSource$InvalidResponseCodeException extends HttpDataSource$HttpDataSourceException {
    public final int c;
    public final Map o;

    public HttpDataSource$InvalidResponseCodeException(int i, String str, DataSourceException dataSourceException, Map map, xz3 xz3Var) {
        super(m4b.h(26, i, "Response code: "), dataSourceException, xz3Var, 2004);
        this.c = i;
        this.o = map;
    }
}

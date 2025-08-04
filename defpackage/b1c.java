package defpackage;

import java.io.Closeable;

/* loaded from: classes.dex */
public final class b1c implements Closeable {
    public final at0 a;
    public final zs0 b;
    public final /* synthetic */ pd c;

    public b1c(pd pdVar, v0c v0cVar, u0c u0cVar) {
        this.c = pdVar;
        this.a = v0cVar;
        this.b = u0cVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.c.a(true, true, null);
    }
}

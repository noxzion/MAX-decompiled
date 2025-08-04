package defpackage;

import java.io.Closeable;

/* loaded from: classes.dex */
public final class xf implements Closeable {
    public final int a;
    public final e13 b;

    public xf(int i, t54 t54Var) {
        this.a = i;
        this.b = t54Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.b.close();
    }
}

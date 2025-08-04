package defpackage;

import java.io.Closeable;

/* loaded from: classes.dex */
public final class ukc implements dc7, Closeable {
    public final String a;
    public final tkc b;
    public boolean c;

    public ukc(String str, tkc tkcVar) {
        this.a = str;
        this.b = tkcVar;
    }

    public final void a(mm mmVar, pc7 pc7Var) {
        if (!(!this.c)) {
            throw new IllegalStateException("Already attached to lifecycleOwner".toString());
        }
        this.c = true;
        pc7Var.a(this);
        mmVar.f(this.a, this.b.e);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // defpackage.dc7
    public final void m(nc7 nc7Var, nb7 nb7Var) {
        if (nb7Var == nb7.ON_DESTROY) {
            this.c = false;
            nc7Var.R().f(this);
        }
    }
}

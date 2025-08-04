package defpackage;

import java.io.File;

/* loaded from: classes2.dex */
public abstract class oy {
    public final o10 a;
    public volatile boolean b;

    public oy(o10 o10Var) {
        this.a = o10Var;
    }

    public abstract void a();

    public final void b(vw vwVar, Throwable th) {
        if (vwVar != null) {
            vwVar.onError(th);
        }
        this.b = true;
    }

    public void c(vw vwVar, File file) {
        if (this.b) {
            return;
        }
        vwVar.c(file);
        vwVar.b();
    }

    public ms9 d() {
        String str = this.a.r;
        if (lp.o(str)) {
            return ms9.m(new File(str));
        }
        return null;
    }
}

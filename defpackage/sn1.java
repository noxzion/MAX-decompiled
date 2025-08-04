package defpackage;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class sn1 {
    public Object a;
    public vn1 b;
    public lbc c;
    public boolean d;

    public final void a(Runnable runnable, Executor executor) {
        lbc lbcVar = this.c;
        if (lbcVar != null) {
            lbcVar.c(runnable, executor);
        }
    }

    public final boolean b(Object obj) {
        this.d = true;
        vn1 vn1Var = this.b;
        boolean z = vn1Var != null && vn1Var.b.i(obj);
        if (z) {
            this.a = null;
            this.b = null;
            this.c = null;
        }
        return z;
    }

    public final void c() {
        this.d = true;
        vn1 vn1Var = this.b;
        if (vn1Var == null || !vn1Var.b.cancel(true)) {
            return;
        }
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public final boolean d(Throwable th) {
        this.d = true;
        vn1 vn1Var = this.b;
        boolean z = vn1Var != null && vn1Var.b.j(th);
        if (z) {
            this.a = null;
            this.b = null;
            this.c = null;
        }
        return z;
    }

    public final void finalize() {
        lbc lbcVar;
        vn1 vn1Var = this.b;
        if (vn1Var != null) {
            un1 un1Var = vn1Var.b;
            if (!un1Var.isDone()) {
                un1Var.j(new s0("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, 3));
            }
        }
        if (this.d || (lbcVar = this.c) == null) {
            return;
        }
        lbcVar.i(null);
    }
}

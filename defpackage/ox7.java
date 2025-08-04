package defpackage;

import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class ox7 extends ax7 implements q3e {
    public final Callable a;

    public ox7(Callable callable) {
        this.a = callable;
    }

    @Override // defpackage.ax7
    public final void g(wx7 wx7Var) {
        a7 a7Var = new a7(1, z3d.h);
        wx7Var.d(a7Var);
        if (a7Var.h()) {
            return;
        }
        try {
            Object objCall = this.a.call();
            if (a7Var.h()) {
                return;
            }
            if (objCall == null) {
                wx7Var.b();
            } else {
                wx7Var.a(objCall);
            }
        } catch (Throwable th) {
            ek8.a0(th);
            if (a7Var.h()) {
                xs7.F(th);
            } else {
                wx7Var.onError(th);
            }
        }
    }

    @Override // defpackage.q3e
    public final Object get() {
        return this.a.call();
    }
}

package defpackage;

import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class du9 extends ms9 implements q3e {
    public final Callable a;

    public du9(m5 m5Var) {
        this.a = m5Var;
    }

    @Override // defpackage.q3e
    public final Object get() throws Exception {
        Object objCall = this.a.call();
        if (objCall == null) {
            throw i15.b("The Callable returned a null value.");
        }
        h15 h15Var = i15.a;
        return objCall;
    }

    @Override // defpackage.ms9
    public final void q(bw9 bw9Var) {
        cd4 cd4Var = new cd4(bw9Var);
        bw9Var.d(cd4Var);
        if (cd4Var.h()) {
            return;
        }
        try {
            Object objCall = this.a.call();
            if (objCall == null) {
                throw i15.b("Callable returned a null value.");
            }
            h15 h15Var = i15.a;
            cd4Var.e(objCall);
        } catch (Throwable th) {
            ek8.a0(th);
            if (cd4Var.h()) {
                xs7.F(th);
            } else {
                bw9Var.onError(th);
            }
        }
    }
}

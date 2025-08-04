package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class ey extends AtomicReference {
    public final boolean a(Throwable th) {
        if (i15.a(this, th)) {
            return true;
        }
        xs7.F(th);
        return false;
    }

    public final void b() {
        Throwable thD = i15.d(this);
        if (thD == null || thD == i15.a) {
            return;
        }
        xs7.F(thD);
    }

    public final void c(g73 g73Var) {
        Throwable thD = i15.d(this);
        if (thD == null) {
            g73Var.b();
        } else if (thD != i15.a) {
            g73Var.onError(thD);
        }
    }

    public final void d(bw9 bw9Var) {
        Throwable thD = i15.d(this);
        if (thD == null) {
            bw9Var.b();
        } else if (thD != i15.a) {
            bw9Var.onError(thD);
        }
    }

    public final void e(b1e b1eVar) {
        Throwable thD = i15.d(this);
        if (thD == null) {
            b1eVar.b();
        } else if (thD != i15.a) {
            b1eVar.onError(thD);
        }
    }
}

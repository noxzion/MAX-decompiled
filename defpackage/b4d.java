package defpackage;

/* loaded from: classes.dex */
public final class b4d extends l1 {
    public final boolean j(Object obj) {
        if (obj == null) {
            obj = l1.Z;
        }
        if (!l1.Y.h(this, null, obj)) {
            return false;
        }
        l1.b(this);
        return true;
    }

    public final boolean k(Throwable th) {
        if (!l1.Y.h(this, null, new u0(th))) {
            return false;
        }
        l1.b(this);
        return true;
    }

    public final boolean l(ch7 ch7Var) {
        u0 u0Var;
        ch7Var.getClass();
        Object obj = this.a;
        if (obj == null) {
            if (ch7Var.isDone()) {
                if (!l1.Y.h(this, null, l1.f(ch7Var))) {
                    return false;
                }
                l1.b(this);
            } else {
                a1 a1Var = new a1(this, ch7Var);
                if (l1.Y.h(this, null, a1Var)) {
                    try {
                        ch7Var.c(a1Var, kh4.a);
                    } catch (Throwable th) {
                        try {
                            u0Var = new u0(th);
                        } catch (Throwable unused) {
                            u0Var = u0.b;
                        }
                        l1.Y.h(this, a1Var, u0Var);
                    }
                } else {
                    obj = this.a;
                }
            }
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        ch7Var.cancel(((r0) obj).a);
        return false;
    }
}

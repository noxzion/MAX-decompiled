package defpackage;

import java.util.Objects;

/* loaded from: classes.dex */
public abstract class dhd {
    public static jhd f(Throwable th) {
        Objects.requireNonNull(th, "throwable is null");
        return new jhd(new b36(th), 1);
    }

    public static mv9 g(Object obj) {
        Objects.requireNonNull(obj, "item is null");
        return new mv9(3, obj);
    }

    public final Object e() {
        io0 io0Var = new io0(1);
        k(io0Var);
        return io0Var.c();
    }

    public final phd h(j26 j26Var) {
        Objects.requireNonNull(j26Var, "mapper is null");
        return new phd(this, j26Var, 1);
    }

    public final yhd i(qmc qmcVar) {
        Objects.requireNonNull(qmcVar, "scheduler is null");
        return new yhd(this, qmcVar, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ho5 j(ice iceVar) {
        return new ho5(new co5(this instanceof e36 ? ((e36) this).b() : new kn5(3, this), iceVar, 0), 0);
    }

    public final void k(zhd zhdVar) {
        Objects.requireNonNull(zhdVar, "observer is null");
        try {
            l(zhdVar);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            ek8.a0(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public abstract void l(zhd zhdVar);

    public final yhd m(qmc qmcVar) {
        Objects.requireNonNull(qmcVar, "scheduler is null");
        return new yhd(this, qmcVar, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ms9 n() {
        return this instanceof f36 ? ((f36) this).c() : new n73(6, this);
    }
}

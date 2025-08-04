package defpackage;

import java.util.Objects;

/* loaded from: classes.dex */
public abstract class v63 {
    public final void a() {
        io0 io0Var = new io0(1);
        i(io0Var);
        io0Var.c();
    }

    public final w63 e(v63 v63Var) {
        Objects.requireNonNull(v63Var, "other is null");
        return new w63(this, 0, v63Var);
    }

    public final j73 f(j6 j6Var) {
        return new j73(this, z3d.j, j6Var);
    }

    public final j73 g(of3 of3Var) {
        return new j73(this, of3Var, z3d.i);
    }

    public final f73 h(qmc qmcVar) {
        Objects.requireNonNull(qmcVar, "scheduler is null");
        return new f73(this, qmcVar, 0);
    }

    public final void i(g73 g73Var) {
        Objects.requireNonNull(g73Var, "observer is null");
        try {
            j(g73Var);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            ek8.a0(th);
            xs7.F(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public abstract void j(g73 g73Var);

    public final f73 k(qmc qmcVar) {
        Objects.requireNonNull(qmcVar, "scheduler is null");
        return new f73(this, qmcVar, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ms9 l() {
        return this instanceof f36 ? ((f36) this).c() : new n73(0, this);
    }
}

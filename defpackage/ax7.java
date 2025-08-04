package defpackage;

import java.util.Objects;

/* loaded from: classes.dex */
public abstract class ax7 implements ay7 {
    public static px7 e(Object obj) {
        Objects.requireNonNull(obj, "item is null");
        return new px7(obj);
    }

    @Override // defpackage.ay7
    public final void a(wx7 wx7Var) {
        Objects.requireNonNull(wx7Var, "observer is null");
        try {
            g(wx7Var);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            ek8.a0(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public final Object b() {
        io0 io0Var = new io0(1);
        a(io0Var);
        return io0Var.c();
    }

    public final Object d(Object obj) throws InterruptedException {
        Objects.requireNonNull(obj, "defaultValue is null");
        io0 io0Var = new io0(1);
        a(io0Var);
        if (io0Var.getCount() != 0) {
            try {
                io0Var.await();
            } catch (InterruptedException e) {
                io0Var.o = true;
                xi4 xi4Var = io0Var.c;
                if (xi4Var != null) {
                    xi4Var.f();
                }
                throw i15.f(e);
            }
        }
        Throwable th = io0Var.b;
        if (th != null) {
            throw i15.f(th);
        }
        Object obj2 = io0Var.a;
        return obj2 != null ? obj2 : obj;
    }

    public final vx7 f(qmc qmcVar) {
        Objects.requireNonNull(qmcVar, "scheduler is null");
        return new vx7(this, qmcVar, 0);
    }

    public abstract void g(wx7 wx7Var);

    public final vx7 h(qmc qmcVar) {
        Objects.requireNonNull(qmcVar, "scheduler is null");
        return new vx7(this, qmcVar, 1);
    }
}

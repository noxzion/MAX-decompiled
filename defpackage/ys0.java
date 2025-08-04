package defpackage;

import bolts.Task;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class ys0 {
    public final cd5 a;
    public final qe4 b;
    public final og0 c;
    public final Executor d;
    public final Executor e;
    public final kk9 f;
    public final mod g;

    public ys0(cd5 cd5Var, qe4 qe4Var, og0 og0Var, Executor executor, Executor executor2, kk9 kk9Var) {
        this.a = cd5Var;
        this.b = qe4Var;
        this.c = og0Var;
        this.d = executor;
        this.e = executor2;
        this.f = kk9Var;
        mod modVar = new mod(0);
        modVar.b = new HashMap();
        this.g = modVar;
    }

    public final void a() {
        this.g.x();
        try {
            Task.call(new m5(1, this), this.e);
        } catch (Exception e) {
            m75.l(e, "Failed to schedule disk-cache clear", new Object[0]);
            Task.forError(e);
        }
    }

    public final Task b(ngd ngdVar, AtomicBoolean atomicBoolean) {
        n06.s();
        ax4 ax4VarA = this.g.A(ngdVar);
        if (ax4VarA == null) {
            return c(ngdVar, atomicBoolean);
        }
        m75.d(ys0.class, ngdVar.a, "Found image for %s in staging area");
        this.f.getClass();
        return Task.forResult(ax4VarA);
    }

    public final Task c(ngd ngdVar, AtomicBoolean atomicBoolean) {
        try {
            return Task.call(new xs0(atomicBoolean, this, ngdVar, 0), this.d);
        } catch (Exception e) {
            m75.l(e, "Failed to schedule disk-cache read for %s", ngdVar.a);
            return Task.forError(e);
        }
    }

    public final void d(ov0 ov0Var, ax4 ax4Var) {
        n06.s();
        Executor executor = this.e;
        if (!ax4.m0(ax4Var)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        mod modVar = this.g;
        modVar.P(ov0Var, ax4Var);
        ax4 ax4VarA = ax4.a(ax4Var);
        try {
            executor.execute(new g5(this, ov0Var, ax4VarA, 5));
        } catch (Exception e) {
            m75.l(e, "Failed to schedule disk-cache write for %s", ov0Var.c());
            modVar.Q(ov0Var, ax4Var);
            ax4.d(ax4VarA);
        }
    }

    public final jl8 e(ngd ngdVar) throws IOException {
        String str = ngdVar.a;
        kk9 kk9Var = this.f;
        try {
            m75.d(ys0.class, str, "Disk cache read for %s");
            bd5 bd5VarC = ((ci4) this.a).c(ngdVar);
            if (bd5VarC == null) {
                m75.d(ys0.class, str, "Disk cache miss for %s");
                kk9Var.getClass();
                return null;
            }
            m75.d(ys0.class, str, "Found entry in disk cache for %s");
            kk9Var.getClass();
            FileInputStream fileInputStream = new FileInputStream(bd5VarC.a);
            try {
                qe4 qe4Var = this.b;
                int length = (int) bd5VarC.a.length();
                qe4Var.getClass();
                kl8 kl8Var = new kl8((il8) qe4Var.b, length);
                try {
                    ((og0) qe4Var.c).j(fileInputStream, kl8Var);
                    jl8 jl8VarN = kl8Var.n();
                    fileInputStream.close();
                    m75.d(ys0.class, str, "Successful read from disk cache for %s");
                    return jl8VarN;
                } finally {
                    kl8Var.close();
                }
            } catch (Throwable th) {
                fileInputStream.close();
                throw th;
            }
        } catch (IOException e) {
            m75.l(e, "Exception reading from cache for %s", str);
            kk9Var.getClass();
            throw e;
        }
    }

    public final void f(ov0 ov0Var, ax4 ax4Var) {
        m75.d(ys0.class, ov0Var.c(), "About to write to disk-cache for key %s");
        try {
            ((ci4) this.a).e(ov0Var, new j9(ax4Var, 4, this));
            this.f.getClass();
            m75.d(ys0.class, ov0Var.c(), "Successful disk-cache write for key %s");
        } catch (IOException e) {
            m75.l(e, "Failed to write to disk-cache for key %s", ov0Var.c());
        }
    }
}

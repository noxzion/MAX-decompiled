package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class ye5 {
    public static final long[] h = {1, 2, 5, 10, 16};
    public final dy a;
    public final e3 b;
    public final we5 c;
    public ju3 f;
    public final AtomicReference d = new AtomicReference(null);
    public final Object e = new Object();
    public final t97 g = ez3.O(2, new gz3(10, this));

    public ye5(dy dyVar, e3 e3Var, we5 we5Var) {
        this.a = dyVar;
        this.b = e3Var;
        this.c = we5Var;
    }

    public final void a(jc9 jc9Var) {
        ju3 ju3VarLimitedParallelism;
        synchronized (this.e) {
            try {
                e3 e3Var = this.b;
                if (e3Var != null) {
                    e3Var.e("schedule update");
                }
                this.d.set(jc9Var);
                if (this.f == null) {
                    try {
                        ju3VarLimitedParallelism = this.c.a().limitedParallelism(1, "file-prefs");
                    } catch (Throwable unused) {
                        ju3VarLimitedParallelism = null;
                    }
                    this.f = ju3VarLimitedParallelism;
                }
                ju3 ju3Var = this.f;
                if (ju3Var != null) {
                    ju3Var.mo16dispatch(bw4.a, (xe5) this.g.getValue());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

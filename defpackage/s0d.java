package defpackage;

import java.util.concurrent.ExecutorService;

/* loaded from: classes2.dex */
public final class s0d extends c0d {
    public static long c;
    public static final /* synthetic */ int o = 0;
    public final boolean b;

    static {
        int i = zp4.o;
        c = 0L;
    }

    public s0d(boolean z) {
        this.b = z;
    }

    @Override // defpackage.c0d
    public final ExecutorService k(x4a x4aVar, vf4 vf4Var) {
        ExecutorService executorServiceF = x4aVar.f(10, "logout");
        executorServiceF.submit(new lc(11));
        return executorServiceF;
    }

    @Override // defpackage.c0d
    public final boolean v() {
        return true;
    }

    @Override // defpackage.c0d
    public final void x() {
        String name = s0d.class.getName();
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            tn7 tn7Var = tn7.X;
            int i = zp4.o;
            fn6Var.d(tn7Var, name, "process ".concat(zp4.j(zp4.g(mt0.Q(System.nanoTime(), eq4.NANOSECONDS), c))), null);
        }
        int i2 = zp4.o;
        long jNanoTime = System.nanoTime();
        eq4 eq4Var = eq4.NANOSECONDS;
        long jQ = mt0.Q(jNanoTime, eq4Var);
        d0d d0dVar = this.a;
        if (d0dVar == null) {
            d0dVar = null;
        }
        ((jp7) d0dVar.G.getValue()).a(this.b);
        t().c(new mp7());
        String name2 = s0d.class.getName();
        fn6 fn6Var2 = udd.e;
        if (fn6Var2 != null && fn6Var2.c()) {
            fn6Var2.d(tn7.X, name2, "process finish ".concat(zp4.j(zp4.g(mt0.Q(System.nanoTime(), eq4Var), jQ))), null);
        }
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class yr1 {
    public static final long j;
    public static final long k;
    public final int a;
    public final Executor b;
    public final ScheduledExecutorService c;
    public final zq1 d;
    public final kp0 e;
    public final boolean f;
    public long g = j;
    public final ArrayList h = new ArrayList();
    public final wr1 i = new wr1(this);

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        j = timeUnit.toNanos(1L);
        k = timeUnit.toNanos(5L);
    }

    public yr1(int i, Executor executor, ScheduledExecutorService scheduledExecutorService, zq1 zq1Var, boolean z, kp0 kp0Var) {
        this.a = i;
        this.b = executor;
        this.c = scheduledExecutorService;
        this.d = zq1Var;
        this.f = z;
        this.e = kp0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ch7 a(int i) {
        as6 as6Var = as6.c;
        if (this.h.isEmpty()) {
            return as6Var;
        }
        as6 as6Var2 = as6Var;
        if (this.i.b()) {
            as1 as1Var = new as1(null);
            zq1 zq1Var = this.d;
            zq1Var.p(as1Var);
            dr1 dr1Var = new dr1(zq1Var, 4, as1Var);
            vn1 vn1Var = as1Var.b;
            vn1Var.b.c(dr1Var, zq1Var.c);
            as6Var2 = vn1Var;
        }
        j36 j36VarA = j36.a(as6Var2);
        hc0 hc0Var = new hc0(i, 2, this);
        j36VarA.getClass();
        Executor executor = this.b;
        return ct0.N(ct0.N(j36VarA, hc0Var, executor), new rgc(26, this), executor);
    }
}

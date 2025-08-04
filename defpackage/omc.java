package defpackage;

import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public abstract class omc implements xi4 {
    public static long a(TimeUnit timeUnit) {
        return !qmc.a ? timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS) : timeUnit.convert(System.nanoTime(), TimeUnit.NANOSECONDS);
    }

    public xi4 b(Runnable runnable) {
        return c(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    public abstract xi4 c(Runnable runnable, long j, TimeUnit timeUnit);

    public final xi4 d(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        bw1 bw1Var = new bw1(2);
        bw1 bw1Var2 = new bw1(bw1Var);
        long nanos = timeUnit.toNanos(j2);
        long jA = a(TimeUnit.NANOSECONDS);
        xi4 xi4VarC = c(new nmc(this, timeUnit.toNanos(j) + jA, runnable, jA, bw1Var2, nanos), j, timeUnit);
        if (xi4VarC == cw4.a) {
            return xi4VarC;
        }
        bj4.c(bw1Var, xi4VarC);
        return bw1Var2;
    }
}

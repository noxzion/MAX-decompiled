package defpackage;

import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public abstract class qmc {
    public static final boolean a = Boolean.getBoolean("rx3.scheduler.use-nanotime");
    public static final long b;

    static {
        long jLongValue = Long.getLong("rx3.scheduler.drift-tolerance", 15L).longValue();
        String property = System.getProperty("rx3.scheduler.drift-tolerance-unit", "minutes");
        b = "seconds".equalsIgnoreCase(property) ? TimeUnit.SECONDS.toNanos(jLongValue) : "milliseconds".equalsIgnoreCase(property) ? TimeUnit.MILLISECONDS.toNanos(jLongValue) : TimeUnit.MINUTES.toNanos(jLongValue);
    }

    public abstract omc a();

    public xi4 b(Runnable runnable) {
        return c(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    public xi4 c(Runnable runnable, long j, TimeUnit timeUnit) {
        omc omcVarA = a();
        Objects.requireNonNull(runnable, "run is null");
        mmc mmcVar = new mmc(runnable, omcVarA);
        omcVarA.c(mmcVar, j, timeUnit);
        return mmcVar;
    }

    public xi4 d(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        omc omcVarA = a();
        Objects.requireNonNull(runnable, "run is null");
        xd6 xd6Var = new xd6(runnable, omcVarA);
        xi4 xi4VarD = omcVarA.d(xd6Var, j, j2, timeUnit);
        return xi4VarD == cw4.a ? xi4VarD : xd6Var;
    }
}

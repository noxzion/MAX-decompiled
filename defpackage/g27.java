package defpackage;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class g27 extends qmc {
    public static final qic d;
    public static final qic e;
    public static final f27 h;
    public static final boolean i;
    public static final d27 j;
    public final AtomicReference c;
    public static final TimeUnit g = TimeUnit.SECONDS;
    public static final long f = Long.getLong("rx3.io-keep-alive-time", 60).longValue();

    static {
        f27 f27Var = new f27(new qic("RxCachedThreadSchedulerShutdown"));
        h = f27Var;
        f27Var.f();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx3.io-priority", 5).intValue()));
        qic qicVar = new qic("RxCachedThreadScheduler", iMax, false);
        d = qicVar;
        e = new qic("RxCachedWorkerPoolEvictor", iMax, false);
        i = Boolean.getBoolean("rx3.io-scheduled-release");
        d27 d27Var = new d27(0L, null, qicVar);
        j = d27Var;
        d27Var.c.f();
        ScheduledFuture scheduledFuture = d27Var.X;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = d27Var.o;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }

    public g27() {
        AtomicReference atomicReference;
        d27 d27Var = j;
        this.c = new AtomicReference(d27Var);
        d27 d27Var2 = new d27(f, g, d);
        do {
            atomicReference = this.c;
            if (atomicReference.compareAndSet(d27Var, d27Var2)) {
                return;
            }
        } while (atomicReference.get() == d27Var);
        d27Var2.c.f();
        ScheduledFuture scheduledFuture = d27Var2.X;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = d27Var2.o;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }

    @Override // defpackage.qmc
    public final omc a() {
        return new e27((d27) this.c.get());
    }
}

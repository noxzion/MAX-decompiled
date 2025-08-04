package defpackage;

import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class oid extends qmc {
    public static final qic d;
    public static final ScheduledExecutorService e;
    public final AtomicReference c;

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(0);
        e = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.shutdown();
        d = new qic("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx3.single-priority", 5).intValue())), true);
    }

    public oid() {
        AtomicReference atomicReference = new AtomicReference();
        this.c = atomicReference;
        boolean z = wmc.a;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, d);
        scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(wmc.a);
        atomicReference.lazySet(scheduledThreadPoolExecutor);
    }

    @Override // defpackage.qmc
    public final omc a() {
        return new nid((ScheduledExecutorService) this.c.get());
    }

    @Override // defpackage.qmc
    public final xi4 c(Runnable runnable, long j, TimeUnit timeUnit) {
        Objects.requireNonNull(runnable, "run is null");
        qlc qlcVar = new qlc(runnable, true);
        AtomicReference atomicReference = this.c;
        try {
            qlcVar.a(j <= 0 ? ((ScheduledExecutorService) atomicReference.get()).submit(qlcVar) : ((ScheduledExecutorService) atomicReference.get()).schedule(qlcVar, j, timeUnit));
            return qlcVar;
        } catch (RejectedExecutionException e2) {
            xs7.F(e2);
            return cw4.a;
        }
    }

    @Override // defpackage.qmc
    public final xi4 d(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        Objects.requireNonNull(runnable, "run is null");
        cw4 cw4Var = cw4.a;
        AtomicReference atomicReference = this.c;
        if (j2 > 0) {
            plc plcVar = new plc(runnable, true);
            try {
                plcVar.a(((ScheduledExecutorService) atomicReference.get()).scheduleAtFixedRate(plcVar, j, j2, timeUnit));
                return plcVar;
            } catch (RejectedExecutionException e2) {
                xs7.F(e2);
                return cw4Var;
            }
        }
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) atomicReference.get();
        yy6 yy6Var = new yy6(runnable, scheduledExecutorService);
        try {
            yy6Var.a(j <= 0 ? scheduledExecutorService.submit(yy6Var) : scheduledExecutorService.schedule(yy6Var, j, timeUnit));
            return yy6Var;
        } catch (RejectedExecutionException e3) {
            xs7.F(e3);
            return cw4Var;
        }
    }
}

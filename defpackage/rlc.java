package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class rlc extends f25 implements ScheduledExecutorService {
    public final ScheduledExecutorService A0;

    public rlc(ScheduledExecutorService scheduledExecutorService, w4a w4aVar, uy1 uy1Var) {
        super(scheduledExecutorService, w4aVar, uy1Var);
        this.A0 = scheduledExecutorService;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.A0.schedule(i(runnable, b()), j, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        return this.A0.scheduleAtFixedRate(i(runnable, b()), j, j2, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        return this.A0.scheduleAtFixedRate(i(runnable, b()), j, j2, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        return this.A0.schedule(h(callable, b()), j, timeUnit);
    }
}

package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class j69 extends g69 implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public j69(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        ise iseVar = new ise(callable);
        return new h69(iseVar, this.b.schedule(iseVar, j, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        i69 i69Var = new i69(runnable);
        return new h69(i69Var, this.b.scheduleAtFixedRate(i69Var, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        i69 i69Var = new i69(runnable);
        return new h69(i69Var, this.b.scheduleWithFixedDelay(i69Var, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        ise iseVar = new ise(Executors.callable(runnable, null));
        return new h69(iseVar, this.b.schedule(iseVar, j, timeUnit));
    }
}

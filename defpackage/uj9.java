package defpackage;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class uj9 extends omc {
    public final ScheduledThreadPoolExecutor a;
    public volatile boolean b;

    public uj9(ThreadFactory threadFactory) {
        boolean z = wmc.a;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, threadFactory);
        scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(wmc.a);
        this.a = scheduledThreadPoolExecutor;
    }

    @Override // defpackage.omc
    public final xi4 b(Runnable runnable) {
        return c(runnable, 0L, null);
    }

    @Override // defpackage.omc
    public final xi4 c(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.b ? cw4.a : e(runnable, j, timeUnit, null);
    }

    public final ulc e(Runnable runnable, long j, TimeUnit timeUnit, yi4 yi4Var) {
        Objects.requireNonNull(runnable, "run is null");
        ulc ulcVar = new ulc(runnable, yi4Var);
        if (yi4Var != null && !yi4Var.a(ulcVar)) {
            return ulcVar;
        }
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.a;
        try {
            ulcVar.a(j <= 0 ? scheduledThreadPoolExecutor.submit((Callable) ulcVar) : scheduledThreadPoolExecutor.schedule((Callable) ulcVar, j, timeUnit));
        } catch (RejectedExecutionException e) {
            if (yi4Var != null) {
                yi4Var.b(ulcVar);
            }
            xs7.F(e);
        }
        return ulcVar;
    }

    @Override // defpackage.xi4
    public final void f() {
        if (this.b) {
            return;
        }
        this.b = true;
        this.a.shutdownNow();
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.b;
    }
}

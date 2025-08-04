package defpackage;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class nid extends omc {
    public final ScheduledExecutorService a;
    public final n83 b = new n83();
    public volatile boolean c;

    public nid(ScheduledExecutorService scheduledExecutorService) {
        this.a = scheduledExecutorService;
    }

    @Override // defpackage.omc
    public final xi4 c(Runnable runnable, long j, TimeUnit timeUnit) {
        boolean z = this.c;
        cw4 cw4Var = cw4.a;
        if (z) {
            return cw4Var;
        }
        Objects.requireNonNull(runnable, "run is null");
        ulc ulcVar = new ulc(runnable, this.b);
        this.b.a(ulcVar);
        try {
            ulcVar.a(j <= 0 ? this.a.submit((Callable) ulcVar) : this.a.schedule((Callable) ulcVar, j, timeUnit));
            return ulcVar;
        } catch (RejectedExecutionException e) {
            f();
            xs7.F(e);
            return cw4Var;
        }
    }

    @Override // defpackage.xi4
    public final void f() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.b.f();
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.c;
    }
}

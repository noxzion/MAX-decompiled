package defpackage;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class y15 extends qmc {
    public final boolean c;
    public final boolean d = false;
    public final Executor e;

    public y15(Executor executor, boolean z) {
        this.e = executor;
        this.c = z;
    }

    @Override // defpackage.qmc
    public final omc a() {
        return new w15(this.e, this.c, this.d);
    }

    @Override // defpackage.qmc
    public final xi4 b(Runnable runnable) {
        Executor executor = this.e;
        Objects.requireNonNull(runnable, "run is null");
        try {
            boolean z = executor instanceof ExecutorService;
            boolean z2 = this.c;
            if (z) {
                qlc qlcVar = new qlc(runnable, z2);
                qlcVar.a(((ExecutorService) executor).submit(qlcVar));
                return qlcVar;
            }
            if (z2) {
                v15 v15Var = new v15(runnable, null);
                executor.execute(v15Var);
                return v15Var;
            }
            u15 u15Var = new u15(runnable);
            executor.execute(u15Var);
            return u15Var;
        } catch (RejectedExecutionException e) {
            xs7.F(e);
            return cw4.a;
        }
    }

    @Override // defpackage.qmc
    public final xi4 c(Runnable runnable, long j, TimeUnit timeUnit) {
        Objects.requireNonNull(runnable, "run is null");
        Executor executor = this.e;
        if (executor instanceof ScheduledExecutorService) {
            try {
                qlc qlcVar = new qlc(runnable, this.c);
                qlcVar.a(((ScheduledExecutorService) executor).schedule(qlcVar, j, timeUnit));
                return qlcVar;
            } catch (RejectedExecutionException e) {
                xs7.F(e);
                return cw4.a;
            }
        }
        t15 t15Var = new t15(runnable);
        xi4 xi4VarC = x15.a.c(new p36((Object) this, (Object) t15Var, false, 6), j, timeUnit);
        bw1 bw1Var = t15Var.a;
        bw1Var.getClass();
        bj4.c(bw1Var, xi4VarC);
        return t15Var;
    }

    @Override // defpackage.qmc
    public final xi4 d(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        Executor executor = this.e;
        if (!(executor instanceof ScheduledExecutorService)) {
            return super.d(runnable, j, j2, timeUnit);
        }
        Objects.requireNonNull(runnable, "run is null");
        try {
            plc plcVar = new plc(runnable, this.c);
            plcVar.a(((ScheduledExecutorService) executor).scheduleAtFixedRate(plcVar, j, j2, timeUnit));
            return plcVar;
        } catch (RejectedExecutionException e) {
            xs7.F(e);
            return cw4.a;
        }
    }
}

package defpackage;

import java.util.Objects;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class r93 extends qmc {
    public static final p93 d;
    public static final qic e;
    public static final int f;
    public static final q93 g;
    public final AtomicReference c;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        int iIntValue = Integer.getInteger("rx3.computation-threads", 0).intValue();
        if (iIntValue > 0 && iIntValue <= iAvailableProcessors) {
            iAvailableProcessors = iIntValue;
        }
        f = iAvailableProcessors;
        q93 q93Var = new q93(new qic("RxComputationShutdown"));
        g = q93Var;
        q93Var.f();
        qic qicVar = new qic("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx3.computation-priority", 5).intValue())), true);
        e = qicVar;
        p93 p93Var = new p93(0, qicVar);
        d = p93Var;
        for (q93 q93Var2 : p93Var.b) {
            q93Var2.f();
        }
    }

    public r93() {
        AtomicReference atomicReference;
        p93 p93Var = d;
        this.c = new AtomicReference(p93Var);
        p93 p93Var2 = new p93(f, e);
        do {
            atomicReference = this.c;
            if (atomicReference.compareAndSet(p93Var, p93Var2)) {
                return;
            }
        } while (atomicReference.get() == p93Var);
        for (q93 q93Var : p93Var2.b) {
            q93Var.f();
        }
    }

    @Override // defpackage.qmc
    public final omc a() {
        return new o93(((p93) this.c.get()).a());
    }

    @Override // defpackage.qmc
    public final xi4 c(Runnable runnable, long j, TimeUnit timeUnit) {
        q93 q93VarA = ((p93) this.c.get()).a();
        q93VarA.getClass();
        Objects.requireNonNull(runnable, "run is null");
        qlc qlcVar = new qlc(runnable, true);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = q93VarA.a;
        try {
            qlcVar.a(j <= 0 ? scheduledThreadPoolExecutor.submit(qlcVar) : scheduledThreadPoolExecutor.schedule(qlcVar, j, timeUnit));
            return qlcVar;
        } catch (RejectedExecutionException e2) {
            xs7.F(e2);
            return cw4.a;
        }
    }

    @Override // defpackage.qmc
    public final xi4 d(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        q93 q93VarA = ((p93) this.c.get()).a();
        q93VarA.getClass();
        Objects.requireNonNull(runnable, "run is null");
        cw4 cw4Var = cw4.a;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = q93VarA.a;
        if (j2 <= 0) {
            yy6 yy6Var = new yy6(runnable, scheduledThreadPoolExecutor);
            try {
                yy6Var.a(j <= 0 ? scheduledThreadPoolExecutor.submit(yy6Var) : scheduledThreadPoolExecutor.schedule(yy6Var, j, timeUnit));
                return yy6Var;
            } catch (RejectedExecutionException e2) {
                xs7.F(e2);
                return cw4Var;
            }
        }
        plc plcVar = new plc(runnable, true);
        try {
            plcVar.a(scheduledThreadPoolExecutor.scheduleAtFixedRate(plcVar, j, j2, timeUnit));
            return plcVar;
        } catch (RejectedExecutionException e3) {
            xs7.F(e3);
            return cw4Var;
        }
    }
}

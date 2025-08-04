package defpackage;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class w15 extends omc implements Runnable {
    public volatile boolean X;
    public final boolean a;
    public final boolean b;
    public final Executor c;
    public final AtomicInteger Y = new AtomicInteger();
    public final n83 Z = new n83();
    public final mn o = new mn(24);

    public w15(Executor executor, boolean z, boolean z2) {
        this.c = executor;
        this.a = z;
        this.b = z2;
    }

    @Override // defpackage.omc
    public final xi4 b(Runnable runnable) {
        xi4 u15Var;
        boolean z = this.X;
        cw4 cw4Var = cw4.a;
        if (z) {
            return cw4Var;
        }
        Objects.requireNonNull(runnable, "run is null");
        if (this.a) {
            u15Var = new v15(runnable, this.Z);
            this.Z.a(u15Var);
        } else {
            u15Var = new u15(runnable);
        }
        mn mnVar = this.o;
        mnVar.getClass();
        f89 f89Var = new f89();
        f89Var.a = u15Var;
        ((f89) ((AtomicReference) mnVar.b).getAndSet(f89Var)).lazySet(f89Var);
        if (this.Y.getAndIncrement() == 0) {
            try {
                this.c.execute(this);
            } catch (RejectedExecutionException e) {
                this.X = true;
                this.o.clear();
                xs7.F(e);
                return cw4Var;
            }
        }
        return u15Var;
    }

    @Override // defpackage.omc
    public final xi4 c(Runnable runnable, long j, TimeUnit timeUnit) {
        if (j <= 0) {
            return b(runnable);
        }
        boolean z = this.X;
        cw4 cw4Var = cw4.a;
        if (z) {
            return cw4Var;
        }
        bw1 bw1Var = new bw1(2);
        bw1 bw1Var2 = new bw1(bw1Var);
        Objects.requireNonNull(runnable, "run is null");
        ulc ulcVar = new ulc(new ue3(1, this, bw1Var2, runnable, false), this.Z);
        this.Z.a(ulcVar);
        Executor executor = this.c;
        if (executor instanceof ScheduledExecutorService) {
            try {
                ulcVar.a(((ScheduledExecutorService) executor).schedule((Callable) ulcVar, j, timeUnit));
            } catch (RejectedExecutionException e) {
                this.X = true;
                xs7.F(e);
                return cw4Var;
            }
        } else {
            ulcVar.a(new dj4(x15.a.c(ulcVar, j, timeUnit)));
        }
        bj4.c(bw1Var, ulcVar);
        return bw1Var2;
    }

    @Override // defpackage.xi4
    public final void f() {
        if (this.X) {
            return;
        }
        this.X = true;
        this.Z.f();
        if (this.Y.getAndIncrement() == 0) {
            this.o.clear();
        }
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.X;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b) {
            mn mnVar = this.o;
            if (this.X) {
                mnVar.clear();
                return;
            }
            ((Runnable) mnVar.poll()).run();
            if (this.X) {
                mnVar.clear();
                return;
            } else {
                if (this.Y.decrementAndGet() != 0) {
                    this.c.execute(this);
                    return;
                }
                return;
            }
        }
        mn mnVar2 = this.o;
        int iAddAndGet = 1;
        while (!this.X) {
            do {
                Runnable runnable = (Runnable) mnVar2.poll();
                if (runnable != null) {
                    runnable.run();
                } else if (this.X) {
                    mnVar2.clear();
                    return;
                } else {
                    iAddAndGet = this.Y.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            } while (!this.X);
            mnVar2.clear();
            return;
        }
        mnVar2.clear();
    }
}

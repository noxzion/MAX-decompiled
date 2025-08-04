package defpackage;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class wpe extends omc {
    public final PriorityBlockingQueue a = new PriorityBlockingQueue();
    public final AtomicInteger b = new AtomicInteger();
    public final AtomicInteger c = new AtomicInteger();
    public volatile boolean o;

    @Override // defpackage.omc
    public final xi4 b(Runnable runnable) {
        return e(runnable, omc.a(TimeUnit.MILLISECONDS));
    }

    @Override // defpackage.omc
    public final xi4 c(Runnable runnable, long j, TimeUnit timeUnit) {
        long millis = timeUnit.toMillis(j) + omc.a(TimeUnit.MILLISECONDS);
        return e(new xqd(runnable, this, millis), millis);
    }

    public final xi4 e(Runnable runnable, long j) {
        boolean z = this.o;
        cw4 cw4Var = cw4.a;
        if (z) {
            return cw4Var;
        }
        vpe vpeVar = new vpe(runnable, Long.valueOf(j), this.c.incrementAndGet());
        this.a.add(vpeVar);
        if (this.b.getAndIncrement() != 0) {
            return new a7(1, new q36((Object) this, (Object) vpeVar, false, 24));
        }
        int iAddAndGet = 1;
        while (!this.o) {
            vpe vpeVar2 = (vpe) this.a.poll();
            if (vpeVar2 == null) {
                iAddAndGet = this.b.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return cw4Var;
                }
            } else if (!vpeVar2.o) {
                vpeVar2.a.run();
            }
        }
        this.a.clear();
        return cw4Var;
    }

    @Override // defpackage.xi4
    public final void f() {
        this.o = true;
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.o;
    }
}

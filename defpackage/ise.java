package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes.dex */
public final class ise extends k1 implements RunnableFuture, d1 {
    public volatile hse w0;

    public ise(Callable callable) {
        this.w0 = new hse(this, callable);
    }

    @Override // defpackage.k1
    public final void b() {
        hse hseVar;
        Object obj = this.a;
        if ((obj instanceof q0) && ((q0) obj).a && (hseVar = this.w0) != null) {
            qzf qzfVar = hse.o;
            qzf qzfVar2 = hse.c;
            Runnable runnable = (Runnable) hseVar.get();
            if (runnable instanceof Thread) {
                d07 d07Var = new d07(hseVar);
                d07.a(d07Var, Thread.currentThread());
                if (hseVar.compareAndSet(runnable, d07Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) hseVar.getAndSet(qzfVar2)) == qzfVar) {
                            LockSupport.unpark((Thread) runnable);
                        }
                    }
                }
            }
        }
        this.w0 = null;
    }

    @Override // defpackage.k1, java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof q0;
    }

    @Override // defpackage.k1
    public final String j() {
        hse hseVar = this.w0;
        if (hseVar == null) {
            return super.j();
        }
        return "task=[" + hseVar + "]";
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        hse hseVar = this.w0;
        if (hseVar != null) {
            hseVar.run();
        }
        this.w0 = null;
    }
}

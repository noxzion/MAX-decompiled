package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes.dex */
public final class hse extends AtomicReference implements Runnable {
    public static final qzf c = new qzf(6);
    public static final qzf o = new qzf(6);
    public final Callable a;
    public final /* synthetic */ ise b;

    public hse(ise iseVar, Callable callable) {
        this.b = iseVar;
        callable.getClass();
        this.a = callable;
    }

    public final void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        d07 d07Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof d07;
            qzf qzfVar = o;
            if (!z2 && runnable != qzfVar) {
                break;
            }
            if (z2) {
                d07Var = (d07) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == qzfVar || compareAndSet(runnable, qzfVar)) {
                z = Thread.interrupted() || z;
                LockSupport.park(d07Var);
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Thread threadCurrentThread = Thread.currentThread();
        Object objCall = null;
        if (compareAndSet(null, threadCurrentThread)) {
            ise iseVar = this.b;
            boolean z = !iseVar.isDone();
            qzf qzfVar = c;
            if (z) {
                try {
                    objCall = this.a.call();
                } catch (Throwable th) {
                    try {
                        if (th instanceof InterruptedException) {
                            Thread.currentThread().interrupt();
                        }
                        if (!compareAndSet(threadCurrentThread, qzfVar)) {
                            a(threadCurrentThread);
                        }
                        if (z) {
                            iseVar.m(th);
                            return;
                        }
                        return;
                    } finally {
                        if (!compareAndSet(threadCurrentThread, qzfVar)) {
                            a(threadCurrentThread);
                        }
                        if (z) {
                            iseVar.l(null);
                        }
                    }
                }
            }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        Runnable runnable = (Runnable) get();
        if (runnable == c) {
            str = "running=[DONE]";
        } else if (runnable instanceof d07) {
            str = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
        } else {
            str = "running=[NOT STARTED YET]";
        }
        StringBuilder sbN = me4.n(str, ", ");
        sbN.append(this.a.toString());
        return sbN.toString();
    }
}

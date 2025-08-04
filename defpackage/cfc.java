package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final /* synthetic */ class cfc implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ dfc b;

    public /* synthetic */ cfc(dfc dfcVar, int i) {
        this.a = i;
        this.b = dfcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicBoolean atomicBoolean;
        boolean z;
        Executor executor;
        switch (this.a) {
            case 0:
                dfc dfcVar = this.b;
                if (dfcVar.s.compareAndSet(false, true)) {
                    q07 q07Var = dfcVar.l.e;
                    q07Var.getClass();
                    q07Var.a(new p07(q07Var, dfcVar.p));
                }
                do {
                    AtomicBoolean atomicBoolean2 = dfcVar.r;
                    boolean zCompareAndSet = atomicBoolean2.compareAndSet(false, true);
                    atomicBoolean = dfcVar.q;
                    if (zCompareAndSet) {
                        Object objCall = null;
                        z = false;
                        while (atomicBoolean.compareAndSet(true, false)) {
                            try {
                                try {
                                    objCall = dfcVar.o.call();
                                    z = true;
                                } catch (Exception e) {
                                    throw new RuntimeException("Exception while computing database live data.", e);
                                }
                            } finally {
                                atomicBoolean2.set(false);
                            }
                        }
                        if (z) {
                            dfcVar.i(objCall);
                        }
                    } else {
                        z = false;
                    }
                    if (!z) {
                        return;
                    }
                } while (atomicBoolean.get());
                return;
            default:
                dfc dfcVar2 = this.b;
                boolean z2 = dfcVar2.c > 0;
                if (dfcVar2.q.compareAndSet(false, true) && z2) {
                    Executor executor2 = null;
                    boolean z3 = dfcVar2.n;
                    aec aecVar = dfcVar2.l;
                    if (!z3 ? (executor = aecVar.b) != null : (executor = aecVar.c) != null) {
                        executor2 = executor;
                    }
                    executor2.execute(dfcVar2.t);
                    return;
                }
                return;
        }
    }
}

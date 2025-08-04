package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;

/* loaded from: classes.dex */
public final class d07 extends AbstractOwnableSynchronizer implements Runnable {
    public final hse a;

    public d07(hse hseVar) {
        this.a = hseVar;
    }

    public static void a(d07 d07Var, Thread thread) {
        d07Var.setExclusiveOwnerThread(thread);
    }

    @Override // java.lang.Runnable
    public final void run() {
    }

    public final String toString() {
        return this.a.toString();
    }
}

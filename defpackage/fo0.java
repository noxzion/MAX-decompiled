package defpackage;

import java.util.concurrent.locks.LockSupport;

/* loaded from: classes.dex */
public final class fo0 extends d0 {
    public final Thread a;
    public final t05 b;

    public fo0(hu3 hu3Var, Thread thread, t05 t05Var) {
        super(hu3Var, true, true);
        this.a = thread;
        this.b = t05Var;
    }

    @Override // defpackage.i47
    public final void afterCompletion(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.a;
        if (hhd.f(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}

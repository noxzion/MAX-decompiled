package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class vn1 implements ch7 {
    public final WeakReference a;
    public final un1 b = new un1(this);

    public vn1(sn1 sn1Var) {
        this.a = new WeakReference(sn1Var);
    }

    @Override // defpackage.ch7
    public final void c(Runnable runnable, Executor executor) {
        this.b.c(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        sn1 sn1Var = (sn1) this.a.get();
        boolean zCancel = this.b.cancel(z);
        if (zCancel && sn1Var != null) {
            sn1Var.a = null;
            sn1Var.b = null;
            sn1Var.c.i(null);
        }
        return zCancel;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.b.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.b.a instanceof h3;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.b.isDone();
    }

    public final String toString() {
        return this.b.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.b.get(j, timeUnit);
    }
}

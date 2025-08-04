package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* loaded from: classes.dex */
public final class bs6 implements ch7 {
    public static final bs6 b = new bs6(null);
    public static final fq3 c = new fq3(bs6.class);
    public final Object a;

    public bs6(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.ch7
    public final void c(Runnable runnable, Executor executor) {
        a06.m(executor, "Executor was null.");
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            c.b().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }

    public final String toString() {
        return super.toString() + "[status=SUCCESS, result=[" + this.a + "]]";
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this.a;
    }
}

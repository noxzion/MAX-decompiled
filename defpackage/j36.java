package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class j36 implements ch7 {
    public final ch7 a;
    public sn1 b;

    public j36(ch7 ch7Var) {
        ch7Var.getClass();
        this.a = ch7Var;
    }

    public static j36 a(ch7 ch7Var) {
        return ch7Var instanceof j36 ? (j36) ch7Var : new j36(ch7Var);
    }

    @Override // defpackage.ch7
    public final void c(Runnable runnable, Executor executor) {
        this.a.c(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return this.a.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return this.a.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.a.isDone();
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) {
        return this.a.get(j, timeUnit);
    }

    public j36() {
        this.a = hwf.f(new za6(this));
    }
}

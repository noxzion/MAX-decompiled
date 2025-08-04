package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class lv9 extends AtomicInteger implements xjb, Runnable {
    public final bw9 a;
    public final Object b;

    public lv9(bw9 bw9Var, Object obj) {
        this.a = bw9Var;
        this.b = obj;
    }

    @Override // defpackage.xgd
    public final void clear() {
        lazySet(3);
    }

    @Override // defpackage.xi4
    public final void f() {
        set(3);
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return get() == 3;
    }

    @Override // defpackage.xgd
    public final boolean isEmpty() {
        return get() != 1;
    }

    @Override // defpackage.xgd
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // defpackage.xgd
    public final Object poll() {
        if (get() != 1) {
            return null;
        }
        lazySet(3);
        return this.b;
    }

    @Override // defpackage.yjb
    public final int q(int i) {
        lazySet(1);
        return 1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (get() == 0 && compareAndSet(0, 2)) {
            Object obj = this.b;
            bw9 bw9Var = this.a;
            bw9Var.c(obj);
            if (get() == 2) {
                lazySet(3);
                bw9Var.b();
            }
        }
    }
}

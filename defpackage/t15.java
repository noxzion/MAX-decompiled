package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class t15 extends AtomicReference implements Runnable, xi4 {
    public final bw1 a;
    public final bw1 b;

    public t15(Runnable runnable) {
        super(runnable);
        this.a = new bw1(2);
        this.b = new bw1(2);
    }

    @Override // defpackage.xi4
    public final void f() {
        if (getAndSet(null) != null) {
            bw1 bw1Var = this.a;
            bw1Var.getClass();
            bj4.a(bw1Var);
            bw1 bw1Var2 = this.b;
            bw1Var2.getClass();
            bj4.a(bw1Var2);
        }
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return get() == null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bw1 bw1Var = this.b;
        bw1 bw1Var2 = this.a;
        bj4 bj4Var = bj4.a;
        Runnable runnable = (Runnable) get();
        if (runnable != null) {
            try {
                try {
                    runnable.run();
                    lazySet(null);
                    bw1Var2.lazySet(bj4Var);
                    bw1Var.lazySet(bj4Var);
                } catch (Throwable th) {
                    lazySet(null);
                    bw1Var2.lazySet(bj4Var);
                    bw1Var.lazySet(bj4Var);
                    throw th;
                }
            } catch (Throwable th2) {
                xs7.F(th2);
                throw th2;
            }
        }
    }
}

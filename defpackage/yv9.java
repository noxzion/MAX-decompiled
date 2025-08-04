package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class yv9 extends AtomicReference implements xi4, Runnable {
    public final bw9 a;

    public yv9(bw9 bw9Var) {
        this.a = bw9Var;
    }

    @Override // defpackage.xi4
    public final void f() {
        bj4.a(this);
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return get() == bj4.a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (h()) {
            return;
        }
        bw9 bw9Var = this.a;
        bw9Var.c(0L);
        lazySet(cw4.a);
        bw9Var.b();
    }
}

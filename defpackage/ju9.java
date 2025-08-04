package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class ju9 extends AtomicReference implements xi4, Runnable {
    public final bw9 a;
    public long b;

    public ju9(bw9 bw9Var) {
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
        if (get() != bj4.a) {
            long j = this.b;
            this.b = 1 + j;
            this.a.c(Long.valueOf(j));
        }
    }
}

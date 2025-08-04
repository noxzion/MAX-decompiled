package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class bt9 extends AtomicReference implements Runnable, xi4 {
    public final Object a;
    public final long b;
    public final ct9 c;
    public final AtomicBoolean o = new AtomicBoolean();

    public bt9(Object obj, long j, ct9 ct9Var) {
        this.a = obj;
        this.b = j;
        this.c = ct9Var;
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
        if (this.o.compareAndSet(false, true)) {
            ct9 ct9Var = this.c;
            long j = this.b;
            Object obj = this.a;
            if (j == ct9Var.Z) {
                ct9Var.a.c(obj);
                bj4.a(this);
            }
        }
    }
}

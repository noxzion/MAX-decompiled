package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class pu9 extends AtomicReference implements xi4 {
    public final bw9 a;

    public pu9(bw9 bw9Var, qu9 qu9Var) {
        this.a = bw9Var;
        lazySet(qu9Var);
    }

    @Override // defpackage.xi4
    public final void f() {
        qu9 qu9Var = (qu9) getAndSet(null);
        if (qu9Var != null) {
            qu9Var.a(this);
        }
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return get() == null;
    }
}

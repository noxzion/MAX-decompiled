package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class k73 extends AtomicReference implements xi4 {
    public final g73 a;

    public k73(g73 g73Var, l73 l73Var) {
        this.a = g73Var;
        lazySet(l73Var);
    }

    @Override // defpackage.xi4
    public final void f() {
        l73 l73Var = (l73) getAndSet(null);
        if (l73Var != null) {
            l73Var.m(this);
        }
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return get() == null;
    }
}

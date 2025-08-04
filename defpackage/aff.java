package defpackage;

import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final class aff extends WeakReference implements xi4 {
    @Override // defpackage.xi4
    public final void f() {
        xi4 xi4Var = (xi4) get();
        if (xi4Var != null) {
            xi4Var.f();
        }
    }

    @Override // defpackage.xi4
    public final boolean h() {
        xi4 xi4Var = (xi4) get();
        return xi4Var == null || xi4Var.h();
    }
}

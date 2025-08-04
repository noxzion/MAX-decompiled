package defpackage;

import kotlinx.coroutines.internal.DispatchedContinuation;

/* loaded from: classes.dex */
public final class uw2 extends t37 {
    public final /* synthetic */ int b;
    public final zv1 c;

    public /* synthetic */ uw2(zv1 zv1Var, int i) {
        this.b = i;
        this.c = zv1Var;
    }

    @Override // defpackage.t37
    public final boolean c() {
        switch (this.b) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    @Override // defpackage.t37
    public final void d(Throwable th) {
        switch (this.b) {
            case 0:
                i47 i47Var = this.a;
                if (i47Var == null) {
                    i47Var = null;
                }
                zv1 zv1Var = this.c;
                Throwable thK = zv1Var.k(i47Var);
                if (!(!zv1Var.r() ? false : ((DispatchedContinuation) zv1Var.a).postponeCancellation$kotlinx_coroutines_core(thK))) {
                    zv1Var.cancel(thK);
                    if (!zv1Var.r()) {
                        zv1Var.h();
                        break;
                    }
                }
                break;
            default:
                i47 i47Var2 = this.a;
                if (i47Var2 == null) {
                    i47Var2 = null;
                }
                Object state$kotlinx_coroutines_core = i47Var2.getState$kotlinx_coroutines_core();
                boolean z = state$kotlinx_coroutines_core instanceof r73;
                zv1 zv1Var2 = this.c;
                if (!z) {
                    zv1Var2.resumeWith(j47.a(state$kotlinx_coroutines_core));
                    break;
                } else {
                    zv1Var2.resumeWith(new kcc(((r73) state$kotlinx_coroutines_core).a));
                    break;
                }
        }
    }
}

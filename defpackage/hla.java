package defpackage;

import kotlinx.coroutines.internal.MainDispatcherLoader;

/* loaded from: classes.dex */
public final class hla extends ju3 {
    public final hi4 a = new hi4();

    @Override // defpackage.ju3
    /* renamed from: dispatch */
    public final void mo16dispatch(hu3 hu3Var, Runnable runnable) {
        hi4 hi4Var = this.a;
        hi4Var.getClass();
        ha4 ha4Var = oi4.a;
        zr7 immediate = MainDispatcherLoader.dispatcher.getImmediate();
        if (!immediate.isDispatchNeeded(hu3Var)) {
            if (!(hi4Var.b || !hi4Var.a)) {
                if (!hi4Var.d.offer(runnable)) {
                    throw new IllegalStateException("cannot enqueue any more runnables".toString());
                }
                hi4Var.a();
                return;
            }
        }
        immediate.mo16dispatch(hu3Var, new dr1(hi4Var, 29, runnable));
    }

    @Override // defpackage.ju3
    public final boolean isDispatchNeeded(hu3 hu3Var) {
        ha4 ha4Var = oi4.a;
        if (MainDispatcherLoader.dispatcher.getImmediate().isDispatchNeeded(hu3Var)) {
            return true;
        }
        hi4 hi4Var = this.a;
        return !(hi4Var.b || !hi4Var.a);
    }
}

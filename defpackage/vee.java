package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class vee extends zr7 implements hd4 {
    public final uee a;

    public vee(zr7 zr7Var) {
        this.a = new uee(zr7Var);
    }

    @Override // defpackage.hd4
    public final Object delay(long j, Continuation continuation) {
        return iu7.q(this, j, continuation);
    }

    @Override // defpackage.ju3
    /* renamed from: dispatch */
    public final void mo16dispatch(hu3 hu3Var, Runnable runnable) {
        ((ju3) this.a.a()).mo16dispatch(hu3Var, runnable);
    }

    @Override // defpackage.ju3
    public final void dispatchYield(hu3 hu3Var, Runnable runnable) {
        ((ju3) this.a.a()).dispatchYield(hu3Var, runnable);
    }

    @Override // defpackage.zr7
    public final zr7 getImmediate() {
        zr7 immediate;
        Object objA = this.a.a();
        zr7 zr7Var = objA instanceof zr7 ? (zr7) objA : null;
        return (zr7Var == null || (immediate = zr7Var.getImmediate()) == null) ? this : immediate;
    }

    @Override // defpackage.hd4
    public final aj4 invokeOnTimeout(long j, Runnable runnable, hu3 hu3Var) {
        Object objA = this.a.a();
        hd4 hd4Var = objA instanceof hd4 ? (hd4) objA : null;
        if (hd4Var == null) {
            hd4Var = p74.a;
        }
        return hd4Var.invokeOnTimeout(j, runnable, hu3Var);
    }

    @Override // defpackage.ju3
    public final boolean isDispatchNeeded(hu3 hu3Var) {
        return ((ju3) this.a.a()).isDispatchNeeded(hu3Var);
    }

    @Override // defpackage.hd4
    /* renamed from: scheduleResumeAfterDelay */
    public final void mo17scheduleResumeAfterDelay(long j, yv1 yv1Var) {
        Object objA = this.a.a();
        hd4 hd4Var = objA instanceof hd4 ? (hd4) objA : null;
        if (hd4Var == null) {
            hd4Var = p74.a;
        }
        hd4Var.mo17scheduleResumeAfterDelay(j, yv1Var);
    }
}

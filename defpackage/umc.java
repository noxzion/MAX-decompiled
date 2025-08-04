package defpackage;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public abstract class umc extends r15 {
    public final nu3 a;

    public umc(int i, int i2, long j) {
        String str = oee.a;
        this.a = new nu3(i, i2, j);
    }

    @Override // defpackage.ju3
    /* renamed from: dispatch */
    public final void mo16dispatch(hu3 hu3Var, Runnable runnable) {
        nu3.o(this.a, runnable, false, 6);
    }

    @Override // defpackage.ju3
    public final void dispatchYield(hu3 hu3Var, Runnable runnable) {
        nu3.o(this.a, runnable, true, 2);
    }

    @Override // defpackage.r15
    public final Executor n() {
        return this.a;
    }
}

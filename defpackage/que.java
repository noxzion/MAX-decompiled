package defpackage;

import kotlinx.coroutines.internal.LimitedDispatcherKt;

/* loaded from: classes.dex */
public final class que extends ju3 {
    public static final que a = new que();

    @Override // defpackage.ju3
    /* renamed from: dispatch */
    public final void mo16dispatch(hu3 hu3Var, Runnable runnable) {
        ha4 ha4Var = ha4.b;
        ha4Var.a.n(runnable, oee.h, false);
    }

    @Override // defpackage.ju3
    public final void dispatchYield(hu3 hu3Var, Runnable runnable) {
        ha4 ha4Var = ha4.b;
        ha4Var.a.n(runnable, oee.h, true);
    }

    @Override // defpackage.ju3
    public final ju3 limitedParallelism(int i, String str) {
        LimitedDispatcherKt.checkParallelism(i);
        return i >= oee.d ? LimitedDispatcherKt.namedOrThis(this, str) : super.limitedParallelism(i, str);
    }

    @Override // defpackage.ju3
    /* renamed from: toString */
    public final String getName() {
        return "Dispatchers.IO";
    }
}

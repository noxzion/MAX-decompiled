package defpackage;

import kotlinx.coroutines.internal.ContextScope;
import one.me.android.di.ConcurrentComponent;

/* loaded from: classes.dex */
public final class rf9 implements vw9 {
    public static final rf9 a = new rf9();
    public static final ContextScope b = n1g.a(((n3a) ConcurrentComponent.INSTANCE.getDispatchers()).a().limitedParallelism(1, "mytracker").plus(lp.a()));
    public static final hcd c;
    public static final s0c d;

    static {
        hcd hcdVarB = icd.b(1, 0, 2, 2);
        c = hcdVarB;
        d = new s0c(hcdVarB);
    }
}

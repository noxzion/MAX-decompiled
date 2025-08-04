package defpackage;

import com.my.tracker.MyTracker;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class qf9 extends l5e implements i26 {
    public /* synthetic */ long X;

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        qf9 qf9Var = (qf9) n(Long.valueOf(((Number) obj).longValue()), (Continuation) obj2);
        jue jueVar = jue.a;
        qf9Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        qf9 qf9Var = new qf9(2, continuation);
        qf9Var.X = ((Number) obj).longValue();
        return qf9Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        MyTracker.trackLoginEvent(String.valueOf(this.X), null);
        return jue.a;
    }
}

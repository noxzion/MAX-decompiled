package defpackage;

import com.my.tracker.MyTracker;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class pf9 extends l5e implements i26 {
    public /* synthetic */ Object X;

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        pf9 pf9Var = (pf9) n((Long) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        pf9Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        pf9 pf9Var = new pf9(2, continuation);
        pf9Var.X = obj;
        return pf9Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        MyTracker.getTrackerParams().setCustomUserId(String.valueOf(((Long) this.X).longValue()));
        return jue.a;
    }
}

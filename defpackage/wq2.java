package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class wq2 extends l5e implements i26 {
    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        wq2 wq2Var = (wq2) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        wq2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new wq2(2, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        return jue.a;
    }
}

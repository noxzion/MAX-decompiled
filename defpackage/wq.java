package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class wq extends l5e implements i26 {
    public /* synthetic */ Object X;

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        wq wqVar = (wq) n((sg9) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        wqVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        wq wqVar = new wq(2, continuation);
        wqVar.X = obj;
        return wqVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        if (hhd.f((sg9) this.X, v03.b)) {
            lq.c.P1().d();
        }
        return jue.a;
    }
}

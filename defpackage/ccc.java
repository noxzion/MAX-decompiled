package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ccc extends l5e implements i26 {
    public final /* synthetic */ dcc X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ccc(dcc dccVar, Continuation continuation) {
        super(2, continuation);
        this.X = dccVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ccc cccVar = (ccc) n(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2);
        jue jueVar = jue.a;
        cccVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ccc(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        dcc dccVar = this.X;
        udd.q(dccVar.X, "executeTasks");
        o1d.y((luf) dccVar.a.getValue());
        ((zs8) dccVar.b.getValue()).a();
        return jue.a;
    }
}

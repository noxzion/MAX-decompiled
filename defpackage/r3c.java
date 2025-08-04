package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class r3c extends l5e implements i26 {
    public final /* synthetic */ y3c X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3c(y3c y3cVar, Continuation continuation) {
        super(2, continuation);
        this.X = y3cVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        r3c r3cVar = (r3c) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        r3cVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new r3c(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        h3c h3cVar = this.X.c;
        hge hgeVar = new hge(z9a.e);
        h3cVar.getClass();
        taf.o(h3cVar.b, new e3c(hgeVar));
        return jue.a;
    }
}

package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class yid extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ zid Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yid(zid zidVar, Continuation continuation) {
        super(2, continuation);
        this.Y = zidVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        yid yidVar = (yid) n((ez) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        yidVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        yid yidVar = new yid(this.Y, continuation);
        yidVar.X = obj;
        return yidVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        zid.v(this.Y, (ez) this.X);
        return jue.a;
    }
}

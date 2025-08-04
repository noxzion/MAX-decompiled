package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class csa extends l5e implements i26 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ ksa Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public csa(Object obj, Continuation continuation, ksa ksaVar) {
        super(2, continuation);
        this.X = obj;
        this.Y = ksaVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((csa) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new csa(this.X, continuation, this.Y);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        prc prcVar = (prc) this.X;
        int i = prcVar.a;
        ksa ksaVar = this.Y;
        return i == 4 ? ((mta) ksaVar.y0.getValue()).a(prcVar.X, true) : ksa.q(ksaVar, ((qr2) ksaVar.x0.getValue()).a(prcVar.o));
    }
}

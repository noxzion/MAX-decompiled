package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class rp2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ long Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rp2(long j, Continuation continuation) {
        super(2, continuation);
        this.Y = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((rp2) n((i22) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        rp2 rp2Var = new rp2(this.Y, continuation);
        rp2Var.X = obj;
        return rp2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        i22 i22Var = (i22) this.X;
        long j = this.Y;
        long jE = i22Var.e();
        String strP = i22Var.p();
        String strF = i22Var.f(fj0.a, ej0.a);
        if (strF == null) {
            strF = "";
        }
        i22Var.i0();
        return new kta(j, jE, i22Var.B0, strP, strF);
    }
}

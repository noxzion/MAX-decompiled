package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class bn2 extends l5e implements i26 {
    public final /* synthetic */ nn2 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bn2(nn2 nn2Var, Continuation continuation) {
        super(2, continuation);
        this.X = nn2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((bn2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new bn2(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        nn2 nn2Var = this.X;
        i22 i22Var = (i22) nn2Var.Z0.a.getValue();
        jue jueVar = jue.a;
        if (i22Var != null) {
            long j = i22Var.b.a;
            eha ehaVar = (eha) nn2Var.K0.getValue();
            ehaVar.getClass();
            if (j != 0) {
                ehaVar.f(j, e00.STICKER, 0L);
            }
        }
        return jueVar;
    }
}

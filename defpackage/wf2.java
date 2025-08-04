package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class wf2 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ ah2 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wf2(ah2 ah2Var, Continuation continuation) {
        super(2, continuation);
        this.Z = ah2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((wf2) n((qp8) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        wf2 wf2Var = new wf2(this.Z, continuation);
        wf2Var.Y = obj;
        return wf2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            qp8 qp8Var = (qp8) this.Y;
            this.X = 1;
            if (ah2.r(this.Z, qp8Var, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}

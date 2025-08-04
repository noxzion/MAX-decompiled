package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class vr0 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ mw Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vr0(mw mwVar, Continuation continuation) {
        super(2, continuation);
        this.Y = mwVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((vr0) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new vr0(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        int i = 2;
        pu3 pu3Var = pu3.a;
        int i2 = this.X;
        if (i2 == 0) {
            wx3.H(obj);
            mw mwVar = this.Y;
            long j = mwVar.a;
            ck5 ck5Var = new ck5(ez3.J(ez3.Q((hcd) mwVar.j, new djc(new qr0(j, null)), (hcd) mwVar.i), (ju3) mwVar.d), new tr0(mwVar, null));
            bw bwVar = new bw(i, mwVar);
            this.X = 1;
            if (ck5Var.c(bwVar, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}

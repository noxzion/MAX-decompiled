package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class drd extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ pj5 Z;
    public final /* synthetic */ l7c w0;
    public final /* synthetic */ rj5 x0;
    public final /* synthetic */ long y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public drd(pj5 pj5Var, l7c l7cVar, rj5 rj5Var, long j, Continuation continuation) {
        super(2, continuation);
        this.Z = pj5Var;
        this.w0 = l7cVar;
        this.x0 = rj5Var;
        this.y0 = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((drd) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        drd drdVar = new drd(this.Z, this.w0, this.x0, this.y0, continuation);
        drdVar.Y = obj;
        return drdVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            ou3 ou3Var = (ou3) this.Y;
            crd crdVar = new crd(this.w0, this.x0, ou3Var, this.y0);
            this.X = 1;
            if (this.Z.c(crdVar, this) == pu3Var) {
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

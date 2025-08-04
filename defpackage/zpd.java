package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class zpd extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ dqd Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zpd(dqd dqdVar, Continuation continuation) {
        super(2, continuation);
        this.Z = dqdVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((zpd) n((bk3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        zpd zpdVar = new zpd(this.Z, continuation);
        zpdVar.Y = obj;
        return zpdVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            bk3 bk3Var = (bk3) this.Y;
            grd grdVar = this.Z.Z;
            this.X = 1;
            grdVar.setValue(bk3Var);
            if (jueVar == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}

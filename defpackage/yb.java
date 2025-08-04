package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class yb extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ cc Z;
    public final /* synthetic */ t97 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yb(cc ccVar, t97 t97Var, Continuation continuation) {
        super(2, continuation);
        this.Z = ccVar;
        this.w0 = t97Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((yb) n((String) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        yb ybVar = new yb(this.Z, this.w0, continuation);
        ybVar.Y = obj;
        return ybVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            String str = (String) this.Y;
            cc ccVar = this.Z;
            if (str == null || str.length() == 0) {
                hcd hcdVar = ccVar.Y;
                hw4 hw4Var = hw4.a;
                this.X = 1;
                if (hcdVar.a(hw4Var, this) == pu3Var) {
                    return pu3Var;
                }
            } else {
                ju3 ju3VarA = ((n3a) ((pae) this.w0.getValue())).a();
                ru3 ru3Var = ru3.b;
                xb xbVar = new xb(ccVar, str, null);
                k77[] k77VarArr = cc.x0;
                qod qodVarD = xs7.D(ccVar.a, ju3VarA, ru3Var, xbVar);
                ccVar.X.o1(ccVar, cc.x0[0], qodVarD);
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

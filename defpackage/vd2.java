package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class vd2 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ zd2 Z;
    public final /* synthetic */ dt w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vd2(zd2 zd2Var, dt dtVar, Continuation continuation) {
        super(2, continuation);
        this.Z = zd2Var;
        this.w0 = dtVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((vd2) n((rj5) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        vd2 vd2Var = new vd2(this.Z, this.w0, continuation);
        vd2Var.Y = obj;
        return vd2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        rj5 rj5Var;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            rj5Var = (rj5) this.Y;
            pk pkVar = (pk) ((t97) this.Z.i).getValue();
            this.Y = rj5Var;
            this.X = 1;
            obj = ((gy9) pkVar).K(this.w0, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
                return jue.a;
            }
            rj5Var = (rj5) this.Y;
            wx3.H(obj);
        }
        this.Y = null;
        this.X = 2;
        if (rj5Var.a(obj, this) == pu3Var) {
            return pu3Var;
        }
        return jue.a;
    }
}

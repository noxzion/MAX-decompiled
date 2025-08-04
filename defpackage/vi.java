package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class vi extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ gj Z;
    public final /* synthetic */ zb9 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vi(gj gjVar, zb9 zb9Var, Continuation continuation) {
        super(2, continuation);
        this.Z = gjVar;
        this.w0 = zb9Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((vi) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        vi viVar = new vi(this.Z, this.w0, continuation);
        viVar.Y = obj;
        return viVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object kccVar;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        try {
            if (i == 0) {
                wx3.H(obj);
                gj gjVar = this.Z;
                zb9 zb9Var = this.w0;
                pk pkVar = gjVar.a;
                dt dtVar = new dt(8, lp.T(zb9Var));
                this.X = 1;
                obj = ((gy9) pkVar).K(dtVar, this);
                if (obj == pu3Var) {
                    return pu3Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
            }
            kccVar = (ht) obj;
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        if (kccVar instanceof kcc) {
            return null;
        }
        return kccVar;
    }
}

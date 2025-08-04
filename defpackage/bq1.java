package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class bq1 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ cq1 Y;
    public final /* synthetic */ k11 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bq1(cq1 cq1Var, k11 k11Var, Continuation continuation) {
        super(2, continuation);
        this.Y = cq1Var;
        this.Z = k11Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((bq1) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new bq1(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            String str = this.Z.c;
            this.X = 1;
            obj = xs7.U(((n3a) ((pae) this.Y.a.getValue())).b(), new zp1(str, null), this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return obj;
    }
}

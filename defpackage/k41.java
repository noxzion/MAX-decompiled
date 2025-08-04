package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class k41 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ po1 Z;
    public final /* synthetic */ r41 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k41(po1 po1Var, r41 r41Var, Continuation continuation) {
        super(2, continuation);
        this.Z = po1Var;
        this.w0 = r41Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((k41) n((d5b) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        k41 k41Var = new k41(this.Z, this.w0, continuation);
        k41Var.Y = obj;
        return k41Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            d5b d5bVar = (d5b) this.Y;
            j41 j41Var = new j41(d5bVar);
            zw3 zw3Var = (zw3) this.Z.b().getValue();
            if (zw3Var.f && !(zw3Var.j instanceof y55)) {
                ((a5b) d5bVar).n(q31.c);
            }
            r41 r41Var = this.w0;
            r41Var.b.d(j41Var);
            x2 x2Var = new x2(r41Var, 6, j41Var);
            this.X = 1;
            if (at7.d(d5bVar, x2Var, this) == pu3Var) {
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

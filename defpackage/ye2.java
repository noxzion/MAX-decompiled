package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ye2 extends l5e implements i26 {
    public Object X;
    public l05 Y;
    public int Z;
    public final /* synthetic */ gf2 w0;
    public final /* synthetic */ rh8 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ye2(gf2 gf2Var, rh8 rh8Var, Continuation continuation) {
        super(2, continuation);
        this.w0 = gf2Var;
        this.x0 = rh8Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ye2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ye2(this.w0, this.x0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        i22 i22VarV;
        l05 l05Var;
        pu3 pu3Var = pu3.a;
        int i = this.Z;
        jue jueVar = jue.a;
        rh8 rh8Var = this.x0;
        gf2 gf2Var = this.w0;
        if (i == 0) {
            wx3.H(obj);
            k77[] k77VarArr = gf2.V0;
            i22VarV = gf2Var.v();
            if (i22VarV == null) {
                return jueVar;
            }
            long j = rh8Var.j();
            this.X = i22VarV;
            this.Z = 1;
            obj = gf2Var.y(j, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l05Var = this.Y;
                gf2Var = (gf2) this.X;
                wx3.H(obj);
                k77[] k77VarArr2 = gf2.V0;
                gf2Var.getClass();
                taf.o(l05Var, obj);
                return jueVar;
            }
            i22VarV = (i22) this.X;
            wx3.H(obj);
        }
        xm8 xm8Var = (xm8) obj;
        if (xm8Var == null) {
            return jueVar;
        }
        l05 l05Var2 = gf2Var.O0;
        za2 za2Var = (za2) gf2Var.L0.getValue();
        this.X = gf2Var;
        this.Y = l05Var2;
        this.Z = 2;
        obj = za2Var.b(i22VarV, xm8Var, rh8Var, this);
        if (obj == pu3Var) {
            return pu3Var;
        }
        l05Var = l05Var2;
        k77[] k77VarArr22 = gf2.V0;
        gf2Var.getClass();
        taf.o(l05Var, obj);
        return jueVar;
    }
}

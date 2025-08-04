package defpackage;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class zz7 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ i08 Y;
    public final /* synthetic */ Long Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz7(i08 i08Var, Long l, Continuation continuation) {
        super(2, continuation);
        this.Y = i08Var;
        this.Z = l;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((zz7) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new zz7(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object objA;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            b29 b29Var = (b29) this.Y.c.getValue();
            long jLongValue = this.Z.longValue();
            this.X = 1;
            objA = b29Var.a(jLongValue, this);
            if (objA == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    wx3.H(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
            objA = obj;
        }
        vo8 vo8Var = (vo8) objA;
        if (vo8Var == null) {
            return jueVar;
        }
        i08 i08Var = this.Y;
        k77[] k77VarArr = i08.M0;
        pwc pwcVarR = i08Var.r();
        pwcVarR.getClass();
        if (vo8Var.m()) {
            int i2 = 0;
            while (true) {
                jj7 jj7Var = vo8Var.D0;
                if (i2 >= jj7Var.v()) {
                    break;
                }
                mz mzVarE = mk9.e(jj7Var.u(i2), vo8Var.x0, vo8Var.c, null, ((kb5) pwcVarR.i).u());
                if (mzVarE != null) {
                    pwcVarR.r(mzVarE);
                }
                i2++;
            }
        }
        ArrayList arrayListT = pfa.t(this.Y.r());
        this.Y.B0.m(null, arrayListT);
        this.Y.y0 = arrayListT;
        us0 us0Var = this.Y.x0;
        yy7 yy7Var = yy7.a;
        this.X = 2;
        return us0Var.o(yy7Var, this) == pu3Var ? pu3Var : jueVar;
    }
}

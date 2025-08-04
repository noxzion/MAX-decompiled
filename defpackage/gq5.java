package defpackage;

import android.net.Uri;
import java.util.Set;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class gq5 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ rq5 Y;
    public final /* synthetic */ t97 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gq5(rq5 rq5Var, t97 t97Var, Continuation continuation) {
        super(2, continuation);
        this.Y = rq5Var;
        this.Z = t97Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((gq5) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new gq5(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object objK;
        tf3 tf3VarK;
        int i = 1;
        pu3 pu3Var = pu3.a;
        int i2 = this.X;
        if (i2 == 0) {
            wx3.H(obj);
            rq5 rq5Var = this.Y;
            k77[] k77VarArr = rq5.H0;
            bv2 bv2Var = (bv2) rq5Var.Z.getValue();
            long j = this.Y.c;
            this.X = 1;
            objK = ((aw2) bv2Var).k(j, this);
            if (objK == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
            objK = obj;
        }
        i22 i22Var = (i22) objK;
        ep5 ep5Var = this.Y.E0;
        byte b = 0;
        Set set = ep5Var != null ? ep5Var.G0 : null;
        if (set == null) {
            set = qw4.a;
        }
        wp5 wp5Var = new wp5(b == true ? 1 : 0, !set.contains(fr5.o));
        jue jueVar = jue.a;
        if (i22Var == null) {
            this.Y.z0.m(null, p23.B(wp5Var, new sq5(2)));
            return jueVar;
        }
        this.Y.C0.updateAndGet(new g22(i22Var, i));
        rq5 rq5Var2 = this.Y;
        t97 t97Var = this.Z;
        lg7 lg7VarC = hwf.c();
        lg7VarC.add(wp5Var);
        lg7VarC.add(new sq5(536870914));
        rq5Var2.getClass();
        Uri uriT = rq5.t(i22Var);
        long j2 = i22Var.b.a;
        String string = uriT != null ? uriT.toString() : null;
        ((ma2) ((ho2) t97Var.getValue())).getClass();
        i22Var.h0();
        CharSequence charSequence = i22Var.y0;
        long jE = i22Var.e();
        i22Var.i0();
        lg7VarC.add(new tq5(j2, string, charSequence, jE, i22Var.B0, i22Var.U() || ((tf3VarK = i22Var.k()) != null && tf3VarK.u()), -2147483644));
        this.Y.z0.setValue(hwf.a(lg7VarC));
        return jueVar;
    }
}

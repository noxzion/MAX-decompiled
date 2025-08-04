package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class fj3 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ hj3 Y;
    public final /* synthetic */ sr4 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj3(hj3 hj3Var, sr4 sr4Var, Continuation continuation) {
        super(2, continuation);
        this.Y = hj3Var;
        this.Z = sr4Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((fj3) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new fj3(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            hj3 hj3Var = this.Y;
            dn3 dn3Var = (dn3) hj3Var.v.getValue();
            sr4 sr4Var = this.Z;
            String str = sr4Var.c;
            String string = str != null ? h0e.B0(str).toString() : null;
            String str2 = sr4Var.f;
            String string2 = str2 != null ? h0e.B0(str2).toString() : null;
            this.X = 1;
            dn3Var.getClass();
            String name = dn3.class.getName();
            StringBuilder sb = new StringBuilder("rename, id = ");
            long j = hj3Var.n;
            sb.append(j);
            sb.append(" => ");
            sb.append(string);
            sb.append(" ");
            sb.append(string2);
            udd.q(name, sb.toString());
            t97 t97Var = dn3Var.a;
            tf3 tf3VarI = ((di3) t97Var.getValue()).i(j, false);
            if (tf3VarI != null) {
                ii3 ii3Var = (ii3) o23.X(tf3VarI.i());
                ((di3) t97Var.getValue()).c(j, new ai3(string, string2, 1));
                t97 t97Var2 = dn3Var.d;
                ((tt0) t97Var2.getValue()).c(new lp3(j));
                pk pkVar = (pk) dn3Var.c.getValue();
                gy9 gy9Var = (gy9) pkVar;
                gy9.w(gy9Var, new on3(5, ((j2b) gy9Var.z()).a.n(), j, ii3Var != null ? ii3Var.a : null, ii3Var != null ? ii3Var.b : null, string, string2));
                ((nae) dn3Var.b.getValue()).f(hr1.o(j));
                ((tt0) t97Var2.getValue()).c(new lp3(j));
            }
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

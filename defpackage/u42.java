package defpackage;

import java.util.Map;

/* loaded from: classes2.dex */
public final /* synthetic */ class u42 implements of3, iba {
    public final /* synthetic */ long a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public /* synthetic */ u42(t52 t52Var, long j, vo8 vo8Var, long j2) {
        this.c = t52Var;
        this.a = j;
        this.o = vo8Var;
        this.b = j2;
    }

    @Override // defpackage.iba
    public void J(jba jbaVar) {
        if (jbaVar == jba.X) {
            tva tvaVar = (tva) this.c;
            xs7.E(tvaVar.d, ((n3a) tvaVar.b).b(), null, new qva(tvaVar, (i22) this.o, this.a, this.b, null), 2);
        }
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        xm8 xm8Var;
        y52 y52Var = (y52) obj;
        t52 t52Var = (t52) this.c;
        t52Var.getClass();
        if (y52Var.a == 0) {
            y52Var.a = this.a;
        }
        vo8 vo8Var = (vo8) this.o;
        boolean zV = vo8Var.v();
        long j = this.b;
        if (zV) {
            t52Var.R(j, y52Var, vo8Var);
        }
        i62 i62Var = y52Var.n;
        nd4 nd4Var = vo8Var.X0;
        long j2 = nd4Var != null ? nd4Var.a : vo8Var.o;
        md4 md4Var = vo8Var.Y0;
        if (i62Var.c(md4Var) == 0) {
            i62Var.a(new h62(j2, j2), md4Var);
        } else {
            wia wiaVarZ = oyb.z(i62Var.d(md4Var));
            h62 h62Var = (h62) wiaVarZ.b;
            if (h62Var.b < j2) {
                p7 p7VarC = h62Var.c();
                p7VarC.b(j2);
                i62Var.d(md4Var).remove(((Integer) wiaVarZ.a).intValue());
                i62.e(md4Var);
                i62Var.a(p7VarC.a(), md4Var);
            }
        }
        md4 md4Var2 = md4.REGULAR;
        if (md4Var != md4Var2) {
            return;
        }
        i22 i22VarB = t52Var.B(j);
        if (i22VarB != null && (xm8Var = i22VarB.c) != null && xm8Var.a.c < vo8Var.c) {
            t52.l0(y52Var, vo8Var);
        }
        if (i22VarB != null) {
            o62 o62Var = i22VarB.b;
            if (o62Var.x == 0 && o62Var.n.c(md4Var2) == 0) {
                t52Var.u(j, y52Var, 0L);
            }
        }
        if (i22VarB == null || i22VarB.m() >= vo8Var.k() || i22VarB.b.m != 0) {
            return;
        }
        long J = t52Var.J();
        Map mapD = y52Var.d();
        if (((Long) y52Var.d().get(Long.valueOf(J))) != null) {
            mapD.put(Long.valueOf(J), Long.valueOf(vo8Var.k()));
            y52Var.e = mapD;
        }
    }

    public /* synthetic */ u42(tva tvaVar, i22 i22Var, long j, long j2) {
        this.c = tvaVar;
        this.o = i22Var;
        this.a = j;
        this.b = j2;
    }
}

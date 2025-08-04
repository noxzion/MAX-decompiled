package defpackage;

import java.io.Serializable;

/* loaded from: classes2.dex */
public final class bh2 implements Serializable {
    public final uj3 a;
    public final m2b b;
    public final long c;

    public bh2(uj3 uj3Var, m2b m2bVar, long j) {
        this.a = uj3Var;
        this.b = m2bVar;
        this.c = j;
    }

    public static bh2 a(ws8 ws8Var) {
        int iK = jjd.K(ws8Var);
        uj3 uj3VarE = null;
        if (iK == 0) {
            return null;
        }
        m2b m2bVarA = null;
        long J = 0;
        for (int i = 0; i < iK; i++) {
            String strZ0 = ws8Var.z0();
            strZ0.getClass();
            switch (strZ0) {
                case "presence":
                    m2bVarA = m2b.a(ws8Var);
                    break;
                case "readMark":
                    J = jjd.J(ws8Var, 0L);
                    break;
                case "contact":
                    uj3VarE = uj3.e(ws8Var);
                    break;
                default:
                    ws8Var.z();
                    break;
            }
        }
        return new bh2(uj3VarE, m2bVarA, J);
    }
}

package defpackage;

import java.util.LinkedHashMap;

/* loaded from: classes2.dex */
public final class ywc {
    public final LinkedHashMap a;

    public ywc(wwc wwcVar, a27 a27Var, n64 n64Var) {
        sk9 sk9Var = sk9.a;
        ju3 ju3Var = a27Var.a;
        ju3Var.plus(sk9Var);
        this.a = new LinkedHashMap();
        uh uhVar = new uh(wwcVar, 23, pec.a(0, "SELECT * FROM selected_mentions"));
        pj5 pj5VarZ = ez3.z(ez3.J(new djc(new yu3((aec) wwcVar.b, new String[]{"selected_mentions"}, uhVar, null)), ju3Var));
        ju3 ju3Var2 = n64Var.a;
        ez3.N(new ck5(ez3.J(pj5VarZ, ju3Var2), new xwc(this, null), 5), n1g.a(ju3Var2));
    }

    public final int a(long j) {
        int i;
        vwc vwcVar = (vwc) this.a.get(Long.valueOf(j));
        if (vwcVar == null || (i = vwcVar.b) == 0) {
            return 1;
        }
        return i;
    }
}

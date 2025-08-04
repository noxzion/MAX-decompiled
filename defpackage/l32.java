package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public final class l32 extends lbe {
    public List c;
    public HashMap o;

    public l32(ws8 ws8Var) {
        super(ws8Var);
        if (this.c == null) {
            this.c = Collections.emptyList();
        }
    }

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        if (str.equals("commands")) {
            this.c = jjd.T(ws8Var, new gf6(7));
            return;
        }
        if (!str.equals("contacts")) {
            ws8Var.z();
            return;
        }
        this.o = new HashMap();
        int iK = jjd.K(ws8Var);
        for (int i = 0; i < iK; i++) {
            long jW0 = ws8Var.w0();
            this.o.put(Long.valueOf(jW0), uj3.e(ws8Var));
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        return rf0.g("{commands=", ete.p(this.c), ", contacts=", ete.R(this.o), "}");
    }
}

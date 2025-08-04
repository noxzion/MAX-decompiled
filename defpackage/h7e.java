package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public final class h7e extends lbe {
    public List c;
    public Map o;

    public h7e(ws8 ws8Var) {
        super(ws8Var);
        if (this.c == null) {
            this.c = Collections.emptyList();
        }
        if (this.o == null) {
            this.o = Collections.emptyMap();
        }
    }

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        if (!str.equals("phones")) {
            if (str.equals("contacts")) {
                this.c = zy.c(ws8Var);
                return;
            } else {
                ws8Var.z();
                return;
            }
        }
        this.o = new HashMap();
        int iK = jjd.K(ws8Var);
        for (int i = 0; i < iK; i++) {
            this.o.put(ws8Var.z0(), Long.valueOf(ws8Var.w0()));
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        return rf0.g("{contacts=", ete.p(this.c), ", phones=", ete.R(this.o), "}");
    }
}

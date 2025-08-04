package defpackage;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class tm3 extends lbe {
    public Map c;
    public long o;

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        if (!str.equals("presence")) {
            if (str.equals("time")) {
                this.o = ws8Var.w0();
                return;
            } else {
                ws8Var.z();
                return;
            }
        }
        this.c = new HashMap();
        int iK = jjd.K(ws8Var);
        for (int i = 0; i < iK; i++) {
            this.c.put(Long.valueOf(ws8Var.w0()), m2b.a(ws8Var));
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        return "{presence=" + ete.R(this.c) + ", time=" + this.o + "}";
    }
}

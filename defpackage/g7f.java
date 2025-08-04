package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class g7f extends lbe {
    public long X;
    public Map c;
    public boolean o;

    public g7f(ws8 ws8Var) {
        super(ws8Var);
        if (this.c == null) {
            this.c = Collections.emptyMap();
        }
    }

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        if (str.equals("startTime")) {
            this.X = jjd.J(ws8Var, 0L);
            return;
        }
        if (str.equals("live")) {
            this.o = jjd.E(ws8Var);
            return;
        }
        String strM = jjd.M(ws8Var);
        if (r1g.p(strM)) {
            return;
        }
        if (this.c == null) {
            this.c = new HashMap();
        }
        this.c.put(str, strM);
    }

    @Override // defpackage.eae
    public final String toString() {
        int iR = ete.R(this.c);
        boolean z = this.o;
        long j = this.X;
        StringBuilder sb = new StringBuilder("{urls=");
        sb.append(iR);
        sb.append(", live=");
        sb.append(z);
        sb.append(", startTime=");
        return wn6.k(sb, j, "}");
    }
}

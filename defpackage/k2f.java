package defpackage;

import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class k2f extends lbe {
    public long X;
    public boolean Y;
    public List c;
    public long o;

    public k2f(ws8 ws8Var) {
        super(ws8Var);
        if (this.c == null) {
            this.c = Collections.emptyList();
        }
    }

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        switch (str) {
            case "forwardMarker":
                this.o = jjd.J(ws8Var, 0L);
                break;
            case "hasMore":
                this.Y = jjd.E(ws8Var);
                break;
            case "history":
                this.c = jjd.T(ws8Var, new smc(18));
                break;
            case "backwardMarker":
                this.X = jjd.J(ws8Var, 0L);
                break;
            default:
                ws8Var.z();
                break;
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        int iP = ete.p(this.c);
        long j = this.o;
        long j2 = this.X;
        boolean z = this.Y;
        StringBuilder sb = new StringBuilder("{calls=");
        sb.append(iP);
        sb.append(", forwardMarker=");
        sb.append(j);
        hr1.s(sb, ", backwardMarker=", j2, ", hasMore=");
        return hr1.j(sb, z, "}");
    }
}

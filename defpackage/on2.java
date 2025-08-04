package defpackage;

import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class on2 extends lbe {
    public String X;
    public List c;
    public int o;

    public on2(ws8 ws8Var) {
        super(ws8Var);
        if (this.c == null) {
            this.c = Collections.emptyList();
        }
    }

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        switch (str) {
            case "marker":
                this.X = jjd.M(ws8Var);
                break;
            case "result":
                this.c = zy.f(ws8Var);
                break;
            case "total":
                this.o = ws8Var.v0();
                break;
            default:
                ws8Var.z();
                break;
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        int iP = ete.p(this.c);
        int i = this.o;
        return wn6.l(rf0.i("{result=", iP, ", total=", i, ", marker='"), this.X, "'}");
    }
}

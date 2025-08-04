package defpackage;

import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class c99 extends lbe {
    public int X;
    public List c;
    public long o;

    public c99(ws8 ws8Var) {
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
                this.o = jjd.J(ws8Var, 0L);
                break;
            case "result":
                this.c = zy.f(ws8Var);
                break;
            case "total":
                this.X = jjd.I(ws8Var);
                break;
            default:
                ws8Var.z();
                break;
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        return "{result=" + ete.p(this.c) + ", marker=" + this.o + ", total=" + this.X + "}";
    }
}

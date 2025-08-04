package defpackage;

import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class nq2 extends lbe {
    public List c;
    public long o;

    public nq2(ws8 ws8Var) {
        super(ws8Var);
        if (this.c == null) {
            this.c = Collections.emptyList();
        }
    }

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        if (str.equals("marker")) {
            this.o = ws8Var.w0();
        } else if (str.equals("chats")) {
            this.c = zy.b(ws8Var);
        } else {
            ws8Var.z();
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        return "marker=" + this.o + ", chats=" + ete.p(this.c);
    }
}

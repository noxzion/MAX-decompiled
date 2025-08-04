package defpackage;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public class vh8 extends vb9 {
    public final ijc l = new ijc();

    @Override // defpackage.yh7
    public final void g() {
        Iterator it = this.l.iterator();
        while (true) {
            ejc ejcVar = (ejc) it;
            if (!ejcVar.hasNext()) {
                return;
            } else {
                ((uh8) ((Map.Entry) ejcVar.next()).getValue()).b();
            }
        }
    }

    @Override // defpackage.yh7
    public final void h() {
        Iterator it = this.l.iterator();
        while (true) {
            ejc ejcVar = (ejc) it;
            if (!ejcVar.hasNext()) {
                return;
            }
            uh8 uh8Var = (uh8) ((Map.Entry) ejcVar.next()).getValue();
            uh8Var.a.j(uh8Var);
        }
    }

    public void l(yh7 yh7Var, cw9 cw9Var) {
        if (yh7Var == null) {
            throw new NullPointerException("source cannot be null");
        }
        uh8 uh8Var = new uh8(yh7Var, cw9Var);
        uh8 uh8Var2 = (uh8) this.l.b(yh7Var, uh8Var);
        if (uh8Var2 != null && uh8Var2.b != cw9Var) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        }
        if (uh8Var2 == null && this.c > 0) {
            uh8Var.b();
        }
    }
}

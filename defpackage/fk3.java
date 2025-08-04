package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class fk3 extends lbe {
    public List c;

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        if (str.equals("contacts")) {
            this.c = zy.c(ws8Var);
        } else {
            ws8Var.z();
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        return rf0.f(ete.p(this.c), "{contactInfos=", "}");
    }
}

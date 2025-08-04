package defpackage;

import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class dh2 extends lbe {
    public ArrayList c;
    public long o;

    public dh2(ws8 ws8Var) {
        super(ws8Var);
        this.o = -1L;
        if (this.c == null) {
            this.c = new ArrayList();
        }
    }

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        if (str.equals("marker")) {
            this.o = ws8Var.w0();
            return;
        }
        if (!str.equals("members")) {
            ws8Var.z();
            return;
        }
        int iD = jjd.D(ws8Var);
        this.c = new ArrayList();
        for (int i = 0; i < iD; i++) {
            this.c.add(bh2.a(ws8Var));
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        return "{members=" + ete.p(this.c) + ", marker=" + this.o + "}";
    }
}

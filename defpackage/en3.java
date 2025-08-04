package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class en3 extends lbe {
    public List c;
    public int o;

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        if (!str.equals("result")) {
            if (str.equals("total")) {
                this.o = ws8Var.v0();
                return;
            } else {
                ws8Var.z();
                return;
            }
        }
        int i = zy.a;
        int iD = jjd.D(ws8Var);
        zy zyVar = new zy(iD);
        for (int i2 = 0; i2 < iD; i2++) {
            zyVar.add(gn3.a(ws8Var));
        }
        this.c = zyVar;
    }

    @Override // defpackage.eae
    public final String toString() {
        return rf0.g("{contacts=", ete.p(this.c), ", total=", this.o, "}");
    }
}

package defpackage;

import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class rl9 extends lbe {
    public ArrayList X;
    public ArrayList c;
    public ArrayList o;

    public rl9(ws8 ws8Var) {
        super(ws8Var);
    }

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        ArrayList arrayList;
        int i;
        str.getClass();
        arrayList = null;
        i = 0;
        switch (str) {
            case "phones":
                if (ws8Var.n().a() == 7) {
                    arrayList = new ArrayList();
                    int iS0 = ws8Var.s0();
                    while (i < iS0) {
                        arrayList.add(jjd.M(ws8Var));
                        i++;
                    }
                } else {
                    ws8Var.z();
                }
                this.c = arrayList;
                break;
            case "rindex":
                if (ws8Var.n().a() == 7) {
                    arrayList = new ArrayList();
                    int iS02 = ws8Var.s0();
                    while (i < iS02) {
                        arrayList.add(Integer.valueOf(jjd.I(ws8Var)));
                        i++;
                    }
                } else {
                    ws8Var.z();
                }
                this.o = arrayList;
                break;
            case "ids":
                if (ws8Var.n().a() == 7) {
                    arrayList = new ArrayList();
                    int iS03 = ws8Var.s0();
                    while (i < iS03) {
                        arrayList.add(Long.valueOf(jjd.J(ws8Var, 0L)));
                        i++;
                    }
                } else {
                    ws8Var.z();
                }
                this.X = arrayList;
                break;
            default:
                ws8Var.z();
                break;
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        int iP = ete.p(this.c);
        int iP2 = ete.p(this.o);
        return wn6.j(rf0.i("{phones=", iP, ", rindex=", iP2, ", ids="), ete.p(this.X), "}");
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class qm3 extends lbe {
    public int X;
    public List c;
    public List o;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        List listEmptyList;
        int i;
        List listEmptyList2;
        str.getClass();
        listEmptyList = 0;
        listEmptyList2 = 0;
        i = 0;
        switch (str) {
            case "ids":
                if (ws8Var.n().a() == 7) {
                    listEmptyList = new ArrayList();
                    int iS0 = ws8Var.s0();
                    while (i < iS0) {
                        listEmptyList.add(Long.valueOf(jjd.J(ws8Var, 0L)));
                        i++;
                    }
                } else {
                    ws8Var.z();
                }
                if (listEmptyList == 0) {
                    listEmptyList = Collections.emptyList();
                }
                this.o = listEmptyList;
                break;
            case "urls":
                if (ws8Var.n().a() == 7) {
                    listEmptyList2 = new ArrayList();
                    int iS02 = ws8Var.s0();
                    while (i < iS02) {
                        listEmptyList2.add(jjd.M(ws8Var));
                        i++;
                    }
                } else {
                    ws8Var.z();
                }
                if (listEmptyList2 == 0) {
                    listEmptyList2 = Collections.emptyList();
                }
                this.c = listEmptyList2;
                break;
            case "total":
                this.X = ws8Var.v0();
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
        return wn6.j(rf0.i("{urls=", iP, ", ids=", iP2, ", total="), this.X, "}");
    }
}

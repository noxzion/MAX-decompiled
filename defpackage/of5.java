package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class of5 extends lbe {
    public List c;

    public of5(ws8 ws8Var) {
        super(ws8Var);
        if (this.c == null) {
            this.c = Collections.emptyList();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [pf5] */
    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        if (!str.equals("info")) {
            ws8Var.z();
            return;
        }
        int iD = jjd.D(ws8Var);
        this.c = new ArrayList(iD);
        for (int i = 0; i < iD; i++) {
            List list = this.c;
            int iK = jjd.K(ws8Var);
            String pf5Var = null;
            if (iK != 0) {
                String strM = null;
                long J = 0;
                for (int i2 = 0; i2 < iK; i2++) {
                    String strZ0 = ws8Var.z0();
                    strZ0.getClass();
                    switch (strZ0) {
                        case "fileId":
                            J = jjd.J(ws8Var, 0L);
                            break;
                        case "url":
                            strM = jjd.M(ws8Var);
                            break;
                        case "token":
                            pf5Var = jjd.M(ws8Var);
                            break;
                        default:
                            ws8Var.z();
                            break;
                    }
                }
                pf5Var = new pf5(J, pf5Var, strM);
            }
            list.add(pf5Var);
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        return "{info=" + this.c + "}";
    }
}

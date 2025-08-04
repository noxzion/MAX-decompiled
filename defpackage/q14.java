package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class q14 extends lbe {
    public ii5 c;
    public List o;

    public q14(ws8 ws8Var) {
        super(ws8Var);
        if (this.o == null) {
            this.o = Collections.emptyList();
        }
    }

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        if (str.equals("cmd")) {
            String strM = jjd.M(ws8Var);
            ii5 ii5Var = ii5.e;
            if (strM != null) {
                if (strM.equals("SYNC_CONTACTS")) {
                    ii5Var = ii5.g;
                } else if (strM.equals("SEND_LOG")) {
                    ii5Var = ii5.f;
                }
            }
            this.c = ii5Var;
            return;
        }
        if (!str.equals("args")) {
            ws8Var.z();
            return;
        }
        int iD = jjd.D(ws8Var);
        this.o = new ArrayList(iD);
        for (int i = 0; i < iD; i++) {
            this.o.add(jjd.M(ws8Var));
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        return "{cmd='" + this.c + "', args=" + this.o + "}";
    }
}

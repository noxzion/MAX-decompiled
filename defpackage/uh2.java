package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class uh2 extends lbe {
    public List X;
    public j22 c;
    public ym8 o;

    public uh2(ws8 ws8Var) {
        super(ws8Var);
        if (this.X == null) {
            this.X = Collections.emptyList();
        }
    }

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        int i;
        ArrayList arrayList;
        str.getClass();
        switch (str) {
            case "deletedMessageIds":
                if (ws8Var.n().a() == 7) {
                    arrayList = new ArrayList();
                    int iS0 = ws8Var.s0();
                    for (i = 0; i < iS0; i++) {
                        arrayList.add(Long.valueOf(jjd.J(ws8Var, 0L)));
                    }
                } else {
                    ws8Var.z();
                    arrayList = null;
                }
                this.X = arrayList;
                break;
            case "chat":
                this.c = j22.a(ws8Var);
                break;
            case "message":
                this.o = hhd.H(ws8Var);
                break;
            default:
                ws8Var.z();
                break;
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        j22 j22Var = this.c;
        ym8 ym8Var = this.o;
        int iP = ete.p(this.X);
        StringBuilder sb = new StringBuilder("{chat=");
        sb.append(j22Var);
        sb.append(", message=");
        sb.append(ym8Var);
        sb.append(", deletedMessageIds=");
        return wn6.j(sb, iP, "}");
    }
}

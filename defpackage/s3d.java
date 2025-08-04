package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class s3d extends lbe {
    public List c;

    public s3d(ws8 ws8Var) {
        super(ws8Var);
        if (this.c == null) {
            this.c = Collections.emptyList();
        }
    }

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        if (!str.equals("sessions")) {
            ws8Var.z();
            return;
        }
        int iD = jjd.D(ws8Var);
        this.c = new ArrayList(iD);
        for (int i = 0; i < iD; i++) {
            List list = this.c;
            int iK = jjd.K(ws8Var);
            t1d t1dVar = null;
            if (iK != 0) {
                boolean zU0 = false;
                String strZ0 = null;
                String strZ02 = null;
                String strZ03 = null;
                long jW0 = 0;
                for (int i2 = 0; i2 < iK; i2++) {
                    String strZ04 = ws8Var.z0();
                    strZ04.getClass();
                    switch (strZ04) {
                        case "client":
                            strZ0 = ws8Var.z0();
                            break;
                        case "info":
                            strZ02 = ws8Var.z0();
                            break;
                        case "time":
                            jW0 = ws8Var.w0();
                            break;
                        case "current":
                            zU0 = ws8Var.u0();
                            break;
                        case "location":
                            strZ03 = ws8Var.z0();
                            break;
                        default:
                            ws8Var.z();
                            break;
                    }
                }
                t1dVar = new t1d(jW0, strZ0, strZ02, strZ03, zU0);
            }
            list.add(t1dVar);
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        return rf0.f(ete.p(this.c), "{sessions=", "}");
    }
}

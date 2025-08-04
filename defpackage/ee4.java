package defpackage;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class ee4 {
    public final t97 a;

    public ee4(t97 t97Var) {
        this.a = t97Var;
    }

    public final void a(long j, long j2, List list, boolean z) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            pk pkVar = (pk) this.a.getValue();
            List listO = hr1.o(jLongValue);
            int i = z ? -1 : 0;
            gy9 gy9Var = (gy9) pkVar;
            if (gy9Var.o(j)) {
                sh2 sh2Var = new sh2(((j2b) gy9Var.z()).a.n(), j, j2, 2, listO, ch2.MEMBER, true, i, 0);
                if (i == 0) {
                    gy9.w(gy9Var, sh2Var);
                } else {
                    gy9.v(gy9Var, sh2Var);
                }
            }
        }
    }
}

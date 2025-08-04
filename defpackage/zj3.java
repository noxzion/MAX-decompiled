package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class zj3 {
    public final t97 a;
    public final t97 b;
    public final t97 c;

    public zj3(t97 t97Var, t97 t97Var2, t97 t97Var3) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
    }

    public final void a(wj3 wj3Var, long[] jArr, long j) {
        ((di3) this.b.getValue()).s(wj3Var.c(), jArr);
        List listC = wj3Var.c();
        bs bsVar = new bs(0);
        Iterator it = ((ArrayList) listC).iterator();
        while (it.hasNext()) {
            bsVar.add(Long.valueOf(((uj3) it.next()).a));
        }
        for (long j2 : jArr) {
            bsVar.add(Long.valueOf(j2));
        }
        if (bsVar.isEmpty()) {
            return;
        }
        ((m07) this.c.getValue()).a(bsVar);
        ((tt0) this.a.getValue()).c(new lp3(j, bsVar));
    }
}

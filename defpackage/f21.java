package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class f21 {
    public zq3 a;

    public final zq3 a(Context context, List list, e21 e21Var) {
        zq3 zq3Var = this.a;
        if (zq3Var != null) {
            zq3Var.dismiss();
        }
        zq3 zq3Var2 = new zq3(context);
        zq3Var2.setWidth(a24.X(250 * dh4.c().getDisplayMetrics().density));
        zq3Var2.d = false;
        zq3Var2.f.o1(zq3Var2, zq3.g[0], ck9.e0);
        ArrayList arrayList = new ArrayList(q23.H(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            q7 q7Var = (q7) it.next();
            arrayList.add(new oq3(q7Var.getName(), Integer.valueOf(q7Var.getIcon()), vce.y0, vce.H0, new x2(e21Var, 5, q7Var)));
        }
        zq3Var2.a.a(arrayList, new bk(7, zq3Var2));
        this.a = zq3Var2;
        return zq3Var2;
    }
}

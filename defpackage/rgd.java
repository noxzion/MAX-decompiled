package defpackage;

import android.content.Context;
import android.widget.PopupWindow;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class rgd extends PopupWindow {
    public final List a;
    public final u16 b;

    public rgd(Context context, boolean z, ArrayList arrayList, e98 e98Var) {
        boolean z2;
        this.a = arrayList;
        this.b = e98Var;
        setHeight(-2);
        setWidth(a24.X(250 * dh4.c().getDisplayMetrics().density));
        setElevation(dh4.c().getDisplayMetrics().density * 12.0f);
        boolean z3 = true;
        setOutsideTouchable(true);
        setFocusable(true);
        b1b b1bVar = new b1b(context, z);
        if (arrayList.isEmpty()) {
            z2 = false;
        } else {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((qgd) it.next()).d != null) {
                    z2 = true;
                    break;
                }
            }
            z2 = false;
        }
        for (qgd qgdVar : this.a) {
            a1b a1bVar = new a1b(context, z);
            mge mgeVar = qgdVar.b;
            Integer num = qgdVar.d;
            a1bVar.c(a1bVar, mgeVar, qgdVar.c, num != null ? z3 : false, z2);
            a1bVar.b(num, qgdVar.e);
            a24.Z(a1bVar, 300L, new p7d(this, 4, qgdVar));
            b1bVar.addView(a1bVar, -1, -2);
            z3 = true;
        }
        setContentView(b1bVar);
    }
}

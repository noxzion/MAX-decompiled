package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class sze {
    public final lh6 a;
    public final md4 b;

    public sze(lh6 lh6Var, md4 md4Var) {
        this.a = lh6Var;
        this.b = md4Var;
    }

    public final List a(List list, u16 u16Var, u16 u16Var2, u16 u16Var3, qf3 qf3Var, u16 u16Var4) {
        lh6 lh6Var = this.a;
        if (!lh6Var.e()) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            boolean zN = lh6Var.n(((Number) u16Var.invoke(obj)).longValue());
            if (!zN && u16Var3 != null && this.b.a() && u16Var3.invoke(obj) != ls8.DELAYED_FIRE_ERROR) {
                arrayList.add(u16Var2.invoke(obj));
            }
            if (u16Var4 != null) {
                u16Var4.invoke(obj);
            }
            if (zN) {
                arrayList2.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            udd.q("sze", "items for delete not empty, count = " + arrayList.size());
            qf3Var.accept(arrayList);
        }
        return arrayList2;
    }
}

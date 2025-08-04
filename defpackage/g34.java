package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class g34 {
    public final LinkedHashSet a = new LinkedHashSet(1);

    public static c34 a(g34 g34Var, String str, String[] strArr, Set set, int i, int i2) {
        Set set2 = (i2 & 2) != 0 ? null : set;
        if ((i2 & 4) != 0) {
            i = 2;
        }
        int i3 = i;
        boolean z = (i2 & 8) != 0;
        if (!h0e.s0(str, ':')) {
            throw new IllegalStateException("invalid route ".concat(str).toString());
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str2 : strArr) {
            arrayList.add(str2.toLowerCase(Locale.ROOT));
        }
        c34 c34Var = new c34(am7.d(str.toLowerCase(Locale.ROOT), "max", null), i3, new LinkedHashSet(arrayList), z, set2);
        g34Var.a.add(c34Var);
        return c34Var;
    }
}

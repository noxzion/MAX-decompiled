package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class wp1 {
    public static final t97 a = ez3.O(3, new di1(23));

    public static final boolean a(sgc sgcVar) {
        Object next;
        Object next2;
        t97 t97Var = a;
        Iterator it = ((List) t97Var.getValue()).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (sgcVar.g((String) next) != null) {
                break;
            }
        }
        String str = (String) next;
        if (str == null) {
            Iterator it2 = sgcVar.e().iterator();
            loop1: while (true) {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
                vgc vgcVar = (vgc) next2;
                List<String> list = (List) t97Var.getValue();
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    for (String str2 : list) {
                        String str3 = vgcVar.b;
                        if (str3 != null && h0e.R(str3, str2, false)) {
                            break loop1;
                        }
                    }
                }
            }
            vgc vgcVar2 = (vgc) next2;
            str = vgcVar2 != null ? vgcVar2.b : null;
        }
        if (str != null) {
            sgcVar.D(str);
        }
        return str != null;
    }
}

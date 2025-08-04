package defpackage;

import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public final class z5c implements a2f {
    public final wjb b;
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [duf] */
    /* JADX WARN: Type inference failed for: r6v6, types: [h2d] */
    public z5c(int i, fu1 fu1Var) {
        e07.j("Not a supported video capabilities source: " + i, i == 0 || i == 1);
        yx4 yx4VarO = fu1Var.o();
        xe6 xe6Var = xf4.a;
        f2b f2bVar = new f2b(fu1Var, yx4VarO, xe6Var);
        if (i == 1) {
            ma0 ma0Var = ma0.d;
            f2bVar = new h2d(f2bVar, new ArrayList(ma0.l), Collections.singleton(zq4.d), fu1Var.q(34));
        }
        it4 it4Var = new it4();
        it4Var.c = new HashMap();
        it4Var.a = f2bVar;
        it4Var.b = xe6Var;
        Iterator it = fu1Var.a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            zq4 zq4Var = (zq4) it.next();
            if (Integer.valueOf(zq4Var.a).equals(3) && zq4Var.b == 10) {
                it4Var = new duf(it4Var);
                break;
            }
        }
        this.b = new wjb(fu1Var, it4Var, xe6Var);
        for (zq4 zq4Var2 : fu1Var.a()) {
            lw1 lw1Var = new lw1(new w4g(this.b, zq4Var2));
            if (!new ArrayList(lw1Var.a.keySet()).isEmpty()) {
                this.c.put(zq4Var2, lw1Var);
            }
        }
        fu1Var.c();
    }

    @Override // defpackage.a2f
    public final nb0 a(Size size, zq4 zq4Var) {
        lw1 lw1VarD = d(zq4Var);
        if (lw1VarD == null) {
            return null;
        }
        return lw1VarD.a(size);
    }

    @Override // defpackage.a2f
    public final nb0 b(ma0 ma0Var, zq4 zq4Var) {
        lw1 lw1VarD = d(zq4Var);
        if (lw1VarD == null) {
            return null;
        }
        return lw1VarD.b(ma0Var);
    }

    @Override // defpackage.a2f
    public final ArrayList c(zq4 zq4Var) {
        lw1 lw1VarD = d(zq4Var);
        return lw1VarD == null ? new ArrayList() : new ArrayList(lw1VarD.a.keySet());
    }

    public final lw1 d(zq4 zq4Var) {
        Object next;
        boolean zContains;
        boolean zB = zq4Var.b();
        HashMap map = this.c;
        if (zB) {
            return (lw1) map.get(zq4Var);
        }
        HashMap map2 = this.d;
        if (map2.containsKey(zq4Var)) {
            return (lw1) map2.get(zq4Var);
        }
        Set setKeySet = map.keySet();
        if (zq4Var.b()) {
            zContains = setKeySet.contains(zq4Var);
        } else {
            Iterator it = setKeySet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                zq4 zq4Var2 = (zq4) next;
                e07.p("Fully specified range is not actually fully specified.", zq4Var2.b());
                int i = zq4Var.b;
                if (i == 0 || i == zq4Var2.b) {
                    e07.p("Fully specified range is not actually fully specified.", zq4Var2.b());
                    int i2 = zq4Var.a;
                    if (i2 != 0) {
                        int i3 = zq4Var2.a;
                        if ((i2 == 2 && i3 != 1) || i2 == i3) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            zContains = next != null;
        }
        lw1 lw1Var = zContains ? new lw1(new w4g(this.b, zq4Var)) : null;
        map2.put(zq4Var, lw1Var);
        return lw1Var;
    }
}

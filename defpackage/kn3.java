package defpackage;

import java.text.CollationKey;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class kn3 {
    public final ghd a;
    public final o2b b;
    public final di3 c;
    public final t52 d;
    public final rf4 e;
    public final f3d f;
    public final ConcurrentHashMap g = new ConcurrentHashMap();

    public kn3(g2b g2bVar, o2b o2bVar, di3 di3Var, t52 t52Var, rf4 rf4Var, f3d f3dVar, qmc qmcVar) {
        ghd ghdVar = new ghd(new mv9(1, new zx1(21, g2bVar)).m(qmcVar));
        this.a = ghdVar;
        ghdVar.k(new ex7(1, new ak0(29)));
        this.b = o2bVar;
        this.c = di3Var;
        this.d = t52Var;
        this.e = rf4Var;
        this.f = f3dVar;
    }

    public static int a(tf3 tf3Var, tf3 tf3Var2, Collator collator) {
        CollationKey collationKey = tf3Var.X;
        if (collationKey == null) {
            collationKey = collator.getCollationKey(tf3Var.d().toLowerCase());
            tf3Var.X = collationKey;
        }
        CollationKey collationKey2 = tf3Var2.X;
        if (collationKey2 == null) {
            collationKey2 = collator.getCollationKey(tf3Var2.d().toLowerCase());
            tf3Var2.X = collationKey2;
        }
        boolean z = false;
        boolean z2 = !r1g.p(tf3Var.d()) && Character.isLetter(tf3Var.d().charAt(0));
        if (!r1g.p(tf3Var2.d()) && Character.isLetter(tf3Var2.d().charAt(0))) {
            z = true;
        }
        return (!(z2 && z) && (z2 || z)) ? z2 ? -1 : 1 : collationKey.compareTo(collationKey2);
    }

    public final void b(List list) {
        xm8 xm8Var;
        synchronized (this) {
            try {
                if (this.e.d() && ((h3d) this.f).h == 3) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = this.g.keySet().iterator();
                    while (it.hasNext()) {
                        arrayList.add(this.c.i(((Long) it.next()).longValue(), true));
                    }
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        tf3 tf3Var = (tf3) it2.next();
                        if (!this.g.containsKey(Long.valueOf(tf3Var.n()))) {
                            arrayList.add(tf3Var);
                        }
                    }
                    Collections.sort(arrayList, new jn3(this, this.b.d(), (Collator) this.a.e(), 0));
                    for (int i = 0; i < arrayList.size(); i++) {
                        this.g.put(Long.valueOf(((tf3) arrayList.get(i)).n()), Integer.valueOf(i));
                    }
                }
            } finally {
            }
        }
        xb9 xb9Var = new xb9(6);
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            tf3 tf3Var2 = (tf3) it3.next();
            i22 i22VarE = this.d.E(tf3Var2.n());
            long jL = (i22VarE == null || (xm8Var = i22VarE.c) == null || xm8Var.a.v()) ? 0L : i22VarE.l();
            if (jL != 0) {
                xb9Var.d(tf3Var2.n(), -jL);
            } else {
                xb9Var.d(tf3Var2.n(), ((Integer) this.g.get(Long.valueOf(tf3Var2.n()))) != null ? r3.intValue() : 0L);
            }
        }
        list.sort(new i63(1, xb9Var));
    }

    public final void c(ArrayList arrayList, u16 u16Var) {
        Collections.sort(arrayList, new jn3(this, u16Var, new HashMap(), 1));
    }
}

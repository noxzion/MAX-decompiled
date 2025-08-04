package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public final class m07 {
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 d;

    public m07(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
        this.d = t97Var4;
    }

    public final void a(Collection collection) {
        if (collection.isEmpty()) {
            return;
        }
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "m07", wn6.h(collection.size(), "invalidateChatsInternal, contactsIds.size() = "), null);
        }
        List<i22> listD = ((t52) this.a.getValue()).D(t52.I);
        n1b n1bVar = (n1b) this.c.getValue();
        t52 t52Var = (t52) this.a.getValue();
        n1bVar.getClass();
        bs bsVar = new bs(collection);
        udd.p("n1b", "invalidatePreprocessedDataByContacts, contactIds = %d", Integer.valueOf(bsVar.c));
        ArrayList arrayList = new ArrayList();
        bs bsVar2 = new bs(0);
        Iterator it = n1bVar.c.entrySet().iterator();
        while (it.hasNext()) {
            o1b o1bVar = (o1b) ((Map.Entry) it.next()).getValue();
            boolean zContains = bsVar.contains(Long.valueOf(o1bVar.d.Y));
            vo8 vo8Var = o1bVar.d;
            if (zContains) {
                arrayList.add(vo8Var);
                bsVar2.add(Long.valueOf(vo8Var.b));
            }
            vo8 vo8Var2 = vo8Var.G0;
            if (vo8Var2 != null && bsVar.contains(Long.valueOf(vo8Var2.Y))) {
                arrayList.add(vo8Var);
                bsVar2.add(Long.valueOf(vo8Var.b));
            }
            t00 t00VarF = vo8Var.f();
            if (t00VarF != null) {
                if (!bsVar.contains(Long.valueOf(t00VarF.b))) {
                    Iterator it2 = t00VarF.c.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (bsVar.contains((Long) it2.next())) {
                            arrayList.add(vo8Var);
                            bsVar2.add(Long.valueOf(vo8Var.b));
                            break;
                        }
                    }
                } else {
                    arrayList.add(vo8Var);
                    bsVar2.add(Long.valueOf(vo8Var.b));
                }
            }
        }
        udd.p("n1b", "invalidated messages count = %d", Integer.valueOf(arrayList.size()));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            vo8 vo8Var3 = (vo8) it3.next();
            i22 i22VarB = t52Var.B(vo8Var3.x0);
            if (i22VarB == null) {
                udd.T("n1b", "don't create and put preprocessed data, because chat is null", new Object[0]);
            } else {
                n1bVar.b(i22VarB, vo8Var3);
                n1bVar = n1bVar;
                n1bVar.a.c(new ove(vo8Var3.x0, vo8Var3.b, 0));
            }
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(bsVar2);
        zb9 zb9Var = new zb9((Object) null);
        for (i22 i22Var : listD) {
            ArrayList arrayListI = i22Var.i();
            bs bsVar3 = new bs(0);
            Iterator it4 = arrayListI.iterator();
            while (it4.hasNext()) {
                bsVar3.add(Long.valueOf(((tf3) it4.next()).n()));
            }
            if (!Collections.disjoint(collection, bsVar3)) {
                zb9Var.a(i22Var.b.a);
                i22Var.l0((di3) this.b.getValue());
            }
            xm8 xm8Var = i22Var.c;
            if (xm8Var != null && setUnmodifiableSet.contains(Long.valueOf(xm8Var.a.b))) {
                ((t52) this.a.getValue()).k0(i22Var.a, i22Var.c.a, true);
                zb9Var.a(i22Var.b.a);
            }
        }
        if (zb9Var.j()) {
            ((p7a) this.d.getValue()).g(zb9Var);
        }
    }
}

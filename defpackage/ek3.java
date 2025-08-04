package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import me.leolin.shortcutbadger.impl.NewHtcHomeBadger;

/* loaded from: classes2.dex */
public final class ek3 extends ol implements qce {
    public final int X;
    public final int o;

    public ek3(long j, int i) {
        super(j);
        this.o = i;
        this.X = 40;
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) {
        List<uj3> listEmptyList;
        RuntimeException runtimeException;
        List list;
        List list2 = ((fk3) lbeVar).c;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            listEmptyList = Collections.emptyList();
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                try {
                    if (((uj3) obj) != sj3.E0) {
                        arrayList.add(obj);
                    }
                } finally {
                }
            }
            listEmptyList = arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (uj3 uj3Var : listEmptyList) {
            if (n().g(uj3Var.a)) {
                arrayList2.add(uj3Var);
            } else {
                arrayList3.add(uj3Var);
            }
        }
        n().t(arrayList2, mi3.a);
        n().t(arrayList3, mi3.b);
        tt0 tt0VarL = l();
        if (listEmptyList.isEmpty()) {
            list = hw4.a;
        } else {
            ArrayList arrayList4 = new ArrayList(listEmptyList.size());
            Iterator it = listEmptyList.iterator();
            while (it.hasNext()) {
                try {
                    arrayList4.add(Long.valueOf(((uj3) it.next()).a));
                } finally {
                }
            }
            list = arrayList4;
        }
        tt0VarL.c(new ik3(this.o, this.a, list));
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        boolean z = uaeVar instanceof lae;
        long j = this.a;
        if (z) {
            l().c(new jh0(j, uaeVar));
            return;
        }
        l().c(new ik3(this.o, j, hw4.a));
    }

    @Override // defpackage.ol
    public final ibe i() {
        pn2 pn2Var = new pn2((dfa) null, 7);
        pn2Var.s("status", "BLOCKED");
        int i = this.o;
        if (i > 0) {
            pn2Var.g(i, "from");
        }
        int i2 = this.X;
        if (i2 > 0) {
            pn2Var.g(i2, NewHtcHomeBadger.COUNT);
        }
        return pn2Var;
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class mm9 {
    public final tt0 a;
    public final nj4 b;
    public final nj4 c;
    public final nj4 d;

    public mm9(tt0 tt0Var, nj4 nj4Var, nj4 nj4Var2, nj4 nj4Var3) {
        this.a = tt0Var;
        this.b = nj4Var;
        this.c = nj4Var2;
        this.d = nj4Var3;
    }

    public static void a(i22 i22Var, p7a p7aVar) {
        o62 o62Var = i22Var.b;
        int i = o62Var.m;
        long j = o62Var.a;
        if (i > 0) {
            p7aVar.f(j);
        } else {
            p7aVar.a(j);
        }
    }

    public final void b(i22 i22Var, Collection collection, md4 md4Var) {
        RuntimeException runtimeException;
        udd.p("mm9", "onNotifMsgDelete, %s", md4Var.name());
        if (i22Var == null) {
            return;
        }
        boolean zA = md4Var.a();
        tt0 tt0Var = this.a;
        nj4 nj4Var = this.c;
        long j = i22Var.a;
        if (zA) {
            ArrayList arrayListK = ((to8) nj4Var.get()).k(j, collection);
            ArrayList arrayList = new ArrayList(arrayListK.size());
            Iterator it = arrayListK.iterator();
            while (it.hasNext()) {
                try {
                    arrayList.add(Long.valueOf(((vo8) it.next()).b));
                } finally {
                }
            }
            to8 to8Var = (to8) nj4Var.get();
            ((hz3) to8Var.a).c.d().o(j, arrayList, ls8.DELETED);
            tt0Var.c(new l89(j, arrayList, md4Var));
            return;
        }
        ArrayList arrayListK2 = ((to8) nj4Var.get()).k(j, collection);
        ArrayList arrayList2 = new ArrayList(arrayListK2.size());
        Iterator it2 = arrayListK2.iterator();
        while (it2.hasNext()) {
            try {
                arrayList2.add(Long.valueOf(((vo8) it2.next()).b));
            } finally {
            }
        }
        ((to8) nj4Var.get()).c(j, arrayList2);
        if (md4Var.b()) {
            ((t52) this.b.get()).v(j);
        }
        tt0Var.c(new l89(j, arrayList2, md4Var));
        if (md4Var.b()) {
            a(i22Var, (p7a) this.d.get());
        }
    }
}

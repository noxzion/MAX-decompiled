package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class l92 {
    public final t52 a;
    public final to8 b;
    public final g2b c;
    public final luf d;
    public final p7a e;
    public final tt0 f;
    public final jee g;
    public final qmc h;

    public l92(t52 t52Var, to8 to8Var, g2b g2bVar, luf lufVar, p7a p7aVar, tt0 tt0Var, jee jeeVar, qmc qmcVar) {
        this.a = t52Var;
        this.b = to8Var;
        this.c = g2bVar;
        this.d = lufVar;
        this.e = p7aVar;
        this.f = tt0Var;
        this.g = jeeVar;
        this.h = qmcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.List] */
    public final void a(long j, long j2, final long j3, final int i, final long j4, final int i2, final long j5, f92 f92Var, final md4 md4Var) {
        ?? arrayList;
        List list;
        t52 t52Var;
        List list2;
        int i3 = 0;
        udd.p("l92", "onChatHistory: chatId=%d, messages from=%s, forward=%d, forwardTime=%d, backward=%d, backwardTime=%d, totalCount=%d, itemType=%s", Long.valueOf(j2), ez3.T(Long.valueOf(j3)), Integer.valueOf(i), Long.valueOf(j4), Integer.valueOf(i2), Long.valueOf(j5), Integer.valueOf(f92Var.c.size()), md4Var.name());
        t52 t52Var2 = this.a;
        i22 i22VarB = t52Var2.B(j2);
        if (i22VarB == null) {
            return;
        }
        o62 o62Var = i22VarB.b;
        udd.p("l92", "onChatHistory, chat create time = %s", ez3.T(Long.valueOf(o62Var.f)));
        int iOrdinal = md4Var.ordinal();
        g2b g2bVar = this.c;
        List<ym8> list3 = f92Var.c;
        long j6 = i22VarB.a;
        if (iOrdinal == 0) {
            if (list3.isEmpty()) {
                arrayList = Collections.emptyList();
            } else {
                arrayList = new ArrayList();
                for (ym8 ym8Var : list3) {
                    List list4 = list3;
                    t52 t52Var3 = t52Var2;
                    if (ym8Var.b >= o62Var.f) {
                        arrayList.add(ym8Var);
                    }
                    list3 = list4;
                    t52Var2 = t52Var3;
                }
            }
            list = list3;
            t52Var = t52Var2;
            List listEmptyList = arrayList.isEmpty() ? Collections.emptyList() : ek8.s(arrayList, new d52(3, this.g.h(0L, una.y0)));
            if (listEmptyList.size() > 0) {
                if (!listEmptyList.isEmpty()) {
                    this.b.g(j6, ((j2b) g2bVar).a.s(), listEmptyList);
                }
                p1d p1dVar = new p1d(j6);
                luf lufVar = this.d;
                lufVar.a(p1dVar);
                lufVar.a(new p1d(j6, md4Var));
                j2b j2bVar = (j2b) g2bVar;
                boolean zL = i22VarB.L(j2bVar.a, j2bVar.c);
                long j7 = o62Var.a;
                if (zL) {
                    udd.p("l92", "onChatHistory: %d is globally muted", Long.valueOf(j7));
                } else {
                    this.e.f(j7);
                }
            }
            list2 = listEmptyList;
        } else {
            if (iOrdinal != 1) {
                throw new IllegalStateException("Unexpected value: " + md4Var);
            }
            sze szeVar = new sze(jk9.x0, md4.DELAYED);
            List listA = list3.isEmpty() ? list3 : szeVar.a(list3, new ljc(11, szeVar), new u1c(25), null, new k92(this, j2, i3), null);
            if (!listA.isEmpty()) {
                this.b.g(j6, ((j2b) g2bVar).a.s(), listA);
            }
            list2 = listA;
            list = list3;
            t52Var = t52Var2;
        }
        final long j8 = i22VarB.a;
        final t52 t52Var4 = t52Var;
        final List list5 = list2;
        List list6 = list;
        List list7 = list2;
        t52Var.h(j8, false, new of3() { // from class: p52
            /* JADX WARN: Removed duplicated region for block: B:21:0x00a3  */
            @Override // defpackage.of3
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void accept(java.lang.Object r25) {
                /*
                    Method dump skipped, instructions count: 313
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.p52.accept(java.lang.Object):void");
            }
        });
        int size = list7.size();
        tt0 tt0Var = this.f;
        if (size <= 0) {
            tt0Var.c(new g92(j, i22VarB.a, j3, j3, list6.size(), md4Var, hw4.a));
            return;
        }
        long j9 = ((ym8) list7.get(0)).b;
        long j10 = ((ym8) list7.get(list7.size() - 1)).b;
        int size2 = list7.size();
        ArrayList arrayList2 = new ArrayList(q23.H(list7, 10));
        Iterator it = list7.iterator();
        while (it.hasNext()) {
            arrayList2.add(Long.valueOf(((ym8) it.next()).a));
        }
        tt0Var.c(new g92(j, i22VarB.a, j9, j10, size2, md4Var, arrayList2));
    }
}

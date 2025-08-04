package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* loaded from: classes2.dex */
public final class jh6 {
    public static final /* synthetic */ k77[] k;
    public final pg6 a;
    public final pz3 b;
    public final pz3 c;
    public final int d;
    public final kh6 e;
    public final Integer f;
    public final boolean g;
    public final zt3 h;
    public final ew i;
    public volatile fh6 j;

    static {
        hc9 hc9Var = new hc9(jh6.class, "historyBounds", "getHistoryBounds()Lru/ok/tamtam/loader/HistoryBounds;");
        m7c.a.getClass();
        k = new k77[]{hc9Var};
    }

    public jh6(pg6 pg6Var, pz3 pz3Var, pz3 pz3Var2, int i, kh6 kh6Var, boolean z, int i2) {
        z = (i2 & 64) != 0 ? true : z;
        this.a = pg6Var;
        this.b = pz3Var;
        this.c = pz3Var2;
        this.d = i;
        this.e = kh6Var;
        this.f = null;
        this.g = z;
        zt3 zt3Var = new zt3();
        this.h = zt3Var;
        this.i = new ew(new r7e(new gz3(19, this)), 4, this);
        zt3Var.add(new qg6());
    }

    public final void a(int i, rg6 rg6Var) {
        this.h.add(i, rg6Var);
    }

    public final void b(rg6 rg6Var) {
        kh6 kh6Var = this.e;
        if (kh6Var != null) {
            kh6Var.c("addHistoryItem " + rg6Var);
        }
        h(Collections.singletonList(rg6Var));
        p();
        s();
        fh6 fh6Var = this.j;
        if (fh6Var != null) {
            fh6Var.k();
        }
    }

    public final void c(Set set) {
        if (set.isEmpty()) {
            return;
        }
        kh6 kh6Var = this.e;
        if (kh6Var != null) {
            kh6Var.c("deleteHistoryItem: " + set.size());
        }
        zt3 zt3Var = this.h;
        ArrayList arrayList = new ArrayList();
        Iterator it = zt3Var.iterator();
        while (true) {
            wt3 wt3Var = (wt3) it;
            if (!wt3Var.hasNext()) {
                break;
            }
            Object next = wt3Var.next();
            if (set.contains(Long.valueOf(((rg6) next).getA()))) {
                arrayList.add(next);
            }
        }
        if (arrayList.isEmpty() || this.h.isEmpty()) {
            return;
        }
        this.h.removeAll(arrayList);
        m(this.h);
        q();
        zt3 zt3Var2 = this.h;
        if (!(zt3Var2 instanceof Collection) || !zt3Var2.isEmpty()) {
            Iterator it2 = zt3Var2.iterator();
            while (true) {
                if (!((wt3) it2).hasNext()) {
                    break;
                }
                if (!(((rg6) r0.next()) instanceof qg6)) {
                    p();
                    s();
                    break;
                }
            }
        }
        fh6 fh6Var = this.j;
        if (fh6Var != null) {
            fh6Var.k();
        }
    }

    public final og6 d() {
        return (og6) this.i.T0(this, k[0]);
    }

    public final ArrayList e() {
        return new ArrayList(this.h);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0092 A[PHI: r7
  0x0092: PHI (r7v8 int) = (r7v1 int), (r7v12 int) binds: [B:37:0x008c, B:39:0x008f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x012f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List f(long r17) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jh6.f(long):java.util.List");
    }

    public final void g(long j, List list, boolean z, boolean z2) {
        List listSingletonList;
        List listI = d().i();
        sg5 sg5VarL = myc.L(new ij4(new es(2, list), 0, new t13(22)), new gh6(0, listI));
        Comparator comparatorC = d().c();
        ArrayList arrayList = new ArrayList();
        myc.T(sg5VarL, arrayList);
        t23.J(arrayList, comparatorC);
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(next);
                while (it.hasNext()) {
                    arrayList2.add(it.next());
                }
                listSingletonList = arrayList2;
            } else {
                listSingletonList = Collections.singletonList(next);
            }
        } else {
            listSingletonList = hw4.a;
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int size = listSingletonList.size();
        for (int i = 0; i < size; i++) {
            rg6 rg6Var = (rg6) listSingletonList.get(i);
            arrayList4.add(rg6Var);
            if (i == listSingletonList.size() - 1 || !hhd.f(swb.m(rg6Var.getC(), listI), swb.m(((rg6) listSingletonList.get(i + 1)).getC(), listI))) {
                arrayList3.add(arrayList4);
                arrayList4 = new ArrayList();
            }
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            if (((List) next2).size() > 0) {
                arrayList5.add(next2);
            }
        }
        ArrayList arrayList6 = new ArrayList(arrayList5);
        if (arrayList6.isEmpty()) {
            return;
        }
        Iterator it3 = arrayList6.iterator();
        while (it3.hasNext()) {
            List list2 = (List) it3.next();
            list2.add(0, new qg6());
            list2.add(list2.size(), new qg6());
        }
        Iterator it4 = arrayList6.iterator();
        while (it4.hasNext()) {
            List list3 = (List) it4.next();
            h(list3);
            o(mt0.l(list3), mt0.v(list3));
        }
        List list4 = (List) o23.V(arrayList6);
        if (z && (!this.h.isEmpty())) {
            rg6 rg6VarV = mt0.v(list4);
            long c = rg6VarV != null ? rg6VarV.getC() : -1L;
            if (c >= 0) {
                yx2 yx2VarM = swb.m(c, listI);
                yx2 yx2VarM2 = swb.m(j, listI);
                if (yx2VarM != null && yx2VarM.equals(yx2VarM2)) {
                    n(j, c);
                }
            }
        }
        List list5 = (List) o23.e0(arrayList6);
        if (z2 && (!this.h.isEmpty())) {
            rg6 rg6VarL = mt0.l(list5);
            long c2 = rg6VarL != null ? rg6VarL.getC() : -1L;
            if (c2 >= 0) {
                yx2 yx2VarM3 = swb.m(c2, listI);
                yx2 yx2VarM4 = swb.m(j, listI);
                if (yx2VarM3 != null && yx2VarM3.equals(yx2VarM4)) {
                    n(c2, j);
                }
            }
        }
        m(this.h);
        p();
        s();
        if (!d().a()) {
            zt3 zt3Var = this.h;
            o(mt0.l(zt3Var), mt0.v(zt3Var));
        }
        fh6 fh6Var = this.j;
        if (fh6Var != null) {
            fh6Var.k();
        }
    }

    public final void h(List list) {
        int iIndexOf;
        int iIndexOf2;
        int i = 0;
        boolean z = (list.isEmpty() ^ true) && (o23.V(list) instanceof qg6);
        boolean z2 = (list.isEmpty() ^ true) && (o23.e0(list) instanceof qg6);
        List<rg6> listU = myc.U(myc.M(myc.L(new es(2, list), new t13(21)), new gw2(18, this)));
        if (listU.isEmpty()) {
            return;
        }
        if (this.h.isEmpty()) {
            this.h.addAll(listU);
        } else {
            Comparator comparatorE = d().e();
            if (this.g) {
                int iA = p23.A(this.h);
                Iterator it = new nv7(listU).iterator();
                while (true) {
                    zcc zccVar = (zcc) it;
                    if (!zccVar.b.hasPrevious()) {
                        break;
                    }
                    rg6 rg6Var = (rg6) zccVar.b.previous();
                    while (iA > 0 && ((this.h.b[iA] instanceof qg6) || comparatorE.compare(Long.valueOf(((rg6) this.h.b[iA]).getC()), Long.valueOf(rg6Var.getC())) > 0)) {
                        iA--;
                    }
                    int i2 = iA + 1;
                    if (this.h.b.length > i2 && (this.h.b[i2] instanceof qg6)) {
                        iA = i2;
                    }
                    a(iA + 1, rg6Var);
                }
            } else {
                for (rg6 rg6Var2 : listU) {
                    while (i < this.h.b.length && ((this.h.b[i] instanceof qg6) || comparatorE.compare(Long.valueOf(((rg6) this.h.b[i]).getC()), Long.valueOf(rg6Var2.getC())) <= 0)) {
                        i++;
                    }
                    a(i, rg6Var2);
                }
            }
        }
        if (z && (iIndexOf2 = this.h.indexOf(o23.V(listU))) > 0) {
            int i3 = iIndexOf2 - 1;
            if (!(this.h.b[i3] instanceof qg6)) {
                a(i3, new qg6());
            }
        }
        if (!z2 || (iIndexOf = this.h.indexOf(o23.e0(listU))) <= 0) {
            return;
        }
        if (iIndexOf == p23.A(this.h) ? o23.e0(this.h) instanceof qg6 : this.h.b[iIndexOf + 1] instanceof qg6) {
            return;
        }
        a(iIndexOf + 1, new qg6());
    }

    public final boolean i(List list, long j, boolean z) {
        int i;
        int i2;
        int i3 = this.d;
        if (z) {
            if (list.isEmpty()) {
                i2 = 0;
            } else {
                Iterator it = list.iterator();
                i2 = 0;
                while (it.hasNext()) {
                    rg6 rg6Var = (rg6) it.next();
                    if (!(rg6Var instanceof qg6) && d().e().compare(Long.valueOf(rg6Var.getC()), Long.valueOf(j)) <= 0 && (i2 = i2 + 1) < 0) {
                        p23.F();
                        throw null;
                    }
                }
            }
            if (i2 < i3) {
                return true;
            }
        } else {
            if (list.isEmpty()) {
                i = 0;
            } else {
                Iterator it2 = list.iterator();
                i = 0;
                while (it2.hasNext()) {
                    rg6 rg6Var2 = (rg6) it2.next();
                    if (!(rg6Var2 instanceof qg6) && d().e().compare(Long.valueOf(rg6Var2.getC()), Long.valueOf(j)) >= 0 && (i = i + 1) < 0) {
                        p23.F();
                        throw null;
                    }
                }
            }
            if (i < i3) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0170  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(defpackage.pz3 r28, long r29, boolean r31, boolean r32, boolean r33) {
        /*
            Method dump skipped, instructions count: 432
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jh6.j(pz3, long, boolean, boolean, boolean):void");
    }

    public final void k(pz3 pz3Var, long j, boolean z, boolean z2) {
        j(pz3Var, j, z, z2, true);
        if (this.h.isEmpty() || (this.h.b.length == 1 && (o23.X(this.h) instanceof qg6))) {
            this.h.clear();
            fh6 fh6Var = this.j;
            if (fh6Var != null) {
                fh6Var.k();
            }
        }
    }

    public final void l(long j) {
        int iA;
        int i = 0;
        kh6 kh6Var = this.e;
        if (kh6Var != null) {
            kh6Var.c("loadEmptyChunksData: " + kh6.b(j));
        }
        List listH = this.b.h(j, null, Integer.MAX_VALUE, Integer.MAX_VALUE, Long.MIN_VALUE, Long.MAX_VALUE);
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listH) {
            if (hashSet.add(Long.valueOf(((rg6) obj).getA()))) {
                arrayList.add(obj);
            }
        }
        h(o23.m0(arrayList, gp0.d(hh6.a, ih6.a)));
        ArrayList arrayList2 = new ArrayList();
        int iA2 = p23.A(this.h);
        if (iA2 >= 0) {
            int i2 = 0;
            while (true) {
                rg6 rg6Var = (rg6) this.h.b[i];
                if (!(rg6Var instanceof qg6)) {
                    if (i2 != i) {
                        this.h.set(i2, rg6Var);
                    }
                    i2++;
                }
                if (i == iA2) {
                    break;
                } else {
                    i++;
                }
            }
            i = i2;
        }
        if (i < this.h.b.length && i <= (iA = p23.A(this.h))) {
            while (true) {
                arrayList2.add(this.h.remove(iA));
                if (iA == i) {
                    break;
                } else {
                    iA--;
                }
            }
        }
        arrayList2.isEmpty();
        fh6 fh6Var = this.j;
        if (fh6Var != null) {
            fh6Var.k();
        }
    }

    public final void m(List list) {
        int size = list.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            }
            if (size > 0 && (list.get(size) instanceof qg6) && (list.get(size - 1) instanceof qg6)) {
            }
        }
    }

    public final void n(long j, long j2) {
        Object obj;
        Object objPrevious;
        zt3 zt3Var = this.h;
        ListIterator listIterator = zt3Var.listIterator(zt3Var.size());
        while (true) {
            obj = null;
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            rg6 rg6Var = (rg6) objPrevious;
            if (!(rg6Var instanceof qg6) && rg6Var.getC() <= j) {
                break;
            }
        }
        rg6 rg6Var2 = (rg6) objPrevious;
        Iterator<E> it = zt3Var.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            rg6 rg6Var3 = (rg6) next;
            if (!(rg6Var3 instanceof qg6) && rg6Var3.getC() >= j2) {
                obj = next;
                break;
            }
        }
        o(rg6Var2, (rg6) obj);
    }

    public final void o(rg6 rg6Var, rg6 rg6Var2) {
        int i;
        if (rg6Var == null || rg6Var2 == null) {
            return;
        }
        Iterator it = this.h.iterator();
        int i2 = 0;
        while (true) {
            wt3 wt3Var = (wt3) it;
            i = -1;
            if (!wt3Var.hasNext()) {
                i2 = -1;
                break;
            }
            rg6 rg6Var3 = (rg6) wt3Var.next();
            if (!(rg6Var3 instanceof qg6) && rg6Var3.getA() == rg6Var.getA()) {
                break;
            } else {
                i2++;
            }
        }
        zt3 zt3Var = this.h;
        ListIterator listIterator = zt3Var.listIterator(zt3Var.b.length);
        while (true) {
            wt3 wt3Var2 = (wt3) listIterator;
            if (!wt3Var2.hasPrevious()) {
                break;
            }
            rg6 rg6Var4 = (rg6) wt3Var2.previous();
            if (!(rg6Var4 instanceof qg6) && rg6Var4.getA() == rg6Var2.getA()) {
                i = wt3Var2.b;
                break;
            }
        }
        if (i2 < 0 || i < 0 || i2 > i) {
            return;
        }
        while (true) {
            if (this.h.b[i] instanceof qg6) {
            }
            if (i == i2) {
                return;
            } else {
                i--;
            }
        }
    }

    public final void p() {
        boolean z;
        long jG = d().g();
        d().getClass();
        zt3 zt3Var = this.h;
        if (jG != -1 && (!(zt3Var instanceof Collection) || !zt3Var.isEmpty())) {
            Iterator it = zt3Var.iterator();
            while (true) {
                wt3 wt3Var = (wt3) it;
                if (!wt3Var.hasNext()) {
                    break;
                }
                rg6 rg6Var = (rg6) wt3Var.next();
                if (!(rg6Var instanceof qg6) && rg6Var.getA() == jG) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
        }
        rg6 rg6Var2 = (rg6) o23.V(zt3Var);
        kh6 kh6Var = this.e;
        if (kh6Var != null) {
            kh6Var.c("UpdateFirstGap: firstItemId=" + jG + ", isLastGap=" + (rg6Var2 instanceof qg6) + ", hasFirstBound=" + z);
        }
        if (z && (rg6Var2 instanceof qg6)) {
        } else {
            if (z || (rg6Var2 instanceof qg6)) {
                return;
            }
            a(0, new qg6());
        }
    }

    public final void q() {
        og6 og6VarD = d();
        this.i.o1(this, k[0], this.a.k());
        zt3 zt3Var = this.h;
        if (!(zt3Var instanceof Collection) || !zt3Var.isEmpty()) {
            Iterator it = zt3Var.iterator();
            while (true) {
                if (!((wt3) it).hasNext()) {
                    break;
                }
                if (!(((rg6) r2.next()) instanceof qg6)) {
                    p();
                    s();
                    break;
                }
            }
        }
        kh6 kh6Var = this.e;
        if (kh6Var == null || gt0.s(og6VarD, d())) {
            return;
        }
        pa2.z(kh6Var, d());
    }

    public final void r(rg6 rg6Var) {
        int iA = p23.A(this.h);
        while (true) {
            if (-1 >= iA) {
                iA = -1;
                break;
            } else if (((rg6) this.h.b[iA]).getA() == rg6Var.getA()) {
                break;
            } else {
                iA--;
            }
        }
        fh6 fh6Var = this.j;
        if (iA < 0) {
            kh6 kh6Var = this.e;
            if (kh6Var != null) {
                kh6Var.c("WARN: updateHistoryItem: could not find history item by id!");
                return;
            }
            return;
        }
        rg6 rg6Var2 = (rg6) o23.Y(iA - 1, this.h);
        boolean z = true;
        rg6 rg6Var3 = (rg6) o23.Y(iA + 1, this.h);
        if ((rg6Var2 == null || d().c().compare(rg6Var2, rg6Var) <= 0) && (rg6Var3 == null || d().c().compare(rg6Var, rg6Var3) >= 0)) {
            z = false;
        }
        if (z) {
            this.h.c(d().c());
        }
        if ((z || fh6Var == null) && fh6Var != null) {
            fh6Var.k();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0043 A[EDGE_INSN: B:31:0x0043->B:17:0x0043 BREAK  A[LOOP:0: B:10:0x0026->B:34:0x0026]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void s() {
        /*
            r8 = this;
            og6 r0 = r8.d()
            long r0 = r0.h()
            og6 r2 = r8.d()
            r2.getClass()
            r2 = -1
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L43
            zt3 r2 = r8.h
            boolean r3 = r2 instanceof java.util.Collection
            if (r3 == 0) goto L22
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto L22
            goto L43
        L22:
            java.util.Iterator r2 = r2.iterator()
        L26:
            r3 = r2
            wt3 r3 = (defpackage.wt3) r3
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L43
            java.lang.Object r3 = r3.next()
            rg6 r3 = (defpackage.rg6) r3
            boolean r4 = r3 instanceof defpackage.qg6
            if (r4 != 0) goto L26
            long r3 = r3.getA()
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 != 0) goto L26
            r2 = 1
            goto L44
        L43:
            r2 = 0
        L44:
            zt3 r3 = r8.h
            java.lang.Object r3 = defpackage.o23.e0(r3)
            rg6 r3 = (defpackage.rg6) r3
            kh6 r4 = r8.e
            if (r4 == 0) goto L73
            boolean r5 = r3 instanceof defpackage.qg6
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "UpdateLastGap: lastItemId="
            r6.<init>(r7)
            r6.append(r0)
            java.lang.String r0 = ", isLastGap="
            r6.append(r0)
            r6.append(r5)
            java.lang.String r0 = ", hasLastBound="
            r6.append(r0)
            r6.append(r2)
            java.lang.String r0 = r6.toString()
            r4.c(r0)
        L73:
            if (r2 == 0) goto L7f
            boolean r0 = r3 instanceof defpackage.qg6
            if (r0 == 0) goto L7f
            zt3 r8 = r8.h
            r8.remove(r3)
            return
        L7f:
            if (r2 != 0) goto L92
            boolean r0 = r3 instanceof defpackage.qg6
            if (r0 != 0) goto L92
            zt3 r0 = r8.h
            java.lang.Object[] r0 = r0.b
            int r0 = r0.length
            qg6 r1 = new qg6
            r1.<init>()
            r8.a(r0, r1)
        L92:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jh6.s():void");
    }
}

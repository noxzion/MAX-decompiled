package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class re4 {
    public boolean a;
    public boolean b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public void a(se4 se4Var, int i, ArrayList arrayList, hic hicVar) {
        lrf lrfVar = se4Var.d;
        if (lrfVar.c == null) {
            gf3 gf3Var = (gf3) this.c;
            if (lrfVar == gf3Var.d || lrfVar == gf3Var.e) {
                return;
            }
            if (hicVar == null) {
                hicVar = new hic();
                hicVar.a = null;
                hicVar.b = new ArrayList();
                hicVar.a = lrfVar;
                arrayList.add(hicVar);
            }
            lrfVar.c = hicVar;
            hicVar.b.add(lrfVar);
            se4 se4Var2 = lrfVar.h;
            Iterator it = se4Var2.k.iterator();
            while (it.hasNext()) {
                pe4 pe4Var = (pe4) it.next();
                if (pe4Var instanceof se4) {
                    a((se4) pe4Var, i, arrayList, hicVar);
                }
            }
            se4 se4Var3 = lrfVar.i;
            Iterator it2 = se4Var3.k.iterator();
            while (it2.hasNext()) {
                pe4 pe4Var2 = (pe4) it2.next();
                if (pe4Var2 instanceof se4) {
                    a((se4) pe4Var2, i, arrayList, hicVar);
                }
            }
            if (i == 1 && (lrfVar instanceof l1f)) {
                Iterator it3 = ((l1f) lrfVar).k.k.iterator();
                while (it3.hasNext()) {
                    pe4 pe4Var3 = (pe4) it3.next();
                    if (pe4Var3 instanceof se4) {
                        a((se4) pe4Var3, i, arrayList, hicVar);
                    }
                }
            }
            Iterator it4 = se4Var2.l.iterator();
            while (it4.hasNext()) {
                a((se4) it4.next(), i, arrayList, hicVar);
            }
            Iterator it5 = se4Var3.l.iterator();
            while (it5.hasNext()) {
                a((se4) it5.next(), i, arrayList, hicVar);
            }
            if (i == 1 && (lrfVar instanceof l1f)) {
                Iterator it6 = ((l1f) lrfVar).k.l.iterator();
                while (it6.hasNext()) {
                    a((se4) it6.next(), i, arrayList, hicVar);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:162:0x0260 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01f9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0008 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0185  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(defpackage.gf3 r17) {
        /*
            Method dump skipped, instructions count: 791
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.re4.b(gf3):void");
    }

    public void c() {
        ArrayList arrayList = (ArrayList) this.e;
        arrayList.clear();
        gf3 gf3Var = (gf3) this.d;
        gf3Var.d.f();
        gf3Var.e.f();
        arrayList.add(gf3Var.d);
        arrayList.add(gf3Var.e);
        Iterator it = gf3Var.q0.iterator();
        HashSet hashSet = null;
        while (it.hasNext()) {
            ff3 ff3Var = (ff3) it.next();
            if (ff3Var instanceof bd6) {
                cd6 cd6Var = new cd6(ff3Var);
                ff3Var.d.f();
                ff3Var.e.f();
                cd6Var.f = ((bd6) ff3Var).u0;
                arrayList.add(cd6Var);
            } else {
                if (ff3Var.x()) {
                    if (ff3Var.b == null) {
                        ff3Var.b = new ky1(ff3Var, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(ff3Var.b);
                } else {
                    arrayList.add(ff3Var.d);
                }
                if (ff3Var.y()) {
                    if (ff3Var.c == null) {
                        ff3Var.c = new ky1(ff3Var, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(ff3Var.c);
                } else {
                    arrayList.add(ff3Var.e);
                }
                if (ff3Var instanceof qf6) {
                    arrayList.add(new pf6(ff3Var));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((lrf) it2.next()).f();
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            lrf lrfVar = (lrf) it3.next();
            if (lrfVar.b != gf3Var) {
                lrfVar.d();
            }
        }
        ArrayList arrayList2 = (ArrayList) this.f;
        arrayList2.clear();
        gf3 gf3Var2 = (gf3) this.c;
        e(gf3Var2.d, 0, arrayList2);
        e(gf3Var2.e, 1, arrayList2);
        this.a = false;
    }

    public int d(gf3 gf3Var, int i) {
        ArrayList arrayList;
        int i2;
        long jMax;
        float f;
        gf3 gf3Var2 = gf3Var;
        ArrayList arrayList2 = (ArrayList) this.f;
        int size = arrayList2.size();
        long j = 0;
        int i3 = 0;
        long jMax2 = 0;
        while (i3 < size) {
            lrf lrfVar = ((hic) arrayList2.get(i3)).a;
            if (!(lrfVar instanceof ky1) ? !(i != 0 ? (lrfVar instanceof l1f) : (lrfVar instanceof ak6)) : ((ky1) lrfVar).f != i) {
                se4 se4Var = (i == 0 ? gf3Var2.d : gf3Var2.e).h;
                se4 se4Var2 = (i == 0 ? gf3Var2.d : gf3Var2.e).i;
                boolean zContains = lrfVar.h.l.contains(se4Var);
                se4 se4Var3 = lrfVar.i;
                boolean zContains2 = se4Var3.l.contains(se4Var2);
                long j2 = lrfVar.j();
                se4 se4Var4 = lrfVar.h;
                if (zContains && zContains2) {
                    long jB = hic.b(se4Var4, j);
                    arrayList = arrayList2;
                    long jA = hic.a(se4Var3, j);
                    long j3 = jB - j2;
                    int i4 = se4Var3.f;
                    i2 = i3;
                    if (j3 >= (-i4)) {
                        j3 += i4;
                    }
                    long j4 = se4Var4.f;
                    long j5 = ((-jA) - j2) - j4;
                    if (j5 >= j4) {
                        j5 -= j4;
                    }
                    ff3 ff3Var = lrfVar.b;
                    if (i == 0) {
                        f = ff3Var.d0;
                    } else if (i == 1) {
                        f = ff3Var.e0;
                    } else {
                        ff3Var.getClass();
                        f = -1.0f;
                    }
                    float f2 = f > 0.0f ? (long) ((j3 / (1.0f - f)) + (j5 / f)) : 0L;
                    jMax = (se4Var4.f + ((((long) ((f2 * f) + 0.5f)) + j2) + ((long) us8.g(1.0f, f, f2, 0.5f)))) - se4Var3.f;
                } else {
                    arrayList = arrayList2;
                    i2 = i3;
                    jMax = zContains ? Math.max(hic.b(se4Var4, se4Var4.f), se4Var4.f + j2) : zContains2 ? Math.max(-hic.a(se4Var3, se4Var3.f), (-se4Var3.f) + j2) : (lrfVar.j() + se4Var4.f) - se4Var3.f;
                }
            } else {
                arrayList = arrayList2;
                jMax = j;
                i2 = i3;
            }
            jMax2 = Math.max(jMax2, jMax);
            i3 = i2 + 1;
            arrayList2 = arrayList;
            gf3Var2 = gf3Var;
            j = 0;
        }
        return (int) jMax2;
    }

    public void e(lrf lrfVar, int i, ArrayList arrayList) {
        se4 se4Var;
        Iterator it = lrfVar.h.k.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            se4Var = lrfVar.i;
            if (!zHasNext) {
                break;
            }
            pe4 pe4Var = (pe4) it.next();
            if (pe4Var instanceof se4) {
                a((se4) pe4Var, i, arrayList, null);
            } else if (pe4Var instanceof lrf) {
                a(((lrf) pe4Var).h, i, arrayList, null);
            }
        }
        Iterator it2 = se4Var.k.iterator();
        while (it2.hasNext()) {
            pe4 pe4Var2 = (pe4) it2.next();
            if (pe4Var2 instanceof se4) {
                a((se4) pe4Var2, i, arrayList, null);
            } else if (pe4Var2 instanceof lrf) {
                a(((lrf) pe4Var2).i, i, arrayList, null);
            }
        }
        if (i == 1) {
            Iterator it3 = ((l1f) lrfVar).k.k.iterator();
            while (it3.hasNext()) {
                pe4 pe4Var3 = (pe4) it3.next();
                if (pe4Var3 instanceof se4) {
                    a((se4) pe4Var3, i, arrayList, null);
                }
            }
        }
    }

    public void f(int i, int i2, int i3, int i4, ff3 ff3Var) {
        sj0 sj0Var = (sj0) this.h;
        sj0Var.b = i;
        sj0Var.d = i3;
        sj0Var.e = i2;
        sj0Var.f = i4;
        ((ghb) this.g).c(ff3Var, sj0Var);
        ff3Var.O(sj0Var.g);
        ff3Var.L(sj0Var.h);
        ff3Var.E = sj0Var.c;
        ff3Var.I(sj0Var.i);
    }

    public void g() {
        lj0 lj0Var;
        Iterator it = ((gf3) this.c).q0.iterator();
        while (it.hasNext()) {
            ff3 ff3Var = (ff3) it.next();
            if (!ff3Var.a) {
                int[] iArr = ff3Var.p0;
                boolean z = false;
                int i = iArr[0];
                int i2 = iArr[1];
                int i3 = ff3Var.r;
                int i4 = ff3Var.s;
                boolean z2 = i == 2 || (i == 3 && i3 == 1);
                if (i2 == 2 || (i2 == 3 && i4 == 1)) {
                    z = true;
                }
                ch4 ch4Var = ff3Var.d.e;
                boolean z3 = ch4Var.j;
                ch4 ch4Var2 = ff3Var.e.e;
                boolean z4 = ch4Var2.j;
                if (z3 && z4) {
                    f(1, ch4Var.g, 1, ch4Var2.g, ff3Var);
                    ff3Var.a = true;
                } else if (z3 && z) {
                    f(1, ch4Var.g, 2, ch4Var2.g, ff3Var);
                    if (i2 == 3) {
                        ff3Var.e.e.m = ff3Var.k();
                    } else {
                        ff3Var.e.e.d(ff3Var.k());
                        ff3Var.a = true;
                    }
                } else if (z4 && z2) {
                    f(2, ch4Var.g, 1, ch4Var2.g, ff3Var);
                    if (i == 3) {
                        ff3Var.d.e.m = ff3Var.q();
                    } else {
                        ff3Var.d.e.d(ff3Var.q());
                        ff3Var.a = true;
                    }
                }
                if (ff3Var.a && (lj0Var = ff3Var.e.l) != null) {
                    lj0Var.d(ff3Var.a0);
                }
            }
        }
    }
}

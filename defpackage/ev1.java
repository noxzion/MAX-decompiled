package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Pair;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.internal.CameraUseCaseAdapter$CameraException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public final class ev1 implements ms1 {
    public final Object A0;
    public boolean B0;
    public ia3 C0;
    public mye D0;
    public nzd E0;
    public final ecc F0;
    public final fcc G0;
    public final fcc H0;
    public final q97 I0;
    public final q97 J0;
    public final w80 X;
    public final ArrayList Y;
    public final ArrayList Z;
    public final hu1 a;
    public final hu1 b;
    public final mn c;
    public final sye o;
    public final ope w0;
    public ybf x0;
    public List y0;
    public final ft1 z0;

    public ev1(hu1 hu1Var, hu1 hu1Var2, fcc fccVar, fcc fccVar2, ope opeVar, mn mnVar, ls1 ls1Var) {
        q97 q97Var = q97.f;
        this.Y = new ArrayList();
        this.Z = new ArrayList();
        this.y0 = Collections.emptyList();
        this.A0 = new Object();
        this.B0 = true;
        this.C0 = null;
        this.a = hu1Var;
        this.b = hu1Var2;
        this.I0 = q97Var;
        this.J0 = q97Var;
        this.w0 = opeVar;
        this.c = mnVar;
        this.o = ls1Var;
        ft1 ft1Var = fccVar.c;
        this.z0 = ft1Var;
        ft1Var.v();
        this.F0 = new ecc(hu1Var.g());
        this.G0 = fccVar;
        this.H0 = fccVar2;
        this.X = t(fccVar, fccVar2);
    }

    public static ArrayList A(ArrayList arrayList, List list) {
        ArrayList arrayList2 = new ArrayList(list);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            mye myeVar = (mye) it.next();
            myeVar.getClass();
            myeVar.m = null;
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                k5f k5fVar = (k5f) it2.next();
                if (myeVar.m(k5fVar.a)) {
                    e07.p(myeVar + " already has effect" + myeVar.m, myeVar.m == null);
                    e07.k(myeVar.m(k5fVar.a));
                    myeVar.m = k5fVar;
                    arrayList2.remove(k5fVar);
                }
            }
        }
        return arrayList2;
    }

    public static Matrix m(Rect rect, Size size) {
        e07.j("Cannot compute viewport crop rects zero sized sensor rect.", rect.width() > 0 && rect.height() > 0);
        RectF rectF = new RectF(rect);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()), rectF, Matrix.ScaleToFit.CENTER);
        matrix.invert(matrix);
        return matrix;
    }

    public static w80 t(fcc fccVar, fcc fccVar2) {
        StringBuilder sb = new StringBuilder();
        sb.append(fccVar.a.d());
        sb.append(fccVar2 == null ? "" : fccVar2.a.d());
        return new w80(sb.toString(), ((ht1) fccVar.c).a);
    }

    public static HashMap u(ArrayList arrayList, sye syeVar, sye syeVar2) {
        pye pyeVarF;
        HashMap map = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            mye myeVar = (mye) it.next();
            if (myeVar instanceof nzd) {
                nzd nzdVar = (nzd) myeVar;
                pye pyeVarF2 = new hp6(2).b().f(false, syeVar);
                if (pyeVarF2 == null) {
                    pyeVarF = null;
                } else {
                    fc9 fc9VarE = fc9.e(pyeVarF2);
                    fc9VarE.a.remove(gde.d0);
                    pyeVarF = ((e3) nzdVar.l(fc9VarE)).r();
                }
            } else {
                pyeVarF = myeVar.f(false, syeVar);
            }
            pye pyeVarF3 = myeVar.f(true, syeVar2);
            dv1 dv1Var = new dv1();
            dv1Var.a = pyeVarF;
            dv1Var.b = pyeVarF3;
            map.put(myeVar, dv1Var);
        }
        return map;
    }

    public static boolean y(va0 va0Var, c2d c2dVar) {
        ia3 ia3Var = c2dVar.g.b;
        ia3 ia3Var2 = va0Var.d;
        if (ia3Var2.f().size() != c2dVar.g.b.f().size()) {
            return true;
        }
        for (z80 z80Var : ia3Var2.f()) {
            if (!ia3Var.l(z80Var) || !Objects.equals(ia3Var.h(z80Var), ia3Var2.h(z80Var))) {
                return true;
            }
        }
        return false;
    }

    public final void B(LinkedHashSet linkedHashSet, boolean z, boolean z2) {
        int i;
        HashMap map;
        va0 va0Var;
        ia3 ia3Var;
        int i2;
        boolean z3;
        synchronized (this.A0) {
            x();
            synchronized (this.A0) {
                try {
                    if (!this.y0.isEmpty()) {
                        Iterator it = linkedHashSet.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z3 = false;
                                break;
                            }
                            mye myeVar = (mye) it.next();
                            if (myeVar instanceof bq6) {
                                pye pyeVar = myeVar.f;
                                z80 z80Var = cq6.Y;
                                if (pyeVar.l(z80Var)) {
                                    Integer num = (Integer) pyeVar.h(z80Var);
                                    num.getClass();
                                    if (num.intValue() == 1) {
                                        z3 = true;
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        if (z3) {
                            throw new IllegalArgumentException("Ultra HDR image capture does not support for use with CameraEffect.");
                        }
                    }
                } finally {
                }
            }
            if (!z) {
                x();
            }
            nzd nzdVarR = r(linkedHashSet, z);
            mye myeVarI = i(linkedHashSet, nzdVarR);
            ArrayList arrayList = new ArrayList(linkedHashSet);
            if (myeVarI != null) {
                arrayList.add(myeVarI);
            }
            if (nzdVarR != null) {
                arrayList.add(nzdVarR);
                arrayList.removeAll(nzdVarR.q.a);
            }
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList2.removeAll(this.Z);
            ArrayList arrayList3 = new ArrayList(arrayList);
            arrayList3.retainAll(this.Z);
            ArrayList arrayList4 = new ArrayList(this.Z);
            arrayList4.removeAll(arrayList);
            HashMap mapU = u(arrayList2, (sye) this.z0.d(ft1.g, sye.a), this.o);
            Map mapEmptyMap = Collections.emptyMap();
            try {
            } catch (IllegalArgumentException e) {
                e = e;
            }
            try {
                synchronized (this.A0) {
                    try {
                        i = this.w0.b == 2 ? 1 : 0;
                    } finally {
                        th = th;
                        while (true) {
                            try {
                            } catch (Throwable th) {
                                th = th;
                            }
                        }
                    }
                }
                HashMap map2 = mapU;
                HashMap mapQ = q(i, this.a.p(), arrayList2, arrayList3, map2);
                if (this.b != null) {
                    synchronized (this.A0) {
                        try {
                            i2 = this.w0.b == 2 ? 1 : 0;
                        } finally {
                        }
                    }
                    hu1 hu1Var = this.b;
                    Objects.requireNonNull(hu1Var);
                    map = mapQ;
                    mapEmptyMap = q(i2, hu1Var.p(), arrayList2, arrayList3, map2);
                } else {
                    map = mapQ;
                }
                Map map3 = mapEmptyMap;
                C(map, arrayList);
                ArrayList arrayListA = A(arrayList, this.y0);
                ArrayList arrayList5 = new ArrayList(linkedHashSet);
                arrayList5.removeAll(arrayList);
                ArrayList arrayListA2 = A(arrayList5, arrayListA);
                if (arrayListA2.size() > 0) {
                    arrayListA2.toString();
                }
                Iterator it2 = arrayList4.iterator();
                while (it2.hasNext()) {
                    ((mye) it2.next()).D(this.a);
                }
                this.a.l(arrayList4);
                if (this.b != null) {
                    Iterator it3 = arrayList4.iterator();
                    while (it3.hasNext()) {
                        mye myeVar2 = (mye) it3.next();
                        hu1 hu1Var2 = this.b;
                        Objects.requireNonNull(hu1Var2);
                        myeVar2.D(hu1Var2);
                    }
                    hu1 hu1Var3 = this.b;
                    Objects.requireNonNull(hu1Var3);
                    hu1Var3.l(arrayList4);
                }
                if (arrayList4.isEmpty()) {
                    Iterator it4 = arrayList3.iterator();
                    while (it4.hasNext()) {
                        mye myeVar3 = (mye) it4.next();
                        if (map.containsKey(myeVar3) && (ia3Var = (va0Var = (va0) map.get(myeVar3)).d) != null && y(va0Var, myeVar3.n)) {
                            myeVar3.g = myeVar3.x(ia3Var);
                            if (this.B0) {
                                this.a.i(myeVar3);
                                hu1 hu1Var4 = this.b;
                                if (hu1Var4 != null) {
                                    hu1Var4.i(myeVar3);
                                }
                            }
                        }
                    }
                }
                Iterator it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    mye myeVar4 = (mye) it5.next();
                    HashMap map4 = map2;
                    dv1 dv1Var = (dv1) map4.get(myeVar4);
                    Objects.requireNonNull(dv1Var);
                    hu1 hu1Var5 = this.b;
                    if (hu1Var5 != null) {
                        myeVar4.a(this.a, hu1Var5, dv1Var.a, dv1Var.b);
                        va0 va0Var2 = (va0) map.get(myeVar4);
                        va0Var2.getClass();
                        myeVar4.g = myeVar4.y(va0Var2, (va0) map3.get(myeVar4));
                    } else {
                        myeVar4.a(this.a, null, dv1Var.a, dv1Var.b);
                        va0 va0Var3 = (va0) map.get(myeVar4);
                        va0Var3.getClass();
                        myeVar4.g = myeVar4.y(va0Var3, null);
                    }
                    map2 = map4;
                }
                if (this.B0) {
                    this.a.k(arrayList2);
                    hu1 hu1Var6 = this.b;
                    if (hu1Var6 != null) {
                        hu1Var6.k(arrayList2);
                    }
                }
                Iterator it6 = arrayList2.iterator();
                while (it6.hasNext()) {
                    ((mye) it6.next()).r();
                }
                this.Y.clear();
                this.Y.addAll(linkedHashSet);
                this.Z.clear();
                this.Z.addAll(arrayList);
                this.D0 = myeVarI;
                this.E0 = nzdVarR;
            } catch (IllegalArgumentException e2) {
                e = e2;
                if (!z) {
                    x();
                    if (this.w0.b != 2) {
                        B(linkedHashSet, true, z2);
                        return;
                    }
                }
                throw e;
            }
        }
    }

    public final void C(HashMap map, ArrayList arrayList) {
        synchronized (this.A0) {
            try {
                if (this.x0 != null && !arrayList.isEmpty()) {
                    boolean z = this.a.p().g() == 0;
                    Rect rectE = this.a.g().e();
                    Rational rational = this.x0.b;
                    int iL = this.a.p().l(this.x0.c);
                    ybf ybfVar = this.x0;
                    HashMap mapI = udd.i(rectE, z, rational, iL, ybfVar.a, ybfVar.d, map);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        mye myeVar = (mye) it.next();
                        Rect rect = (Rect) mapI.get(myeVar);
                        rect.getClass();
                        myeVar.C(rect);
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    mye myeVar2 = (mye) it2.next();
                    Rect rectE2 = this.a.g().e();
                    va0 va0Var = (va0) map.get(myeVar2);
                    va0Var.getClass();
                    myeVar2.A(m(rectE2, va0Var.a));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ms1
    public final fu1 a() {
        return this.G0;
    }

    public final void c(List list) {
        synchronized (this.A0) {
            try {
                this.a.b(this.z0);
                hu1 hu1Var = this.b;
                if (hu1Var != null) {
                    hu1Var.b(this.z0);
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet(this.Y);
                linkedHashSet.addAll(list);
                try {
                    hu1 hu1Var2 = this.b;
                    B(linkedHashSet, hu1Var2 != null, hu1Var2 != null);
                } catch (IllegalArgumentException e) {
                    throw new CameraUseCaseAdapter$CameraException(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        synchronized (this.A0) {
            try {
                if (!this.B0) {
                    if (!this.Z.isEmpty()) {
                        this.a.b(this.z0);
                        hu1 hu1Var = this.b;
                        if (hu1Var != null) {
                            hu1Var.b(this.z0);
                        }
                    }
                    this.a.k(this.Z);
                    hu1 hu1Var2 = this.b;
                    if (hu1Var2 != null) {
                        hu1Var2.k(this.Z);
                    }
                    synchronized (this.A0) {
                        try {
                            if (this.C0 != null) {
                                this.a.g().c(this.C0);
                            }
                        } finally {
                        }
                    }
                    Iterator it = this.Z.iterator();
                    while (it.hasNext()) {
                        ((mye) it.next()).r();
                    }
                    this.B0 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.mye i(java.util.LinkedHashSet r8, defpackage.nzd r9) {
        /*
            Method dump skipped, instructions count: 204
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ev1.i(java.util.LinkedHashSet, nzd):mye");
    }

    public final HashMap q(int i, fu1 fu1Var, ArrayList arrayList, ArrayList arrayList2, HashMap map) {
        mn mnVar;
        Rect rectE;
        boolean z;
        boolean z2;
        ArrayList arrayList3 = new ArrayList();
        String strD = fu1Var.d();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        Iterator it = arrayList2.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            mnVar = this.c;
            if (!zHasNext) {
                break;
            }
            mye myeVar = (mye) it.next();
            int inputFormat = myeVar.f.getInputFormat();
            va0 va0Var = myeVar.g;
            Size size = va0Var != null ? va0Var.a : null;
            h4e h4eVar = (h4e) ((HashMap) mnVar.b).get(strD);
            xa0 xa0VarB = h4eVar != null ? xa0.b(i, inputFormat, size, h4eVar.i(inputFormat)) : null;
            int inputFormat2 = myeVar.f.getInputFormat();
            va0 va0Var2 = myeVar.g;
            Size size2 = va0Var2 != null ? va0Var2.a : null;
            va0Var2.getClass();
            k80 k80Var = new k80(xa0VarB, inputFormat2, size2, va0Var2.b, nzd.J(myeVar), myeVar.g.d, (Range) myeVar.f.d(pye.p0, null));
            arrayList3.add(k80Var);
            map3.put(k80Var, myeVar);
            map2.put(myeVar, myeVar.g);
        }
        if (!arrayList.isEmpty()) {
            HashMap map4 = new HashMap();
            HashMap map5 = new HashMap();
            try {
                rectE = this.a.g().e();
            } catch (NullPointerException unused) {
                rectE = null;
            }
            jg8 jg8Var = new jg8(fu1Var, rectE != null ? hqe.e(rectE) : null);
            Iterator it2 = arrayList.iterator();
            loop1: while (true) {
                z = false;
                while (it2.hasNext()) {
                    mye myeVar2 = (mye) it2.next();
                    dv1 dv1Var = (dv1) map.get(myeVar2);
                    pye pyeVarO = myeVar2.o(fu1Var, dv1Var.a, dv1Var.b);
                    map4.put(pyeVarO, myeVar2);
                    map5.put(pyeVarO, jg8Var.v(pyeVarO));
                    pye pyeVar = myeVar2.f;
                    if (pyeVar instanceof c3b) {
                        if (((c3b) pyeVar).y() == 2) {
                            z = true;
                        }
                    }
                }
            }
            Iterator it3 = arrayList.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    z2 = false;
                    break;
                }
                mye myeVar3 = (mye) it3.next();
                if (myeVar3 != null) {
                    if (myeVar3.f.l(pye.s0)) {
                        if (myeVar3.f.t() == rye.o) {
                            z2 = true;
                            break;
                        }
                    } else {
                        myeVar3.toString();
                    }
                }
            }
            mnVar.getClass();
            e07.j("No new use cases to be bound.", !map5.isEmpty());
            h4e h4eVar2 = (h4e) ((HashMap) mnVar.b).get(strD);
            if (h4eVar2 == null) {
                throw new IllegalArgumentException(rf0.h("No such camera id in supported combination list: ", strD));
            }
            Pair pairG = h4eVar2.g(i, arrayList3, map5, z, z2);
            for (Map.Entry entry : map4.entrySet()) {
                map2.put((mye) entry.getValue(), (va0) ((Map) pairG.first).get(entry.getKey()));
            }
            for (Map.Entry entry2 : ((Map) pairG.second).entrySet()) {
                if (map3.containsKey(entry2.getKey())) {
                    map2.put((mye) map3.get(entry2.getKey()), (va0) entry2.getValue());
                }
            }
        }
        return map2;
    }

    public final nzd r(LinkedHashSet linkedHashSet, boolean z) {
        synchronized (this.A0) {
            try {
                HashSet hashSetV = v(linkedHashSet, z);
                if (hashSetV.size() < 2) {
                    x();
                    return null;
                }
                nzd nzdVar = this.E0;
                if (nzdVar != null && nzdVar.q.a.equals(hashSetV)) {
                    nzd nzdVar2 = this.E0;
                    Objects.requireNonNull(nzdVar2);
                    return nzdVar2;
                }
                int[] iArr = {1, 2, 4};
                HashSet hashSet = new HashSet();
                Iterator it = hashSetV.iterator();
                while (it.hasNext()) {
                    mye myeVar = (mye) it.next();
                    for (int i = 0; i < 3; i++) {
                        int i2 = iArr[i];
                        if (myeVar.m(i2)) {
                            if (hashSet.contains(Integer.valueOf(i2))) {
                                return null;
                            }
                            hashSet.add(Integer.valueOf(i2));
                        }
                    }
                }
                return new nzd(this.a, this.b, this.I0, this.J0, hashSetV, this.o);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void s() {
        synchronized (this.A0) {
            try {
                if (this.B0) {
                    this.a.l(new ArrayList(this.Z));
                    hu1 hu1Var = this.b;
                    if (hu1Var != null) {
                        hu1Var.l(new ArrayList(this.Z));
                    }
                    synchronized (this.A0) {
                        ot1 ot1VarG = this.a.g();
                        this.C0 = ot1VarG.m();
                        ot1VarG.n();
                    }
                    this.B0 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final HashSet v(LinkedHashSet linkedHashSet, boolean z) {
        int i;
        HashSet hashSet = new HashSet();
        synchronized (this.A0) {
            try {
                Iterator it = this.y0.iterator();
                k5f k5fVar = null;
                while (true) {
                    boolean z2 = true;
                    i = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    k5f k5fVar2 = (k5f) it.next();
                    int i2 = 0;
                    for (int i3 = k5fVar2.a; i3 != 0; i3 >>= 1) {
                        i2 += i3 & 1;
                    }
                    if (i2 > 1) {
                        if (k5fVar != null) {
                            z2 = false;
                        }
                        e07.p("Can only have one sharing effect.", z2);
                        k5fVar = k5fVar2;
                    }
                }
                if (k5fVar != null) {
                    i = k5fVar.a;
                }
                if (z) {
                    i |= 3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            mye myeVar = (mye) it2.next();
            e07.j("Only support one level of sharing for now.", !(myeVar instanceof nzd));
            if (myeVar.m(i)) {
                hashSet.add(myeVar);
            }
        }
        return hashSet;
    }

    public final List w() {
        ArrayList arrayList;
        synchronized (this.A0) {
            arrayList = new ArrayList(this.Y);
        }
        return arrayList;
    }

    public final void x() {
        synchronized (this.A0) {
            this.z0.v();
        }
    }

    public final void z(ArrayList arrayList) {
        synchronized (this.A0) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(this.Y);
            linkedHashSet.removeAll(arrayList);
            hu1 hu1Var = this.b;
            B(linkedHashSet, hu1Var != null, hu1Var != null);
        }
    }
}

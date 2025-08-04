package defpackage;

import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutionException;

/* loaded from: classes.dex */
public final class h2f extends mye {
    public static final f2f D = new f2f();
    public g2f A;
    public z1d B;
    public final blb C;
    public xc4 p;
    public o4e q;
    public ua0 r;
    public y1d s;
    public vn1 t;
    public y4e u;
    public int v;
    public ydc w;
    public Rect x;
    public int y;
    public boolean z;

    public h2f(i2f i2fVar) {
        super(i2fVar);
        this.r = ua0.d;
        this.s = new y1d();
        this.t = null;
        this.v = 3;
        this.z = false;
        this.C = new blb(2, this);
    }

    public static void F(HashSet hashSet, int i, int i2, Size size, q3f q3fVar) {
        if (i > size.getWidth() || i2 > size.getHeight()) {
            return;
        }
        try {
            hashSet.add(new Size(i, ((Integer) q3fVar.v1(i).clamp(Integer.valueOf(i2))).intValue()));
        } catch (IllegalArgumentException unused) {
        }
        try {
            hashSet.add(new Size(((Integer) q3fVar.r1(i2).clamp(Integer.valueOf(i))).intValue(), i2));
        } catch (IllegalArgumentException unused2) {
        }
    }

    public static int G(boolean z, int i, int i2, Range range) {
        int i3 = i % i2;
        if (i3 != 0) {
            i = z ? i - i3 : i + (i2 - i3);
        }
        return ((Integer) range.clamp(Integer.valueOf(i))).intValue();
    }

    public static q3f O(t26 t26Var, nb0 nb0Var, z90 z90Var, Size size, zq4 zq4Var, Range range) {
        kb0 kb0VarB = t2f.b(z90Var, zq4Var, nb0Var);
        kje kjeVar = kje.a;
        mb0 mb0Var = z90Var.a;
        g90 g90Var = kb0VarB.c;
        q3f q3fVar = (q3f) t26Var.apply((ib0) (g90Var != null ? new h2d(kb0VarB.a, kjeVar, mb0Var, size, g90Var, zq4Var, range) : new p3f(kb0VarB.a, kjeVar, mb0Var, size, zq4Var, range)).get());
        Size size2 = null;
        if (q3fVar == null) {
            return null;
        }
        if (nb0Var != null) {
            g90 g90Var2 = nb0Var.f;
            size2 = new Size(g90Var2.e, g90Var2.f);
        }
        return s3f.a(q3fVar, size2);
    }

    @Override // defpackage.mye
    public final void C(Rect rect) {
        this.i = rect;
        P();
    }

    public final void H(y1d y1dVar, ua0 ua0Var, va0 va0Var) {
        xc4 xc4Var;
        boolean z = ua0Var.a == -1;
        boolean z2 = ua0Var.b == 1;
        if (z && z2) {
            throw new IllegalStateException("Unexpected stream state, stream is error but active");
        }
        y1dVar.a.clear();
        ((HashSet) y1dVar.b.e).clear();
        zq4 zq4Var = va0Var.b;
        if (!z && (xc4Var = this.p) != null) {
            if (z2) {
                y1dVar.b(xc4Var, zq4Var, -1);
            } else {
                pb5 pb5VarA = ra0.a(xc4Var);
                if (zq4Var == null) {
                    throw new NullPointerException("Null dynamicRange");
                }
                pb5VarA.Y = zq4Var;
                y1dVar.a.add(pb5VarA.a());
            }
        }
        vn1 vn1Var = this.t;
        if (vn1Var != null) {
            vn1Var.cancel(false);
        }
        vn1 vn1VarF = hwf.f(new joc(this, 20, y1dVar));
        this.t = vn1VarF;
        ct0.a(vn1VarF, new ud(this, vn1VarF, z2, 16), pa2.A());
    }

    public final void I() {
        gt0.i();
        z1d z1dVar = this.B;
        if (z1dVar != null) {
            z1dVar.b();
            this.B = null;
        }
        xc4 xc4Var = this.p;
        if (xc4Var != null) {
            xc4Var.a();
            this.p = null;
        }
        ydc ydcVar = this.w;
        if (ydcVar != null) {
            ydcVar.release();
            this.w = null;
        }
        o4e o4eVar = this.q;
        if (o4eVar != null) {
            o4eVar.c();
            this.q = null;
        }
        this.x = null;
        this.u = null;
        this.r = ua0.d;
        this.y = 0;
        this.z = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x015d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.y1d J(defpackage.i2f r28, defpackage.va0 r29) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 1190
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h2f.J(i2f, va0):y1d");
    }

    public final int K(hu1 hu1Var) {
        boolean zN = n(hu1Var);
        int iH = h(hu1Var, zN);
        cb0 cb0Var = this.r.c;
        if (cb0Var == null) {
            return iH;
        }
        Objects.requireNonNull(cb0Var);
        boolean z = cb0Var.f;
        int i = cb0Var.b;
        if (zN != z) {
            i = -i;
        }
        return hqe.i(iH - i);
    }

    public final d7f L() {
        d7f d7fVar = (d7f) ((i2f) this.f).h(i2f.b);
        Objects.requireNonNull(d7fVar);
        return d7fVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean M(defpackage.hu1 r3, defpackage.i2f r4, android.graphics.Rect r5, android.util.Size r6) {
        /*
            r2 = this;
            k5f r0 = r2.m
            if (r0 != 0) goto L66
            boolean r0 = r3.n()
            if (r0 == 0) goto L1e
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z80 r1 = defpackage.i2f.o
            java.lang.Object r4 = r4.d(r1, r0)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            java.util.Objects.requireNonNull(r4)
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L1e
            goto L66
        L1e:
            boolean r4 = r3.n()
            if (r4 == 0) goto L3b
            xe6 r4 = defpackage.xf4.a
            boolean r4 = androidx.camera.core.internal.compat.quirk.SurfaceProcessingQuirk.d(r4)
            if (r4 != 0) goto L66
            fu1 r4 = r3.p()
            xe6 r4 = r4.p()
            boolean r4 = androidx.camera.core.internal.compat.quirk.SurfaceProcessingQuirk.d(r4)
            if (r4 == 0) goto L3b
            goto L66
        L3b:
            int r4 = r6.getWidth()
            int r0 = r5.width()
            if (r4 != r0) goto L66
            int r4 = r6.getHeight()
            int r5 = r5.height()
            if (r4 == r5) goto L50
            goto L66
        L50:
            boolean r4 = r3.n()
            if (r4 == 0) goto L5d
            boolean r3 = r2.n(r3)
            if (r3 == 0) goto L5d
            goto L66
        L5d:
            ua0 r2 = r2.r
            cb0 r2 = r2.c
            if (r2 == 0) goto L64
            goto L66
        L64:
            r2 = 0
            goto L67
        L66:
            r2 = 1
        L67:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h2f.M(hu1, i2f, android.graphics.Rect, android.util.Size):boolean");
    }

    public final void N() {
        if (c() == null) {
            return;
        }
        I();
        i2f i2fVar = (i2f) this.f;
        va0 va0Var = this.g;
        va0Var.getClass();
        y1d y1dVarJ = J(i2fVar, va0Var);
        this.s = y1dVarJ;
        H(y1dVarJ, this.r, this.g);
        Object[] objArr = {this.s.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        E(Collections.unmodifiableList(arrayList));
        q();
    }

    public final void P() {
        hu1 hu1VarC = c();
        o4e o4eVar = this.q;
        if (hu1VarC == null || o4eVar == null) {
            return;
        }
        int iK = K(hu1VarC);
        this.y = iK;
        gt0.I(new as0(o4eVar, iK, b(), 5));
    }

    @Override // defpackage.mye
    public final pye f(boolean z, sye syeVar) {
        D.getClass();
        i2f i2fVar = f2f.a;
        ia3 ia3VarA = syeVar.a(i2fVar.t(), 1);
        if (z) {
            ia3VarA = ia3.s(ia3VarA, i2fVar);
        }
        if (ia3VarA == null) {
            return null;
        }
        return new i2f(hga.a(((hp6) l(ia3VarA)).b));
    }

    @Override // defpackage.mye
    public final Set j() {
        HashSet hashSet = new HashSet();
        hashSet.add(2);
        return hashSet;
    }

    @Override // defpackage.mye
    public final oye l(ia3 ia3Var) {
        return new hp6(fc9.e(ia3Var), 3);
    }

    public final String toString() {
        return "VideoCapture:".concat(g());
    }

    @Override // defpackage.mye
    public final pye u(fu1 fu1Var, oye oyeVar) throws ExecutionException, InterruptedException {
        Object obj;
        ArrayList arrayList;
        nb0 nb0VarA;
        i2f i2fVar;
        q3f q3fVarO;
        i2f i2fVar2;
        int i;
        ch7 ch7VarM = L().a().m();
        if (ch7VarM.isDone()) {
            try {
                obj = ch7VarM.get();
            } catch (InterruptedException | ExecutionException e) {
                throw new IllegalStateException(e);
            }
        } else {
            obj = null;
        }
        z90 z90Var = (z90) obj;
        e07.j("Unable to update target resolution by null MediaSpec.", z90Var != null);
        zq4 zq4VarN = this.f.l(qq6.A) ? this.f.n() : f2f.c;
        a2f a2fVarG = L().g(fu1Var);
        ArrayList arrayListC = a2fVarG.c(zq4VarN);
        if (!arrayListC.isEmpty()) {
            mb0 mb0Var = z90Var.a;
            v2b v2bVar = mb0Var.a;
            v2bVar.getClass();
            if (arrayListC.isEmpty()) {
                arrayList = new ArrayList();
            } else {
                arrayListC.toString();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it = ((List) v2bVar.b).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ma0 ma0Var = (ma0) it.next();
                    if (ma0Var == ma0.i) {
                        linkedHashSet.addAll(arrayListC);
                        break;
                    }
                    if (ma0Var == ma0.h) {
                        ArrayList arrayList2 = new ArrayList(arrayListC);
                        Collections.reverse(arrayList2);
                        linkedHashSet.addAll(arrayList2);
                        break;
                    }
                    if (arrayListC.contains(ma0Var)) {
                        linkedHashSet.add(ma0Var);
                    } else {
                        Objects.toString(ma0Var);
                    }
                }
                if (!arrayListC.isEmpty() && !linkedHashSet.containsAll(arrayListC)) {
                    k90 k90Var = (k90) v2bVar.c;
                    Objects.toString(k90Var);
                    if (k90Var != k90.c) {
                        e07.p("Currently only support type RuleStrategy", k90Var instanceof k90);
                        ArrayList arrayList3 = new ArrayList(ma0.l);
                        ma0 ma0Var2 = k90Var.a;
                        if (ma0Var2 == ma0.i) {
                            ma0Var2 = (ma0) arrayList3.get(0);
                        } else if (ma0Var2 == ma0.h) {
                            ma0Var2 = (ma0) rf0.e(arrayList3, 1);
                        }
                        int iIndexOf = arrayList3.indexOf(ma0Var2);
                        e07.p(null, iIndexOf != -1);
                        ArrayList arrayList4 = new ArrayList();
                        for (int i2 = iIndexOf - 1; i2 >= 0; i2--) {
                            ma0 ma0Var3 = (ma0) arrayList3.get(i2);
                            if (arrayListC.contains(ma0Var3)) {
                                arrayList4.add(ma0Var3);
                            }
                        }
                        ArrayList arrayList5 = new ArrayList();
                        while (true) {
                            iIndexOf++;
                            if (iIndexOf >= arrayList3.size()) {
                                break;
                            }
                            ma0 ma0Var4 = (ma0) arrayList3.get(iIndexOf);
                            if (arrayListC.contains(ma0Var4)) {
                                arrayList5.add(ma0Var4);
                            }
                        }
                        arrayList3.toString();
                        Objects.toString(ma0Var2);
                        arrayList4.toString();
                        arrayList5.toString();
                        int i3 = k90Var.b;
                        if (i3 != 0) {
                            if (i3 != 1) {
                                throw new AssertionError("Unhandled fallback strategy: " + k90Var);
                            }
                            linkedHashSet.addAll(arrayList4);
                            linkedHashSet.addAll(arrayList5);
                        }
                    }
                }
                arrayList = new ArrayList(linkedHashSet);
            }
            arrayList.toString();
            v2bVar.toString();
            if (arrayList.isEmpty()) {
                throw new IllegalArgumentException("Unable to find supported quality by QualitySelector");
            }
            HashMap map = new HashMap();
            for (ma0 ma0Var5 : a2fVarG.c(zq4VarN)) {
                nb0 nb0VarB = a2fVarG.b(ma0Var5, zq4VarN);
                Objects.requireNonNull(nb0VarB);
                g90 g90Var = nb0VarB.f;
                map.put(ma0Var5, new Size(g90Var.e, g90Var.f));
            }
            vjb vjbVar = new vjb(fu1Var.q(this.f.getInputFormat()), map);
            ArrayList arrayList6 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                List list = (List) vjbVar.a.get(new la0((ma0) it2.next(), mb0Var.d));
                arrayList6.addAll(list != null ? new ArrayList(list) : new ArrayList(0));
            }
            i2f i2fVar3 = (i2f) oyeVar.r();
            if (!arrayList6.isEmpty()) {
                Iterator it3 = arrayList6.iterator();
                while (it3.hasNext()) {
                    Size size = (Size) it3.next();
                    if (!map.containsValue(size) && (nb0VarA = a2fVarG.a(size, zq4VarN)) != null) {
                        t26 t26Var = (t26) i2fVar3.h(i2f.c);
                        Objects.requireNonNull(t26Var);
                        Range range = (Range) i2fVar3.d(pye.p0, f2f.b);
                        Objects.requireNonNull(range);
                        if (zq4VarN.b()) {
                            q3fVarO = O(t26Var, nb0VarA, z90Var, size, zq4VarN, range);
                            i2fVar = i2fVar3;
                        } else {
                            int i4 = Integer.MIN_VALUE;
                            q3f q3fVar = null;
                            for (g90 g90Var2 : nb0VarA.d) {
                                if (cr4.a(g90Var2, zq4VarN)) {
                                    HashMap map2 = cr4.d;
                                    int i5 = g90Var2.j;
                                    e07.k(map2.containsKey(Integer.valueOf(i5)));
                                    Integer num = (Integer) map2.get(Integer.valueOf(i5));
                                    Objects.requireNonNull(num);
                                    int iIntValue = num.intValue();
                                    HashMap map3 = cr4.c;
                                    int i6 = g90Var2.h;
                                    e07.k(map3.containsKey(Integer.valueOf(i6)));
                                    Integer num2 = (Integer) map3.get(Integer.valueOf(i6));
                                    Objects.requireNonNull(num2);
                                    i2fVar2 = i2fVar3;
                                    i = i4;
                                    q3f q3fVarO2 = O(t26Var, nb0VarA, z90Var, size, new zq4(iIntValue, num2.intValue()), range);
                                    if (q3fVarO2 != null) {
                                        int iIntValue2 = ((Integer) q3fVarO2.x1().getUpper()).intValue();
                                        int iIntValue3 = ((Integer) q3fVarO2.E1().getUpper()).intValue();
                                        Size size2 = hjd.a;
                                        int i7 = iIntValue2 * iIntValue3;
                                        if (i7 > i) {
                                            q3fVar = q3fVarO2;
                                            i4 = i7;
                                        }
                                    }
                                    i2fVar3 = i2fVar2;
                                } else {
                                    i2fVar2 = i2fVar3;
                                    i = i4;
                                }
                                i4 = i;
                                i2fVar3 = i2fVar2;
                            }
                            i2fVar = i2fVar3;
                            q3fVarO = q3fVar;
                        }
                        if (q3fVarO != null && !q3fVarO.Q0(size.getWidth(), size.getHeight())) {
                            it3.remove();
                        }
                        i2fVar3 = i2fVar;
                    }
                }
            }
            arrayList6.toString();
            ((fc9) oyeVar.o()).j(br6.K, arrayList6);
        }
        return oyeVar.r();
    }

    @Override // defpackage.mye
    public final void v() throws ExecutionException, InterruptedException {
        e();
        va0 va0Var = this.g;
        if (va0Var == null || this.u != null) {
            return;
        }
        ns9 ns9VarC = L().c();
        Object obj = ua0.d;
        ch7 ch7VarM = ns9VarC.m();
        if (ch7VarM.isDone()) {
            try {
                obj = ch7VarM.get();
            } catch (InterruptedException | ExecutionException e) {
                throw new IllegalStateException(e);
            }
        }
        this.r = (ua0) obj;
        y1d y1dVarJ = J((i2f) this.f, va0Var);
        this.s = y1dVarJ;
        H(y1dVarJ, this.r, va0Var);
        Object[] objArr = {this.s.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj2 = objArr[0];
        Objects.requireNonNull(obj2);
        arrayList.add(obj2);
        E(Collections.unmodifiableList(arrayList));
        p();
        L().c().g(pa2.A(), this.C);
        g2f g2fVar = this.A;
        if (g2fVar != null) {
            e07.p("SourceStreamRequirementObserver can be closed from main thread only", gt0.C());
            ot1 ot1Var = g2fVar.a;
            if (ot1Var != null) {
                if (g2fVar.b) {
                    g2fVar.b = false;
                    ot1Var.a();
                }
                g2fVar.a = null;
            }
        }
        ot1 ot1VarD = d();
        g2f g2fVar2 = new g2f();
        g2fVar2.b = false;
        g2fVar2.a = ot1VarD;
        this.A = g2fVar2;
        L().e().g(pa2.A(), this.A);
        if (2 != this.v) {
            this.v = 2;
            L().b(2);
        }
    }

    @Override // defpackage.mye
    public final void w() {
        e07.p("VideoCapture can only be detached on the main thread.", gt0.C());
        if (this.A != null) {
            L().e().r(this.A);
            g2f g2fVar = this.A;
            g2fVar.getClass();
            e07.p("SourceStreamRequirementObserver can be closed from main thread only", gt0.C());
            ot1 ot1Var = g2fVar.a;
            if (ot1Var != null) {
                if (g2fVar.b) {
                    g2fVar.b = false;
                    ot1Var.a();
                }
                g2fVar.a = null;
            }
            this.A = null;
        }
        if (3 != this.v) {
            this.v = 3;
            L().b(3);
        }
        L().c().r(this.C);
        vn1 vn1Var = this.t;
        if (vn1Var != null) {
            vn1Var.cancel(false);
        }
        I();
    }

    @Override // defpackage.mye
    public final va0 x(ia3 ia3Var) {
        this.s.a(ia3Var);
        Object[] objArr = {this.s.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        E(Collections.unmodifiableList(arrayList));
        va0 va0Var = this.g;
        Objects.requireNonNull(va0Var);
        uwb uwbVarA = va0Var.a();
        uwbVarA.e = ia3Var;
        return uwbVarA.i();
    }

    @Override // defpackage.mye
    public final va0 y(va0 va0Var, va0 va0Var2) {
        Objects.toString(va0Var);
        List list = (List) ((i2f) this.f).d(br6.K, null);
        ArrayList arrayList = list != null ? new ArrayList(list) : null;
        if (arrayList != null && !arrayList.contains(va0Var.a)) {
            Objects.toString(va0Var.a);
            arrayList.toString();
        }
        return va0Var;
    }
}

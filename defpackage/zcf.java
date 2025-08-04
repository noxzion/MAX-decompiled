package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.impl.DeferrableSurface$SurfaceClosedException;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

/* loaded from: classes.dex */
public final class zcf implements lye {
    public final kbc A0;
    public final sye X;
    public final hu1 Y;
    public final hu1 Z;
    public final Set a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap o = new HashMap();
    public final sw1 w0 = new sw1(2, this);
    public final HashSet x0;
    public final HashMap y0;
    public final kbc z0;

    public zcf(hu1 hu1Var, hu1 hu1Var2, HashSet hashSet, sye syeVar, sic sicVar) {
        this.Y = hu1Var;
        this.Z = hu1Var2;
        this.X = syeVar;
        this.a = hashSet;
        HashMap map = new HashMap();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            mye myeVar = (mye) it.next();
            map.put(myeVar, myeVar.o(hu1Var.p(), null, myeVar.f(true, syeVar)));
        }
        this.y0 = map;
        HashSet hashSet2 = new HashSet(map.values());
        this.x0 = hashSet2;
        this.z0 = new kbc(hu1Var, hashSet2);
        if (this.Z != null) {
            this.A0 = new kbc(this.Z, hashSet2);
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            mye myeVar2 = (mye) it2.next();
            this.o.put(myeVar2, Boolean.FALSE);
            this.c.put(myeVar2, new ycf(hu1Var, this, sicVar));
        }
    }

    public static void r(o4e o4eVar, xc4 xc4Var, c2d c2dVar) {
        o4eVar.e();
        try {
            gt0.i();
            o4eVar.b();
            n4e n4eVar = o4eVar.l;
            Objects.requireNonNull(n4eVar);
            n4eVar.f(xc4Var, new l4e(n4eVar, 0));
        } catch (DeferrableSurface$SurfaceClosedException unused) {
            a2d a2dVar = c2dVar.f;
            if (a2dVar != null) {
                a2dVar.a(c2dVar);
            }
        }
    }

    public static xc4 s(mye myeVar) {
        List listB = myeVar instanceof bq6 ? myeVar.n.b() : Collections.unmodifiableList(myeVar.n.g.a);
        e07.p(null, listB.size() <= 1);
        if (listB.size() == 1) {
            return (xc4) listB.get(0);
        }
        return null;
    }

    @Override // defpackage.lye
    public final void c(mye myeVar) {
        xc4 xc4VarS;
        gt0.i();
        o4e o4eVar = (o4e) this.b.get(myeVar);
        Objects.requireNonNull(o4eVar);
        if (t(myeVar) && (xc4VarS = s(myeVar)) != null) {
            r(o4eVar, xc4VarS, myeVar.n);
        }
    }

    @Override // defpackage.lye
    public final void e(mye myeVar) {
        gt0.i();
        if (t(myeVar)) {
            return;
        }
        this.o.put(myeVar, Boolean.TRUE);
        xc4 xc4VarS = s(myeVar);
        if (xc4VarS != null) {
            o4e o4eVar = (o4e) this.b.get(myeVar);
            Objects.requireNonNull(o4eVar);
            r(o4eVar, xc4VarS, myeVar.n);
        }
    }

    @Override // defpackage.lye
    public final void i(mye myeVar) {
        gt0.i();
        if (t(myeVar)) {
            o4e o4eVar = (o4e) this.b.get(myeVar);
            Objects.requireNonNull(o4eVar);
            xc4 xc4VarS = s(myeVar);
            if (xc4VarS != null) {
                r(o4eVar, xc4VarS, myeVar.n);
                return;
            }
            gt0.i();
            o4eVar.b();
            o4eVar.l.a();
        }
    }

    @Override // defpackage.lye
    public final void m(mye myeVar) {
        gt0.i();
        if (t(myeVar)) {
            this.o.put(myeVar, Boolean.FALSE);
            o4e o4eVar = (o4e) this.b.get(myeVar);
            Objects.requireNonNull(o4eVar);
            gt0.i();
            o4eVar.b();
            o4eVar.l.a();
        }
    }

    public final ba0 q(mye myeVar, kbc kbcVar, hu1 hu1Var, o4e o4eVar, int i, boolean z) {
        boolean z2;
        Size sizeE;
        int iL = hu1Var.p().l(i);
        Matrix matrix = o4eVar.b;
        RectF rectF = hqe.a;
        float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
        matrix.mapVectors(fArr);
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = (f2 * f4) + (f * f3);
        float f6 = (f * f4) - (f2 * f3);
        double dSqrt = Math.sqrt((f2 * f2) + (f * f)) * Math.sqrt((f4 * f4) + (f3 * f3));
        boolean z3 = ((float) Math.toDegrees(Math.atan2(((double) f6) / dSqrt, ((double) f5) / dSqrt))) > 0.0f;
        pye pyeVar = (pye) this.y0.get(myeVar);
        Objects.requireNonNull(pyeVar);
        o4eVar.b.getValues(new float[9]);
        int i2 = hqe.i((int) Math.round(Math.atan2(r9[3], r9[0]) * 57.29577951308232d));
        kbcVar.getClass();
        boolean zC = hqe.c(i2);
        Rect rectA = o4eVar.d;
        if (zC) {
            rectA = new Rect(rectA.top, rectA.left, rectA.bottom, rectA.right);
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            sizeE = hqe.e(rectA);
            Iterator it = kbcVar.b(pyeVar).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Size sizeE2 = hqe.e(kbc.a((Size) it.next(), sizeE));
                if (!kbc.c(sizeE2, sizeE)) {
                    sizeE = sizeE2;
                    break;
                }
            }
        } else {
            Size sizeE3 = hqe.e(rectA);
            List listB = kbcVar.b(pyeVar);
            Iterator it2 = listB.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    Iterator it3 = listB.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            sizeE = sizeE3;
                            break;
                        }
                        Size size = (Size) it3.next();
                        if (!kbc.c(size, sizeE3)) {
                            sizeE = size;
                            break;
                        }
                    }
                } else {
                    Size size2 = (Size) it2.next();
                    Rational rationalG = os.a;
                    Size size3 = hjd.c;
                    if (!os.a(sizeE3, rationalG, size3)) {
                        rationalG = os.c;
                        if (!os.a(sizeE3, rationalG, size3)) {
                            rationalG = kbc.g(sizeE3);
                        }
                    }
                    if (!kbcVar.d(rationalG, size2) && !kbc.c(size2, sizeE3)) {
                        sizeE = size2;
                        break;
                    }
                }
            }
            rectA = kbc.a(sizeE3, sizeE);
        }
        Pair pair = new Pair(rectA, sizeE);
        Rect rect = (Rect) pair.first;
        Size size4 = (Size) pair.second;
        if (z2) {
            Size size5 = new Size(size4.getHeight(), size4.getWidth());
            rect = new Rect(rect.top, rect.left, rect.bottom, rect.right);
            size4 = size5;
        }
        Pair pair2 = new Pair(rect, size4);
        Rect rect2 = (Rect) pair2.first;
        Size size6 = (Size) pair2.second;
        int iL2 = this.Y.p().l(((br6) myeVar.f).B(0));
        ycf ycfVar = (ycf) this.c.get(myeVar);
        Objects.requireNonNull(ycfVar);
        ycfVar.c.c = iL2;
        int i3 = hqe.i((o4eVar.i + iL2) - iL);
        return new ba0(UUID.randomUUID(), myeVar instanceof b3b ? 1 : myeVar instanceof bq6 ? 4 : 2, myeVar instanceof bq6 ? 256 : 34, rect2, hqe.g(size6, i3), i3, myeVar.n(hu1Var) ^ z3, false);
    }

    public final boolean t(mye myeVar) {
        Boolean bool = (Boolean) this.o.get(myeVar);
        Objects.requireNonNull(bool);
        return bool.booleanValue();
    }

    public final void u(HashMap map) {
        HashMap map2 = this.b;
        map2.clear();
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            mye myeVar = (mye) entry.getKey();
            o4e o4eVar = (o4e) entry.getValue();
            myeVar.C(o4eVar.d);
            myeVar.A(o4eVar.b);
            myeVar.g = myeVar.y(o4eVar.g, null);
            myeVar.r();
        }
    }
}

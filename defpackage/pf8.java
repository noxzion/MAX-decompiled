package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class pf8 {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public boolean g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final Object k;
    public Object l;
    public Object m;

    public pf8(xwb xwbVar, d4b d4bVar, xw0 xw0Var, xw0 xw0Var2, ow0 ow0Var, fje fjeVar) {
        this.a = 3;
        this.h = xwbVar;
        this.b = d4bVar;
        this.c = xw0Var;
        this.e = xw0Var2;
        this.i = ow0Var;
        this.j = fjeVar;
        this.k = new Handler(Looper.getMainLooper());
        this.f = new LinkedHashSet();
        this.d = new HashMap();
        this.m = new xqd(this);
    }

    public uje a(int i, List list, xed xedVar) {
        if (!list.isEmpty()) {
            this.l = xedVar;
            for (int i2 = i; i2 < list.size() + i; i2++) {
                mf8 mf8Var = (mf8) list.get(i2 - i);
                ArrayList arrayList = (ArrayList) this.b;
                if (i2 > 0) {
                    mf8 mf8Var2 = (mf8) arrayList.get(i2 - 1);
                    mf8Var.d = mf8Var2.a.o.b.p() + mf8Var2.d;
                    mf8Var.e = false;
                    mf8Var.c.clear();
                } else {
                    mf8Var.d = 0;
                    mf8Var.e = false;
                    mf8Var.c.clear();
                }
                int iP = mf8Var.a.o.b.p();
                for (int i3 = i2; i3 < arrayList.size(); i3++) {
                    ((mf8) arrayList.get(i3)).d += iP;
                }
                arrayList.add(i2, mf8Var);
                ((HashMap) this.d).put(mf8Var.b, mf8Var);
                if (this.g) {
                    k(mf8Var);
                    if (((IdentityHashMap) this.c).isEmpty()) {
                        ((HashSet) this.f).add(mf8Var);
                    } else {
                        kf8 kf8Var = (kf8) ((HashMap) this.e).get(mf8Var);
                        if (kf8Var != null) {
                            kf8Var.a.b(kf8Var.b);
                        }
                    }
                }
            }
        }
        return e();
    }

    public vje b(int i, List list, yed yedVar) {
        if (!list.isEmpty()) {
            this.l = yedVar;
            for (int i2 = i; i2 < list.size() + i; i2++) {
                nf8 nf8Var = (nf8) list.get(i2 - i);
                ArrayList arrayList = (ArrayList) this.b;
                if (i2 > 0) {
                    nf8 nf8Var2 = (nf8) arrayList.get(i2 - 1);
                    nf8Var.d = nf8Var2.a.o.e.p() + nf8Var2.d;
                    nf8Var.e = false;
                    nf8Var.c.clear();
                } else {
                    nf8Var.d = 0;
                    nf8Var.e = false;
                    nf8Var.c.clear();
                }
                int iP = nf8Var.a.o.e.p();
                for (int i3 = i2; i3 < arrayList.size(); i3++) {
                    ((nf8) arrayList.get(i3)).d += iP;
                }
                arrayList.add(i2, nf8Var);
                ((HashMap) this.d).put(nf8Var.b, nf8Var);
                if (this.g) {
                    l(nf8Var);
                    if (((IdentityHashMap) this.c).isEmpty()) {
                        ((HashSet) this.f).add(nf8Var);
                    } else {
                        lf8 lf8Var = (lf8) ((HashMap) this.e).get(nf8Var);
                        if (lf8Var != null) {
                            lf8Var.a.d(lf8Var.b);
                        }
                    }
                }
            }
        }
        return f();
    }

    public void c(xrd xrdVar, long j, TimeUnit timeUnit) {
        ((HashMap) this.d).put(xrdVar, new uwf(j, timeUnit));
    }

    public void d(ead eadVar, float f, RectF rectF, lv1 lv1Var, Path path) {
        int i;
        Matrix[] matrixArr;
        float[] fArr;
        Matrix[] matrixArr2;
        nad[] nadVarArr;
        Path path2;
        Path path3;
        pf8 pf8Var = this;
        ead eadVar2 = eadVar;
        lv1 lv1Var2 = lv1Var;
        path.rewind();
        Path path4 = (Path) pf8Var.e;
        path4.rewind();
        Path path5 = (Path) pf8Var.i;
        path5.rewind();
        path5.addRect(rectF, Path.Direction.CW);
        int i2 = 0;
        while (true) {
            matrixArr = (Matrix[]) pf8Var.c;
            fArr = (float[]) pf8Var.k;
            matrixArr2 = (Matrix[]) pf8Var.b;
            nadVarArr = (nad[]) pf8Var.h;
            if (i2 >= 4) {
                break;
            }
            du3 du3Var = i2 != 1 ? i2 != 2 ? i2 != 3 ? eadVar2.f : eadVar2.e : eadVar2.h : eadVar2.g;
            udd uddVar = i2 != 1 ? i2 != 2 ? i2 != 3 ? eadVar2.b : eadVar2.a : eadVar2.d : eadVar2.c;
            nad nadVar = nadVarArr[i2];
            uddVar.getClass();
            uddVar.y(nadVar, f, du3Var.a(rectF));
            int i3 = i2 + 1;
            float f2 = (i3 % 4) * 90;
            matrixArr2[i2].reset();
            PointF pointF = (PointF) pf8Var.d;
            if (i2 == 1) {
                path3 = path4;
                pointF.set(rectF.right, rectF.bottom);
            } else if (i2 == 2) {
                path3 = path4;
                pointF.set(rectF.left, rectF.bottom);
            } else if (i2 != 3) {
                path3 = path4;
                pointF.set(rectF.right, rectF.top);
            } else {
                path3 = path4;
                pointF.set(rectF.left, rectF.top);
            }
            matrixArr2[i2].setTranslate(pointF.x, pointF.y);
            matrixArr2[i2].preRotate(f2);
            nad nadVar2 = nadVarArr[i2];
            fArr[0] = nadVar2.c;
            fArr[1] = nadVar2.d;
            matrixArr2[i2].mapPoints(fArr);
            matrixArr[i2].reset();
            matrixArr[i2].setTranslate(fArr[0], fArr[1]);
            matrixArr[i2].preRotate(f2);
            i2 = i3;
            path4 = path3;
        }
        Path path6 = path4;
        int i4 = 0;
        for (i = 4; i4 < i; i = 4) {
            nad nadVar3 = nadVarArr[i4];
            fArr[0] = nadVar3.a;
            fArr[1] = nadVar3.b;
            matrixArr2[i4].mapPoints(fArr);
            if (i4 == 0) {
                path.moveTo(fArr[0], fArr[1]);
            } else {
                path.lineTo(fArr[0], fArr[1]);
            }
            nadVarArr[i4].b(matrixArr2[i4], path);
            if (lv1Var2 != null) {
                nad nadVar4 = nadVarArr[i4];
                Matrix matrix = matrixArr2[i4];
                lw7 lw7Var = (lw7) lv1Var2.b;
                BitSet bitSet = lw7Var.o;
                nadVar4.getClass();
                bitSet.set(i4, false);
                nadVar4.a(nadVar4.f);
                lw7Var.b[i4] = new gad(new ArrayList(nadVar4.h), new Matrix(matrix));
            }
            int i5 = i4 + 1;
            int i6 = i5 % 4;
            nad nadVar5 = nadVarArr[i4];
            fArr[0] = nadVar5.c;
            fArr[1] = nadVar5.d;
            matrixArr2[i4].mapPoints(fArr);
            nad nadVar6 = nadVarArr[i6];
            float f3 = nadVar6.a;
            float[] fArr2 = (float[]) pf8Var.f;
            fArr2[0] = f3;
            fArr2[1] = nadVar6.b;
            matrixArr2[i6].mapPoints(fArr2);
            float fMax = Math.max(((float) Math.hypot(fArr[0] - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
            nad nadVar7 = nadVarArr[i4];
            fArr[0] = nadVar7.c;
            fArr[1] = nadVar7.d;
            matrixArr2[i4].mapPoints(fArr);
            float fAbs = (i4 == 1 || i4 == 3) ? Math.abs(rectF.centerX() - fArr[0]) : Math.abs(rectF.centerY() - fArr[1]);
            nad nadVar8 = (nad) pf8Var.j;
            nadVar8.d(0.0f, 0.0f, 270.0f, 0.0f);
            qr4 qr4Var = i4 != 1 ? i4 != 2 ? i4 != 3 ? eadVar2.j : eadVar2.i : eadVar2.l : eadVar2.k;
            qr4Var.q(fMax, fAbs, f, nadVar8);
            Path path7 = (Path) pf8Var.l;
            path7.reset();
            nadVar8.b(matrixArr[i4], path7);
            if (pf8Var.g && (qr4Var.o() || pf8Var.j(path7, i4) || pf8Var.j(path7, i6))) {
                path7.op(path7, path5, Path.Op.DIFFERENCE);
                fArr[0] = nadVar8.a;
                fArr[1] = nadVar8.b;
                matrixArr[i4].mapPoints(fArr);
                path2 = path6;
                path2.moveTo(fArr[0], fArr[1]);
                nadVar8.b(matrixArr[i4], path2);
            } else {
                path2 = path6;
                nadVar8.b(matrixArr[i4], path);
            }
            if (lv1Var != null) {
                Matrix matrix2 = matrixArr[i4];
                lw7 lw7Var2 = (lw7) lv1Var.b;
                lw7Var2.o.set(i4 + 4, false);
                nadVar8.a(nadVar8.f);
                lw7Var2.c[i4] = new gad(new ArrayList(nadVar8.h), new Matrix(matrix2));
            }
            pf8Var = this;
            eadVar2 = eadVar;
            lv1Var2 = lv1Var;
            path6 = path2;
            i4 = i5;
        }
        Path path8 = path6;
        path.close();
        path8.close();
        if (path8.isEmpty()) {
            return;
        }
        path.op(path8, Path.Op.UNION);
    }

    public uje e() {
        ArrayList arrayList = (ArrayList) this.b;
        if (arrayList.isEmpty()) {
            return uje.a;
        }
        int iP = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            mf8 mf8Var = (mf8) arrayList.get(i);
            mf8Var.d = iP;
            iP += mf8Var.a.o.b.p();
        }
        return new tza(arrayList, (xed) this.l);
    }

    public vje f() {
        ArrayList arrayList = (ArrayList) this.b;
        if (arrayList.isEmpty()) {
            return vje.a;
        }
        int iP = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            nf8 nf8Var = (nf8) arrayList.get(i);
            nf8Var.d = iP;
            iP += nf8Var.a.o.e.p();
        }
        return new uza(arrayList, (yed) this.l);
    }

    public void g() {
        switch (this.a) {
            case 0:
                Iterator it = ((HashSet) this.f).iterator();
                while (it.hasNext()) {
                    mf8 mf8Var = (mf8) it.next();
                    if (mf8Var.c.isEmpty()) {
                        kf8 kf8Var = (kf8) ((HashMap) this.e).get(mf8Var);
                        if (kf8Var != null) {
                            kf8Var.a.b(kf8Var.b);
                        }
                        it.remove();
                    }
                }
                break;
            default:
                Iterator it2 = ((HashSet) this.f).iterator();
                while (it2.hasNext()) {
                    nf8 nf8Var = (nf8) it2.next();
                    if (nf8Var.c.isEmpty()) {
                        lf8 lf8Var = (lf8) ((HashMap) this.e).get(nf8Var);
                        if (lf8Var != null) {
                            lf8Var.a.d(lf8Var.b);
                        }
                        it2.remove();
                    }
                }
                break;
        }
    }

    public void h(mf8 mf8Var) {
        if (mf8Var.e && mf8Var.c.isEmpty()) {
            kf8 kf8Var = (kf8) ((HashMap) this.e).remove(mf8Var);
            kf8Var.getClass();
            yh0 yh0Var = kf8Var.a;
            yh0Var.l(kf8Var.b);
            nxc nxcVar = kf8Var.c;
            yh0Var.o(nxcVar);
            yh0Var.n(nxcVar);
            ((HashSet) this.f).remove(mf8Var);
        }
    }

    public void i(nf8 nf8Var) {
        if (nf8Var.e && nf8Var.c.isEmpty()) {
            lf8 lf8Var = (lf8) ((HashMap) this.e).remove(nf8Var);
            lf8Var.getClass();
            zh0 zh0Var = lf8Var.a;
            zh0Var.p(lf8Var.b);
            otf otfVar = lf8Var.c;
            zh0Var.s(otfVar);
            zh0Var.r(otfVar);
            ((HashSet) this.f).remove(nf8Var);
        }
    }

    public boolean j(Path path, int i) {
        Path path2 = (Path) this.m;
        path2.reset();
        ((nad[]) this.h)[i].b(((Matrix[]) this.b)[i], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return rectF.width() > 1.0f && rectF.height() > 1.0f;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [ff8, te8] */
    public void k(mf8 mf8Var) {
        lv7 lv7Var = mf8Var.a;
        ?? r1 = new te8() { // from class: ff8
            @Override // defpackage.te8
            public final void a(yh0 yh0Var, uje ujeVar) {
                ((y45) this.a.i).w0.c(22);
            }
        };
        nxc nxcVar = new nxc();
        nxcVar.o = this;
        nxcVar.b = (af8) this.j;
        nxcVar.c = (eo4) this.k;
        nxcVar.a = mf8Var;
        ((HashMap) this.e).put(mf8Var, new kf8(lv7Var, r1, nxcVar));
        int i = mze.a;
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            looperMyLooper = Looper.getMainLooper();
        }
        Handler handler = new Handler(looperMyLooper, null);
        lv7Var.getClass();
        af8 af8Var = lv7Var.c;
        af8Var.getClass();
        ye8 ye8Var = new ye8();
        ye8Var.a = handler;
        ye8Var.b = nxcVar;
        ((CopyOnWriteArrayList) af8Var.d).add(ye8Var);
        Looper looperMyLooper2 = Looper.myLooper();
        if (looperMyLooper2 == null) {
            looperMyLooper2 = Looper.getMainLooper();
        }
        Handler handler2 = new Handler(looperMyLooper2, null);
        eo4 eo4Var = lv7Var.d;
        eo4Var.getClass();
        co4 co4Var = new co4();
        co4Var.a = handler2;
        co4Var.b = nxcVar;
        eo4Var.c.add(co4Var);
        lv7Var.h(r1, (bqe) this.m, (bza) this.h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [gf8, ue8] */
    public void l(nf8 nf8Var) {
        mv7 mv7Var = nf8Var.a;
        ?? r1 = new ue8() { // from class: gf8
            @Override // defpackage.ue8
            public final void a(zh0 zh0Var, vje vjeVar) {
                h8e h8eVar = ((z45) ((of8) this.a.i)).w0;
                h8eVar.e(2);
                h8eVar.f(22);
            }
        };
        otf otfVar = new otf(this, nf8Var, false);
        ((HashMap) this.e).put(nf8Var, new lf8(mv7Var, r1, otfVar));
        Handler handlerP = oze.p(null);
        mv7Var.getClass();
        jn jnVar = mv7Var.c;
        jnVar.getClass();
        ze8 ze8Var = new ze8();
        ze8Var.a = handlerP;
        ze8Var.b = otfVar;
        ((CopyOnWriteArrayList) jnVar.o).add(ze8Var);
        Handler handlerP2 = oze.p(null);
        fo4 fo4Var = mv7Var.d;
        fo4Var.getClass();
        do4 do4Var = new do4();
        do4Var.a = handlerP2;
        do4Var.b = otfVar;
        fo4Var.c.add(do4Var);
        mv7Var.l(r1, (cqe) this.m, (cza) this.h);
    }

    public void m(rxf rxfVar) {
        Handler handler = (Handler) this.k;
        if (!hhd.f(handler.getLooper().getThread(), Thread.currentThread())) {
            handler.post(new uqd(this, rxfVar, 0));
        } else {
            if (this.g) {
                return;
            }
            ((LinkedHashSet) this.f).add(rxfVar);
        }
    }

    public void n(r88 r88Var) {
        IdentityHashMap identityHashMap = (IdentityHashMap) this.c;
        mf8 mf8Var = (mf8) identityHashMap.remove(r88Var);
        mf8Var.getClass();
        mf8Var.a.k(r88Var);
        mf8Var.c.remove(((fv7) r88Var).a);
        if (!identityHashMap.isEmpty()) {
            g();
        }
        h(mf8Var);
    }

    public void o(s88 s88Var) {
        IdentityHashMap identityHashMap = (IdentityHashMap) this.c;
        nf8 nf8Var = (nf8) identityHashMap.remove(s88Var);
        nf8Var.getClass();
        nf8Var.a.o(s88Var);
        nf8Var.c.remove(((gv7) s88Var).a);
        if (!identityHashMap.isEmpty()) {
            g();
        }
        i(nf8Var);
    }

    public void p(int i, int i2) {
        switch (this.a) {
            case 0:
                for (int i3 = i2 - 1; i3 >= i; i3--) {
                    ArrayList arrayList = (ArrayList) this.b;
                    mf8 mf8Var = (mf8) arrayList.remove(i3);
                    ((HashMap) this.d).remove(mf8Var.b);
                    int i4 = -mf8Var.a.o.b.p();
                    for (int i5 = i3; i5 < arrayList.size(); i5++) {
                        ((mf8) arrayList.get(i5)).d += i4;
                    }
                    mf8Var.e = true;
                    if (this.g) {
                        h(mf8Var);
                    }
                }
                break;
            default:
                for (int i6 = i2 - 1; i6 >= i; i6--) {
                    ArrayList arrayList2 = (ArrayList) this.b;
                    nf8 nf8Var = (nf8) arrayList2.remove(i6);
                    ((HashMap) this.d).remove(nf8Var.b);
                    int i7 = -nf8Var.a.o.e.p();
                    for (int i8 = i6; i8 < arrayList2.size(); i8++) {
                        ((nf8) arrayList2.get(i8)).d += i7;
                    }
                    nf8Var.e = true;
                    if (this.g) {
                        i(nf8Var);
                    }
                }
                break;
        }
    }

    public pf8() {
        this.a = 2;
        this.h = new nad[4];
        this.b = new Matrix[4];
        this.c = new Matrix[4];
        this.d = new PointF();
        this.e = new Path();
        this.i = new Path();
        this.j = new nad();
        this.k = new float[2];
        this.f = new float[2];
        this.l = new Path();
        this.m = new Path();
        this.g = true;
        for (int i = 0; i < 4; i++) {
            ((nad[]) this.h)[i] = new nad();
            ((Matrix[]) this.b)[i] = new Matrix();
            ((Matrix[]) this.c)[i] = new Matrix();
        }
    }

    public pf8(y45 y45Var, f44 f44Var, Handler handler, bza bzaVar) {
        this.a = 0;
        this.h = bzaVar;
        this.i = y45Var;
        this.l = new xed();
        this.c = new IdentityHashMap();
        this.d = new HashMap();
        this.b = new ArrayList();
        af8 af8Var = new af8();
        this.j = af8Var;
        eo4 eo4Var = new eo4();
        this.k = eo4Var;
        this.e = new HashMap();
        this.f = new HashSet();
        f44Var.getClass();
        ye8 ye8Var = new ye8();
        ye8Var.a = handler;
        ye8Var.b = f44Var;
        ((CopyOnWriteArrayList) af8Var.d).add(ye8Var);
        co4 co4Var = new co4();
        co4Var.a = handler;
        co4Var.b = f44Var;
        eo4Var.c.add(co4Var);
    }

    public pf8(of8 of8Var, g44 g44Var, h8e h8eVar, cza czaVar) {
        this.a = 1;
        this.h = czaVar;
        this.i = of8Var;
        this.l = new yed();
        this.c = new IdentityHashMap();
        this.d = new HashMap();
        this.b = new ArrayList();
        this.j = g44Var;
        this.k = h8eVar;
        this.e = new HashMap();
        this.f = new HashSet();
    }
}

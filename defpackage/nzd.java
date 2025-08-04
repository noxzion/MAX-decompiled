package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.util.Size;
import androidx.camera.core.ProcessingException;
import java.util.ArrayList;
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
public final class nzd extends mye {
    public y1d A;
    public y1d B;
    public z1d C;
    public final ozd p;
    public final zcf q;
    public final q97 r;
    public final q97 s;
    public ydc t;
    public ydc u;
    public ez2 v;
    public o4e w;
    public o4e x;
    public o4e y;
    public o4e z;

    public nzd(hu1 hu1Var, hu1 hu1Var2, q97 q97Var, q97 q97Var2, HashSet hashSet, sye syeVar) {
        super(K(hashSet));
        this.p = K(hashSet);
        this.r = q97Var;
        this.s = q97Var2;
        this.q = new zcf(hu1Var, hu1Var2, hashSet, syeVar, new sic(18, this));
    }

    public static ArrayList J(mye myeVar) {
        ArrayList arrayList = new ArrayList();
        if (myeVar instanceof nzd) {
            Iterator it = ((nzd) myeVar).q.a.iterator();
            while (it.hasNext()) {
                arrayList.add(((mye) it.next()).f.t());
            }
        } else {
            arrayList.add(myeVar.f.t());
        }
        return arrayList;
    }

    public static ozd K(HashSet hashSet) {
        fc9 fc9VarC = fc9.c();
        new e3(fc9VarC);
        fc9VarC.j(qq6.z, 34);
        ArrayList arrayList = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            mye myeVar = (mye) it.next();
            if (myeVar.f.l(pye.s0)) {
                arrayList.add(myeVar.f.t());
            }
        }
        fc9VarC.j(ozd.b, arrayList);
        fc9VarC.j(br6.E, 2);
        return new ozd(hga.a(fc9VarC));
    }

    public final void F() {
        z1d z1dVar = this.C;
        if (z1dVar != null) {
            z1dVar.b();
            this.C = null;
        }
        o4e o4eVar = this.w;
        if (o4eVar != null) {
            o4eVar.c();
            this.w = null;
        }
        o4e o4eVar2 = this.x;
        if (o4eVar2 != null) {
            o4eVar2.c();
            this.x = null;
        }
        o4e o4eVar3 = this.y;
        if (o4eVar3 != null) {
            o4eVar3.c();
            this.y = null;
        }
        o4e o4eVar4 = this.z;
        if (o4eVar4 != null) {
            o4eVar4.c();
            this.z = null;
        }
        ydc ydcVar = this.u;
        if (ydcVar != null) {
            ydcVar.release();
            this.u = null;
        }
        ez2 ez2Var = this.v;
        if (ez2Var != null) {
            ((r4e) ez2Var.a).release();
            gt0.I(new oc4(6, ez2Var));
            this.v = null;
        }
        ydc ydcVar2 = this.t;
        if (ydcVar2 != null) {
            ydcVar2.release();
            this.t = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [int] */
    /* JADX WARN: Type inference failed for: r14v5 */
    public final List G(String str, String str2, pye pyeVar, va0 va0Var, va0 va0Var2) {
        boolean z;
        ydc ydcVar;
        gt0.i();
        zcf zcfVar = this.q;
        if (va0Var2 == null) {
            H(str, str2, pyeVar, va0Var, null);
            hu1 hu1VarC = c();
            Objects.requireNonNull(hu1VarC);
            k5f k5fVar = this.m;
            if (k5fVar == null || k5fVar.b != 1) {
                ydcVar = new ydc(hu1VarC, new bb4(va0Var.b));
            } else {
                ydcVar = new ydc(hu1VarC, new s4e(k5fVar));
                this.t = ydcVar;
            }
            this.u = ydcVar;
            boolean z2 = this.i != null;
            o4e o4eVar = this.y;
            int iK = k();
            zcfVar.getClass();
            HashMap map = new HashMap();
            for (mye myeVar : zcfVar.a) {
                map.put(myeVar, zcfVar.q(myeVar, zcfVar.z0, zcfVar.Y, o4eVar, iK, z2));
            }
            rp4 rp4VarJ = this.u.J(new ab0(this.y, new ArrayList(map.values())));
            HashMap map2 = new HashMap();
            for (Map.Entry entry : map.entrySet()) {
                map2.put((mye) entry.getKey(), (o4e) rp4VarJ.get(entry.getValue()));
            }
            zcfVar.u(map2);
            Object[] objArr = {this.A.c()};
            ArrayList arrayList = new ArrayList(1);
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            return Collections.unmodifiableList(arrayList);
        }
        H(str, str2, pyeVar, va0Var, va0Var2);
        Matrix matrix = this.j;
        hu1 hu1VarI = i();
        Objects.requireNonNull(hu1VarI);
        boolean zN = hu1VarI.n();
        Rect rect = this.i;
        if (rect != null) {
            z = false;
        } else {
            Size size = va0Var2.a;
            z = false;
            rect = new Rect(0, 0, size.getWidth(), size.getHeight());
        }
        hu1 hu1VarI2 = i();
        Objects.requireNonNull(hu1VarI2);
        int iH = h(hu1VarI2, z);
        hu1 hu1VarI3 = i();
        Objects.requireNonNull(hu1VarI3);
        o4e o4eVar2 = new o4e(3, 34, va0Var2, matrix, zN, rect, iH, -1, n(hu1VarI3));
        this.x = o4eVar2;
        hu1 hu1VarI4 = i();
        Objects.requireNonNull(hu1VarI4);
        this.z = L(o4eVar2, hu1VarI4);
        y1d y1dVarI = I(this.x, pyeVar, va0Var2);
        this.B = y1dVarI;
        z1d z1dVar = this.C;
        if (z1dVar != null) {
            z1dVar.b();
        }
        boolean z3 = z;
        z1d z1dVar2 = new z1d(new mzd(this, str, str2, pyeVar, va0Var, va0Var2));
        this.C = z1dVar2;
        y1dVarI.f = z1dVar2;
        this.v = new ez2(c(), i(), new pp4(va0Var.b, this.r, this.s));
        boolean z4 = this.i != null ? true : z3;
        o4e o4eVar3 = this.y;
        o4e o4eVar4 = this.z;
        int iK2 = k();
        zcfVar.getClass();
        HashMap map3 = new HashMap();
        for (mye myeVar2 : zcfVar.a) {
            ba0 ba0VarQ = zcfVar.q(myeVar2, zcfVar.z0, zcfVar.Y, o4eVar3, iK2, z4);
            hu1 hu1Var = zcfVar.Z;
            Objects.requireNonNull(hu1Var);
            map3.put(myeVar2, new c90(ba0VarQ, zcfVar.q(myeVar2, zcfVar.A0, hu1Var, o4eVar4, iK2, z4)));
        }
        ez2 ez2Var = this.v;
        d90 d90Var = new d90(this.y, this.z, new ArrayList(map3.values()));
        ez2Var.getClass();
        r4e r4eVar = (r4e) ez2Var.a;
        gt0.i();
        ez2Var.X = d90Var;
        ez2Var.o = new rp4();
        d90 d90Var2 = (d90) ez2Var.X;
        o4e o4eVar5 = d90Var2.a;
        for (c90 c90Var : d90Var2.c) {
            rp4 rp4Var = (rp4) ez2Var.o;
            ba0 ba0Var = c90Var.a;
            Rect rect2 = ba0Var.d;
            Matrix matrix2 = new Matrix();
            Size sizeE = hqe.e(rect2);
            int i = ba0Var.f;
            Size sizeG = hqe.g(sizeE, i);
            Size size2 = ba0Var.e;
            e07.k(hqe.d(sizeG, z3, size2));
            Rect rectH = hqe.h(size2);
            uwb uwbVarA = o4eVar5.g.a();
            uwbVarA.b = size2;
            rp4Var.put(c90Var, new o4e(ba0Var.b, ba0Var.c, uwbVarA.i(), matrix2, false, rectH, o4eVar5.i - i, -1, o4eVar5.e != ba0Var.g ? true : z3));
        }
        try {
            r4eVar.a(o4eVar5.d((hu1) ez2Var.b, true));
        } catch (ProcessingException unused) {
        }
        o4e o4eVar6 = d90Var2.b;
        try {
            r4eVar.a(o4eVar6.d((hu1) ez2Var.c, z3));
        } catch (ProcessingException unused2) {
        }
        for (Map.Entry entry2 : ((rp4) ez2Var.o).entrySet()) {
            hu1 hu1Var2 = (hu1) ez2Var.b;
            hu1 hu1Var3 = (hu1) ez2Var.c;
            ez2Var.a(hu1Var2, hu1Var3, o4eVar5, o4eVar6, entry2);
            ((o4e) entry2.getValue()).a(new qp4(ez2Var, hu1Var2, hu1Var3, o4eVar5, o4eVar6, entry2, 0));
        }
        rp4 rp4Var2 = (rp4) ez2Var.o;
        HashMap map4 = new HashMap();
        for (Map.Entry entry3 : map3.entrySet()) {
            map4.put((mye) entry3.getKey(), (o4e) rp4Var2.get(entry3.getValue()));
        }
        zcfVar.u(map4);
        Object[] objArr2 = {this.A.c(), this.B.c()};
        ArrayList arrayList2 = new ArrayList(2);
        for (?? r14 = z3; r14 < 2; r14++) {
            Object obj2 = objArr2[r14];
            Objects.requireNonNull(obj2);
            arrayList2.add(obj2);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    public final void H(String str, String str2, pye pyeVar, va0 va0Var, va0 va0Var2) {
        Matrix matrix = this.j;
        hu1 hu1VarC = c();
        Objects.requireNonNull(hu1VarC);
        boolean zN = hu1VarC.n();
        Size size = va0Var.a;
        Rect rect = this.i;
        if (rect == null) {
            rect = new Rect(0, 0, size.getWidth(), size.getHeight());
        }
        Rect rect2 = rect;
        hu1 hu1VarC2 = c();
        Objects.requireNonNull(hu1VarC2);
        int iH = h(hu1VarC2, false);
        hu1 hu1VarC3 = c();
        Objects.requireNonNull(hu1VarC3);
        o4e o4eVar = new o4e(3, 34, va0Var, matrix, zN, rect2, iH, -1, n(hu1VarC3));
        this.w = o4eVar;
        hu1 hu1VarC4 = c();
        Objects.requireNonNull(hu1VarC4);
        this.y = L(o4eVar, hu1VarC4);
        y1d y1dVarI = I(this.w, pyeVar, va0Var);
        this.A = y1dVarI;
        z1d z1dVar = this.C;
        if (z1dVar != null) {
            z1dVar.b();
        }
        z1d z1dVar2 = new z1d(new mzd(this, str, str2, pyeVar, va0Var, va0Var2));
        this.C = z1dVar2;
        y1dVarI.f = z1dVar2;
    }

    public final y1d I(o4e o4eVar, pye pyeVar, va0 va0Var) {
        y1d y1dVarD = y1d.d(pyeVar, va0Var.a);
        zcf zcfVar = this.q;
        Iterator it = zcfVar.a.iterator();
        int i = -1;
        while (it.hasNext()) {
            int i2 = ((c2d) ((mye) it.next()).f.h(pye.k0)).g.c;
            Integer numValueOf = Integer.valueOf(i);
            List list = c2d.j;
            if (list.indexOf(numValueOf) < list.indexOf(Integer.valueOf(i2))) {
                i = i2;
            }
        }
        w30 w30Var = y1dVarD.b;
        if (i != -1) {
            w30Var.c = i;
        }
        Iterator it2 = zcfVar.a.iterator();
        while (it2.hasNext()) {
            c2d c2dVarC = y1d.d(((mye) it2.next()).f, va0Var.a).c();
            pw1 pw1Var = c2dVarC.g;
            w30Var.a(pw1Var.e);
            for (ps1 ps1Var : c2dVarC.e) {
                w30Var.b(ps1Var);
                ArrayList arrayList = y1dVarD.e;
                if (!arrayList.contains(ps1Var)) {
                    arrayList.add(ps1Var);
                }
            }
            for (CameraCaptureSession.StateCallback stateCallback : c2dVarC.d) {
                ArrayList arrayList2 = y1dVarD.d;
                if (!arrayList2.contains(stateCallback)) {
                    arrayList2.add(stateCallback);
                }
            }
            for (CameraDevice.StateCallback stateCallback2 : c2dVarC.c) {
                ArrayList arrayList3 = y1dVarD.c;
                if (!arrayList3.contains(stateCallback2)) {
                    arrayList3.add(stateCallback2);
                }
            }
            y1dVarD.a(pw1Var.b);
        }
        o4eVar.getClass();
        gt0.i();
        o4eVar.b();
        e07.p("Consumer can only be linked once.", !o4eVar.j);
        o4eVar.j = true;
        y1dVarD.b(o4eVar.l, va0Var.b, -1);
        w30Var.b(zcfVar.w0);
        ia3 ia3Var = va0Var.d;
        if (ia3Var != null) {
            w30Var.c(ia3Var);
        }
        return y1dVarD;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final o4e L(o4e o4eVar, hu1 hu1Var) {
        int iH;
        boolean z;
        k5f k5fVar = this.m;
        if (k5fVar == null || k5fVar.c == 2) {
            return o4eVar;
        }
        if (k5fVar.b == 1) {
            return o4eVar;
        }
        this.t = new ydc(hu1Var, new s4e(k5fVar));
        k5f k5fVar2 = this.m;
        k5fVar2.getClass();
        if (k5fVar2.c == 1) {
            hu1 hu1VarC = c();
            hu1VarC.getClass();
            iH = h(hu1VarC, false);
        } else {
            iH = 0;
        }
        k5f k5fVar3 = this.m;
        k5fVar3.getClass();
        Rect rectH = k5fVar3.c == 1 ? hqe.h(o4eVar.g.a) : o4eVar.d;
        Size sizeG = hqe.g(hqe.e(rectH), iH);
        k5f k5fVar4 = this.m;
        k5fVar4.getClass();
        if (k5fVar4.c == 1) {
            hu1 hu1VarC2 = c();
            hu1VarC2.getClass();
            z = hu1VarC2.d() && hu1VarC2.n();
        } else {
            z = false;
        }
        ba0 ba0Var = new ba0(UUID.randomUUID(), o4eVar.f, o4eVar.a, rectH, sizeG, iH, z, true);
        o4e o4eVar2 = (o4e) this.t.J(new ab0(o4eVar, Collections.singletonList(ba0Var))).get(ba0Var);
        Objects.requireNonNull(o4eVar2);
        return o4eVar2;
    }

    @Override // defpackage.mye
    public final pye f(boolean z, sye syeVar) {
        ozd ozdVar = this.p;
        ia3 ia3VarA = syeVar.a(ozdVar.t(), 1);
        if (z) {
            ia3VarA = ia3.s(ia3VarA, ozdVar.a);
        }
        if (ia3VarA == null) {
            return null;
        }
        return ((e3) l(ia3VarA)).r();
    }

    @Override // defpackage.mye
    public final Set j() {
        HashSet hashSet = new HashSet();
        hashSet.add(3);
        return hashSet;
    }

    @Override // defpackage.mye
    public final oye l(ia3 ia3Var) {
        return new e3(fc9.e(ia3Var));
    }

    @Override // defpackage.mye
    public final void s() {
        zcf zcfVar = this.q;
        for (mye myeVar : zcfVar.a) {
            ycf ycfVar = (ycf) zcfVar.c.get(myeVar);
            Objects.requireNonNull(ycfVar);
            myeVar.a(ycfVar, null, null, myeVar.f(true, zcfVar.X));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0188  */
    @Override // defpackage.mye
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.pye u(defpackage.fu1 r12, defpackage.oye r13) {
        /*
            Method dump skipped, instructions count: 590
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nzd.u(fu1, oye):pye");
    }

    @Override // defpackage.mye
    public final void v() {
        for (mye myeVar : this.q.a) {
            myeVar.v();
            myeVar.t();
        }
    }

    @Override // defpackage.mye
    public final void w() {
        Iterator it = this.q.a.iterator();
        while (it.hasNext()) {
            ((mye) it.next()).w();
        }
    }

    @Override // defpackage.mye
    public final va0 x(ia3 ia3Var) {
        this.A.a(ia3Var);
        Object[] objArr = {this.A.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        E(Collections.unmodifiableList(arrayList));
        uwb uwbVarA = this.g.a();
        uwbVarA.e = ia3Var;
        return uwbVarA.i();
    }

    @Override // defpackage.mye
    public final va0 y(va0 va0Var, va0 va0Var2) {
        E(G(e(), i() == null ? null : i().p().d(), this.f, va0Var, va0Var2));
        p();
        return va0Var;
    }

    @Override // defpackage.mye
    public final void z() {
        F();
        zcf zcfVar = this.q;
        for (mye myeVar : zcfVar.a) {
            ycf ycfVar = (ycf) zcfVar.c.get(myeVar);
            Objects.requireNonNull(ycfVar);
            myeVar.D(ycfVar);
        }
    }
}

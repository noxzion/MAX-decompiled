package defpackage;

import com.google.android.exoplayer2.drm.DrmSession$DrmSessionException;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class iy2 implements xjc, jyc, cj7, hj7 {
    public final List A0;
    public final vjc B0;
    public final vjc[] C0;
    public final afc D0;
    public xx2 E0;
    public vu5 F0;
    public gy2 G0;
    public long H0;
    public long I0;
    public int J0;
    public th0 K0;
    public boolean L0;
    public final d64 X;
    public final hyc Y;
    public final af8 Z;
    public final int a;
    public final int[] b;
    public final vu5[] c;
    public final boolean[] o;
    public final lk9 w0;
    public final jj7 x0 = new jj7("ChunkSampleStream");
    public final xp0 y0 = new xp0();
    public final ArrayList z0;

    public iy2(int i, int[] iArr, vu5[] vu5VarArr, d64 d64Var, hyc hycVar, l34 l34Var, long j, mo4 mo4Var, eo4 eo4Var, lk9 lk9Var, af8 af8Var) {
        this.a = i;
        this.b = iArr;
        this.c = vu5VarArr;
        this.X = d64Var;
        this.Y = hycVar;
        this.Z = af8Var;
        this.w0 = lk9Var;
        ArrayList arrayList = new ArrayList();
        this.z0 = arrayList;
        this.A0 = Collections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.C0 = new vjc[length];
        this.o = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        vjc[] vjcVarArr = new vjc[i2];
        mo4Var.getClass();
        vjc vjcVar = new vjc(l34Var, mo4Var, eo4Var);
        this.B0 = vjcVar;
        int i3 = 0;
        iArr2[0] = i;
        vjcVarArr[0] = vjcVar;
        while (i3 < length) {
            vjc vjcVar2 = new vjc(l34Var, null, null);
            this.C0[i3] = vjcVar2;
            int i4 = i3 + 1;
            vjcVarArr[i4] = vjcVar2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.D0 = new afc(iArr2, vjcVarArr);
        this.H0 = j;
        this.I0 = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x0254  */
    @Override // defpackage.jyc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean F(long r60) {
        /*
            Method dump skipped, instructions count: 1178
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iy2.F(long):boolean");
    }

    @Override // defpackage.hj7
    public final void a() {
        vjc vjcVar = this.B0;
        vjcVar.z(true);
        yn4 yn4Var = vjcVar.h;
        if (yn4Var != null) {
            yn4Var.f(vjcVar.e);
            vjcVar.h = null;
            vjcVar.g = null;
        }
        for (vjc vjcVar2 : this.C0) {
            vjcVar2.z(true);
            yn4 yn4Var2 = vjcVar2.h;
            if (yn4Var2 != null) {
                yn4Var2.f(vjcVar2.e);
                vjcVar2.h = null;
                vjcVar2.g = null;
            }
        }
        for (a64 a64Var : this.X.h) {
            pt0 pt0Var = (pt0) a64Var.d;
            if (pt0Var != null) {
                pt0Var.c();
            }
        }
        gy2 gy2Var = this.G0;
        if (gy2Var != null) {
            ly3 ly3Var = (ly3) gy2Var;
            synchronized (ly3Var) {
                vya vyaVar = (vya) ly3Var.C0.remove(this);
                if (vyaVar != null) {
                    vjc vjcVar3 = vyaVar.a;
                    vjcVar3.z(true);
                    yn4 yn4Var3 = vjcVar3.h;
                    if (yn4Var3 != null) {
                        yn4Var3.f(vjcVar3.e);
                        vjcVar3.h = null;
                        vjcVar3.g = null;
                    }
                }
            }
        }
    }

    @Override // defpackage.jyc
    public final boolean b() {
        return this.x0.C();
    }

    @Override // defpackage.xjc
    public final void c() throws DrmSession$DrmSessionException, BehindLiveWindowException {
        jj7 jj7Var = this.x0;
        jj7Var.c();
        this.B0.v();
        if (jj7Var.C()) {
            return;
        }
        d64 d64Var = this.X;
        BehindLiveWindowException behindLiveWindowException = d64Var.l;
        if (behindLiveWindowException != null) {
            throw behindLiveWindowException;
        }
        d64Var.a.c();
    }

    @Override // defpackage.xjc
    public final boolean d() {
        return !n() && this.B0.t(this.L0);
    }

    @Override // defpackage.xjc
    public final int e(long j) {
        if (n()) {
            return 0;
        }
        vjc vjcVar = this.B0;
        int iQ = vjcVar.q(j, this.L0);
        th0 th0Var = this.K0;
        if (th0Var != null) {
            iQ = Math.min(iQ, th0Var.d(0) - vjcVar.o());
        }
        vjcVar.B(iQ);
        t();
        return iQ;
    }

    @Override // defpackage.jyc
    public final long f() {
        if (n()) {
            return this.H0;
        }
        if (this.L0) {
            return Long.MIN_VALUE;
        }
        return l().w0;
    }

    @Override // defpackage.cj7
    public final void g(fj7 fj7Var, long j, long j2, boolean z) {
        xx2 xx2Var = (xx2) fj7Var;
        this.E0 = null;
        this.K0 = null;
        long j3 = xx2Var.a;
        esd esdVar = xx2Var.x0;
        xi7 xi7Var = new xi7(j3, xx2Var.b, esdVar.c, esdVar.o, j, j2, esdVar.b);
        this.w0.getClass();
        this.Z.d(xi7Var, xx2Var.c, this.a, xx2Var.o, xx2Var.X, xx2Var.Y, xx2Var.Z, xx2Var.w0);
        if (z) {
            return;
        }
        if (n()) {
            this.B0.z(false);
            for (vjc vjcVar : this.C0) {
                vjcVar.z(false);
            }
        } else if (xx2Var instanceof th0) {
            ArrayList arrayList = this.z0;
            j(arrayList.size() - 1);
            if (arrayList.isEmpty()) {
                this.H0 = this.I0;
            }
        }
        this.Y.c(this);
    }

    @Override // defpackage.xjc
    public final int h(otf otfVar, m24 m24Var, int i) {
        if (n()) {
            return -3;
        }
        th0 th0Var = this.K0;
        vjc vjcVar = this.B0;
        if (th0Var != null && th0Var.d(0) <= vjcVar.o()) {
            return -3;
        }
        t();
        return vjcVar.y(otfVar, m24Var, i, this.L0);
    }

    public final th0 j(int i) {
        ArrayList arrayList = this.z0;
        th0 th0Var = (th0) arrayList.get(i);
        mze.I(arrayList, i, arrayList.size());
        this.J0 = Math.max(this.J0, arrayList.size());
        int i2 = 0;
        this.B0.k(th0Var.d(0));
        while (true) {
            vjc[] vjcVarArr = this.C0;
            if (i2 >= vjcVarArr.length) {
                return th0Var;
            }
            vjc vjcVar = vjcVarArr[i2];
            i2++;
            vjcVar.k(th0Var.d(i2));
        }
    }

    public final th0 l() {
        return (th0) rf0.e(this.z0, 1);
    }

    public final boolean m(int i) {
        int iO;
        th0 th0Var = (th0) this.z0.get(i);
        if (this.B0.o() > th0Var.d(0)) {
            return true;
        }
        int i2 = 0;
        do {
            vjc[] vjcVarArr = this.C0;
            if (i2 >= vjcVarArr.length) {
                return false;
            }
            iO = vjcVarArr[i2].o();
            i2++;
        } while (iO <= th0Var.d(i2));
        return true;
    }

    public final boolean n() {
        return this.H0 != -9223372036854775807L;
    }

    @Override // defpackage.cj7
    public final void q(fj7 fj7Var, long j, long j2) {
        by2 by2VarA;
        xx2 xx2Var = (xx2) fj7Var;
        this.E0 = null;
        d64 d64Var = this.X;
        d64Var.getClass();
        if (xx2Var instanceof pw6) {
            int iQ = d64Var.i.q(((pw6) xx2Var).o);
            a64[] a64VarArr = d64Var.h;
            a64 a64Var = a64VarArr[iQ];
            if (((vy3) a64Var.g) == null && (by2VarA = ((pt0) a64Var.d).a()) != null) {
                jac jacVar = (jac) a64Var.e;
                a64VarArr[iQ] = new a64(a64Var.b, jacVar, (gj0) a64Var.f, (pt0) a64Var.d, a64Var.c, new xw2(by2VarA, jacVar.c, 2), 0);
            }
        }
        vya vyaVar = d64Var.g;
        if (vyaVar != null) {
            long j3 = vyaVar.d;
            if (j3 == -9223372036854775807L || xx2Var.w0 > j3) {
                vyaVar.d = xx2Var.w0;
            }
            vyaVar.e.o = true;
        }
        long j4 = xx2Var.a;
        esd esdVar = xx2Var.x0;
        xi7 xi7Var = new xi7(j4, xx2Var.b, esdVar.c, esdVar.o, j, j2, esdVar.b);
        this.w0.getClass();
        this.Z.f(xi7Var, xx2Var.c, this.a, xx2Var.o, xx2Var.X, xx2Var.Y, xx2Var.Z, xx2Var.w0);
        this.Y.c(this);
    }

    @Override // defpackage.jyc
    public final long r() {
        long j;
        if (this.L0) {
            return Long.MIN_VALUE;
        }
        if (n()) {
            return this.H0;
        }
        long jMax = this.I0;
        th0 th0VarL = l();
        if (!th0VarL.c()) {
            ArrayList arrayList = this.z0;
            th0VarL = arrayList.size() > 1 ? (th0) rf0.e(arrayList, 2) : null;
        }
        if (th0VarL != null) {
            jMax = Math.max(jMax, th0VarL.w0);
        }
        vjc vjcVar = this.B0;
        synchronized (vjcVar) {
            j = vjcVar.v;
        }
        return Math.max(jMax, j);
    }

    public final void t() {
        int iV = v(this.B0.o(), this.J0 - 1);
        while (true) {
            int i = this.J0;
            if (i > iV) {
                return;
            }
            this.J0 = i + 1;
            th0 th0Var = (th0) this.z0.get(i);
            vu5 vu5Var = th0Var.o;
            if (!vu5Var.equals(this.F0)) {
                this.Z.b(this.a, vu5Var, th0Var.X, th0Var.Y, th0Var.Z);
            }
            this.F0 = vu5Var;
        }
    }

    @Override // defpackage.jyc
    public final void u(long j) {
        jj7 jj7Var = this.x0;
        if (jj7Var.B() || n()) {
            return;
        }
        boolean zC = jj7Var.C();
        ArrayList arrayList = this.z0;
        List list = this.A0;
        d64 d64Var = this.X;
        if (zC) {
            xx2 xx2Var = this.E0;
            xx2Var.getClass();
            boolean z = xx2Var instanceof th0;
            if (z && m(arrayList.size() - 1)) {
                return;
            }
            if (d64Var.l == null ? d64Var.i.u(j, xx2Var, list) : false) {
                jj7Var.o();
                if (z) {
                    this.K0 = (th0) xx2Var;
                    return;
                }
                return;
            }
            return;
        }
        int size = (d64Var.l != null || d64Var.i.length() < 2) ? list.size() : d64Var.i.g(j, list);
        if (size < arrayList.size()) {
            swb.h(!jj7Var.C());
            int size2 = arrayList.size();
            while (true) {
                if (size >= size2) {
                    size = -1;
                    break;
                } else if (!m(size)) {
                    break;
                } else {
                    size++;
                }
            }
            if (size == -1) {
                return;
            }
            long j2 = l().w0;
            th0 th0VarJ = j(size);
            if (arrayList.isEmpty()) {
                this.H0 = this.I0;
            }
            this.L0 = false;
            af8 af8Var = this.Z;
            af8Var.m(new i78(1, this.a, null, 3, null, af8Var.a(th0VarJ.Z), af8Var.a(j2)));
        }
    }

    public final int v(int i, int i2) {
        ArrayList arrayList;
        do {
            i2++;
            arrayList = this.z0;
            if (i2 >= arrayList.size()) {
                return arrayList.size() - 1;
            }
        } while (((th0) arrayList.get(i2)).d(0) <= i);
        return i2 - 1;
    }

    public final void w(gy2 gy2Var) {
        this.G0 = gy2Var;
        vjc vjcVar = this.B0;
        vjcVar.i();
        yn4 yn4Var = vjcVar.h;
        if (yn4Var != null) {
            yn4Var.f(vjcVar.e);
            vjcVar.h = null;
            vjcVar.g = null;
        }
        for (vjc vjcVar2 : this.C0) {
            vjcVar2.i();
            yn4 yn4Var2 = vjcVar2.h;
            if (yn4Var2 != null) {
                yn4Var2.f(vjcVar2.e);
                vjcVar2.h = null;
                vjcVar2.g = null;
            }
        }
        this.x0.F(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0111  */
    @Override // defpackage.cj7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.sz0 y(defpackage.fj7 r33, long r34, long r36, java.io.IOException r38, int r39) {
        /*
            Method dump skipped, instructions count: 704
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iy2.y(fj7, long, long, java.io.IOException, int):sz0");
    }
}

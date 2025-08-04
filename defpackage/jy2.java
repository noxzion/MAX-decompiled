package defpackage;

import android.net.Uri;
import androidx.media3.exoplayer.source.BehindLiveWindowException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class jy2 implements yjc, kyc, dj7, ij7 {
    public final List A0;
    public final wjc B0;
    public final wjc[] C0;
    public final otf D0;
    public zx2 E0;
    public xu5 F0;
    public hy2 G0;
    public long H0;
    public long I0;
    public int J0;
    public uh0 K0;
    public boolean L0;
    public final e64 X;
    public final iyc Y;
    public final jn Z;
    public final int a;
    public final int[] b;
    public final xu5[] c;
    public final boolean[] o;
    public final mk9 w0;
    public final ul7 x0 = new ul7("ChunkSampleStream", 1);
    public final xp0 y0 = new xp0();
    public final ArrayList z0;

    public jy2(int i, int[] iArr, xu5[] xu5VarArr, e64 e64Var, iyc iycVar, l34 l34Var, long j, no4 no4Var, fo4 fo4Var, mk9 mk9Var, jn jnVar) {
        this.a = i;
        this.b = iArr;
        this.c = xu5VarArr;
        this.X = e64Var;
        this.Y = iycVar;
        this.Z = jnVar;
        this.w0 = mk9Var;
        ArrayList arrayList = new ArrayList();
        this.z0 = arrayList;
        this.A0 = Collections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.C0 = new wjc[length];
        this.o = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        wjc[] wjcVarArr = new wjc[i2];
        no4Var.getClass();
        wjc wjcVar = new wjc(l34Var, no4Var, fo4Var);
        this.B0 = wjcVar;
        int i3 = 0;
        iArr2[0] = i;
        wjcVarArr[0] = wjcVar;
        while (i3 < length) {
            wjc wjcVar2 = new wjc(l34Var, null, null);
            this.C0[i3] = wjcVar2;
            int i4 = i3 + 1;
            wjcVarArr[i4] = wjcVar2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.D0 = new otf(iArr2, wjcVarArr);
        this.H0 = j;
        this.I0 = j;
    }

    public final void A(hy2 hy2Var) {
        this.G0 = hy2Var;
        wjc wjcVar = this.B0;
        wjcVar.h();
        zn4 zn4Var = wjcVar.h;
        if (zn4Var != null) {
            zn4Var.f(wjcVar.e);
            wjcVar.h = null;
            wjcVar.g = null;
        }
        for (wjc wjcVar2 : this.C0) {
            wjcVar2.h();
            zn4 zn4Var2 = wjcVar2.h;
            if (zn4Var2 != null) {
                zn4Var2.f(wjcVar2.e);
                wjcVar2.h = null;
                wjcVar2.g = null;
            }
        }
        this.x0.E(this);
    }

    public final fy2 B(int i, long j) {
        int i2 = 0;
        while (true) {
            wjc[] wjcVarArr = this.C0;
            if (i2 >= wjcVarArr.length) {
                throw new IllegalStateException();
            }
            if (this.b[i2] == i) {
                boolean[] zArr = this.o;
                oyb.k(!zArr[i2]);
                zArr[i2] = true;
                wjcVarArr[i2].A(j, true);
                return new fy2(this, this, wjcVarArr[i2], i2);
            }
            i2++;
        }
    }

    @Override // defpackage.dj7
    public final void E(gj7 gj7Var, long j, long j2) {
        zx2 zx2Var = (zx2) gj7Var;
        this.E0 = null;
        e64 e64Var = this.X;
        e64Var.getClass();
        if (zx2Var instanceof qw6) {
            int iS = e64Var.j.s(((qw6) zx2Var).o);
            a64[] a64VarArr = e64Var.i;
            a64 a64Var = a64VarArr[iS];
            if (((wy3) a64Var.g) == null) {
                ay2 ay2Var = (ay2) a64Var.d;
                oyb.l(ay2Var);
                cy2 cy2VarA = ((qt0) ay2Var).a();
                if (cy2VarA != null) {
                    kac kacVar = (kac) a64Var.e;
                    xw2 xw2Var = new xw2(cy2VarA, kacVar.c, 3);
                    a64VarArr[iS] = new a64(a64Var.b, kacVar, (hj0) a64Var.f, (ay2) a64Var.d, a64Var.c, xw2Var, 1);
                }
            }
        }
        wya wyaVar = e64Var.h;
        if (wyaVar != null) {
            long j3 = wyaVar.d;
            if (j3 == -9223372036854775807L || zx2Var.w0 > j3) {
                wyaVar.d = zx2Var.w0;
            }
            wyaVar.e.o = true;
        }
        long j4 = zx2Var.a;
        Uri uri = zx2Var.x0.c;
        yi7 yi7Var = new yi7(j2);
        this.w0.getClass();
        this.Z.z(yi7Var, zx2Var.c, this.a, zx2Var.o, zx2Var.X, zx2Var.Y, zx2Var.Z, zx2Var.w0);
        this.Y.j(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x015f A[LOOP:1: B:64:0x0159->B:66:0x015f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0187 A[LOOP:2: B:68:0x0181->B:70:0x0187, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0237  */
    @Override // defpackage.dj7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.sz0 U(defpackage.gj7 r27, long r28, long r30, java.io.IOException r32, int r33) {
        /*
            Method dump skipped, instructions count: 695
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jy2.U(gj7, long, long, java.io.IOException, int):sz0");
    }

    @Override // defpackage.ij7
    public final void a() {
        wjc wjcVar = this.B0;
        wjcVar.y(true);
        zn4 zn4Var = wjcVar.h;
        if (zn4Var != null) {
            zn4Var.f(wjcVar.e);
            wjcVar.h = null;
            wjcVar.g = null;
        }
        for (wjc wjcVar2 : this.C0) {
            wjcVar2.y(true);
            zn4 zn4Var2 = wjcVar2.h;
            if (zn4Var2 != null) {
                zn4Var2.f(wjcVar2.e);
                wjcVar2.h = null;
                wjcVar2.g = null;
            }
        }
        for (a64 a64Var : this.X.i) {
            ay2 ay2Var = (ay2) a64Var.d;
            if (ay2Var != null) {
                ((qt0) ay2Var).c();
            }
        }
        hy2 hy2Var = this.G0;
        if (hy2Var != null) {
            my3 my3Var = (my3) hy2Var;
            synchronized (my3Var) {
                wya wyaVar = (wya) my3Var.C0.remove(this);
                if (wyaVar != null) {
                    wjc wjcVar3 = wyaVar.a;
                    wjcVar3.y(true);
                    zn4 zn4Var3 = wjcVar3.h;
                    if (zn4Var3 != null) {
                        zn4Var3.f(wjcVar3.e);
                        wjcVar3.h = null;
                        wjcVar3.g = null;
                    }
                }
            }
        }
    }

    @Override // defpackage.kyc
    public final boolean b() {
        return this.x0.A();
    }

    @Override // defpackage.yjc
    public final void c() throws BehindLiveWindowException {
        ul7 ul7Var = this.x0;
        ul7Var.c();
        this.B0.u();
        if (ul7Var.A()) {
            return;
        }
        e64 e64Var = this.X;
        BehindLiveWindowException behindLiveWindowException = e64Var.m;
        if (behindLiveWindowException != null) {
            throw behindLiveWindowException;
        }
        e64Var.a.c();
    }

    @Override // defpackage.yjc
    public final boolean d() {
        return !w() && this.B0.s(this.L0);
    }

    @Override // defpackage.yjc
    public final int e(long j) {
        if (w()) {
            return 0;
        }
        wjc wjcVar = this.B0;
        int iP = wjcVar.p(j, this.L0);
        uh0 uh0Var = this.K0;
        if (uh0Var != null) {
            iP = Math.min(iP, uh0Var.d(0) - wjcVar.n());
        }
        wjcVar.B(iP);
        y();
        return iP;
    }

    @Override // defpackage.kyc
    public final long f() {
        if (w()) {
            return this.H0;
        }
        if (this.L0) {
            return Long.MIN_VALUE;
        }
        return t().w0;
    }

    @Override // defpackage.yjc
    public final int j(qe4 qe4Var, n24 n24Var, int i) {
        if (w()) {
            return -3;
        }
        uh0 uh0Var = this.K0;
        wjc wjcVar = this.B0;
        if (uh0Var != null && uh0Var.d(0) <= wjcVar.n()) {
            return -3;
        }
        y();
        return wjcVar.x(qe4Var, n24Var, i, this.L0);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0275  */
    @Override // defpackage.kyc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m(defpackage.qj7 r64) {
        /*
            Method dump skipped, instructions count: 1261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jy2.m(qj7):boolean");
    }

    public final uh0 n(int i) {
        ArrayList arrayList = this.z0;
        uh0 uh0Var = (uh0) arrayList.get(i);
        oze.X(arrayList, i, arrayList.size());
        this.J0 = Math.max(this.J0, arrayList.size());
        int i2 = 0;
        this.B0.j(uh0Var.d(0));
        while (true) {
            wjc[] wjcVarArr = this.C0;
            if (i2 >= wjcVarArr.length) {
                return uh0Var;
            }
            wjc wjcVar = wjcVarArr[i2];
            i2++;
            wjcVar.j(uh0Var.d(i2));
        }
    }

    public final e64 q() {
        return this.X;
    }

    @Override // defpackage.kyc
    public final long r() {
        long j;
        if (this.L0) {
            return Long.MIN_VALUE;
        }
        if (w()) {
            return this.H0;
        }
        long jMax = this.I0;
        uh0 uh0VarT = t();
        if (!uh0VarT.c()) {
            ArrayList arrayList = this.z0;
            uh0VarT = arrayList.size() > 1 ? (uh0) rf0.e(arrayList, 2) : null;
        }
        if (uh0VarT != null) {
            jMax = Math.max(jMax, uh0VarT.w0);
        }
        wjc wjcVar = this.B0;
        synchronized (wjcVar) {
            j = wjcVar.v;
        }
        return Math.max(jMax, j);
    }

    public final uh0 t() {
        return (uh0) rf0.e(this.z0, 1);
    }

    @Override // defpackage.kyc
    public final void u(long j) {
        ul7 ul7Var = this.x0;
        if (ul7Var.w() || w()) {
            return;
        }
        boolean zA = ul7Var.A();
        ArrayList arrayList = this.z0;
        List list = this.A0;
        e64 e64Var = this.X;
        if (zA) {
            zx2 zx2Var = this.E0;
            zx2Var.getClass();
            boolean z = zx2Var instanceof uh0;
            if (z && v(arrayList.size() - 1)) {
                return;
            }
            if (e64Var.m == null ? e64Var.j.t(j, zx2Var, list) : false) {
                ul7Var.s();
                if (z) {
                    this.K0 = (uh0) zx2Var;
                    return;
                }
                return;
            }
            return;
        }
        int size = (e64Var.m != null || e64Var.j.length() < 2) ? list.size() : e64Var.j.g(j, list);
        if (size < arrayList.size()) {
            oyb.k(!ul7Var.A());
            int size2 = arrayList.size();
            while (true) {
                if (size >= size2) {
                    size = -1;
                    break;
                } else if (!v(size)) {
                    break;
                } else {
                    size++;
                }
            }
            if (size == -1) {
                return;
            }
            long j2 = t().w0;
            uh0 uh0VarN = n(size);
            if (arrayList.isEmpty()) {
                this.H0 = this.I0;
            }
            this.L0 = false;
            jn jnVar = this.Z;
            jnVar.getClass();
            jnVar.P(new i78(1, this.a, null, 3, null, oze.h0(uh0VarN.Z), oze.h0(j2)));
        }
    }

    public final boolean v(int i) {
        int iN;
        uh0 uh0Var = (uh0) this.z0.get(i);
        if (this.B0.n() > uh0Var.d(0)) {
            return true;
        }
        int i2 = 0;
        do {
            wjc[] wjcVarArr = this.C0;
            if (i2 >= wjcVarArr.length) {
                return false;
            }
            iN = wjcVarArr[i2].n();
            i2++;
        } while (iN <= uh0Var.d(i2));
        return true;
    }

    public final boolean w() {
        return this.H0 != -9223372036854775807L;
    }

    @Override // defpackage.dj7
    public final void x(gj7 gj7Var, long j, long j2, boolean z) {
        zx2 zx2Var = (zx2) gj7Var;
        this.E0 = null;
        this.K0 = null;
        long j3 = zx2Var.a;
        Uri uri = zx2Var.x0.c;
        yi7 yi7Var = new yi7(j2);
        this.w0.getClass();
        this.Z.x(yi7Var, zx2Var.c, this.a, zx2Var.o, zx2Var.X, zx2Var.Y, zx2Var.Z, zx2Var.w0);
        if (z) {
            return;
        }
        if (w()) {
            this.B0.y(false);
            for (wjc wjcVar : this.C0) {
                wjcVar.y(false);
            }
        } else if (zx2Var instanceof uh0) {
            ArrayList arrayList = this.z0;
            n(arrayList.size() - 1);
            if (arrayList.isEmpty()) {
                this.H0 = this.I0;
            }
        }
        this.Y.j(this);
    }

    public final void y() {
        int iZ = z(this.B0.n(), this.J0 - 1);
        while (true) {
            int i = this.J0;
            if (i > iZ) {
                return;
            }
            this.J0 = i + 1;
            uh0 uh0Var = (uh0) this.z0.get(i);
            xu5 xu5Var = uh0Var.o;
            if (!xu5Var.equals(this.F0)) {
                this.Z.n(this.a, xu5Var, uh0Var.X, uh0Var.Y, uh0Var.Z);
            }
            this.F0 = xu5Var;
        }
    }

    public final int z(int i, int i2) {
        ArrayList arrayList;
        do {
            i2++;
            arrayList = this.z0;
            if (i2 >= arrayList.size()) {
                return arrayList.size() - 1;
            }
        } while (((uh0) arrayList.get(i2)).d(0) <= i);
        return i2 - 1;
    }
}

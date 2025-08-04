package defpackage;

import android.util.SparseArray;
import androidx.media3.exoplayer.drm.DrmSession$DrmSessionException;
import java.io.EOFException;

/* loaded from: classes.dex */
public class wjc implements bpe {
    public xu5 A;
    public xu5 B;
    public long C;
    public boolean E;
    public long F;
    public boolean G;
    public final pjc a;
    public final no4 d;
    public final fo4 e;
    public ujc f;
    public xu5 g;
    public zn4 h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean w;
    public boolean z;
    public final tu1 b = new tu1();
    public int i = 1000;
    public long[] j = new long[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public zoe[] o = new zoe[1000];
    public final jn c = new jn(new lpa(21), (byte) 0);
    public long t = Long.MIN_VALUE;
    public long u = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public boolean y = true;
    public boolean x = true;
    public boolean D = true;

    public wjc(l34 l34Var, no4 no4Var, fo4 fo4Var) {
        this.d = no4Var;
        this.e = fo4Var;
        this.a = new pjc(l34Var, (byte) 0);
    }

    public final synchronized boolean A(long j, boolean z) {
        int iK;
        try {
            synchronized (this) {
                this.s = 0;
                pjc pjcVar = this.a;
                pjcVar.g = (tx) pjcVar.f;
            }
        } finally {
        }
        int iO = o(0);
        if (r() && j >= this.n[iO] && (j <= this.v || z)) {
            if (this.D) {
                int i = this.p - this.s;
                iK = 0;
                while (true) {
                    if (iK >= i) {
                        if (!z) {
                            i = -1;
                        }
                        iK = i;
                    } else if (this.n[iO] < j) {
                        iO++;
                        if (iO == this.i) {
                            iO = 0;
                        }
                        iK++;
                    }
                }
            } else {
                iK = k(j, iO, this.p - this.s, true);
            }
            if (iK == -1) {
                return false;
            }
            this.t = j;
            this.s += iK;
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void B(int r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            if (r3 < 0) goto Le
            int r0 = r2.s     // Catch: java.lang.Throwable -> Lc
            int r0 = r0 + r3
            int r1 = r2.p     // Catch: java.lang.Throwable -> Lc
            if (r0 > r1) goto Le
            r0 = 1
            goto Lf
        Lc:
            r3 = move-exception
            goto L19
        Le:
            r0 = 0
        Lf:
            defpackage.oyb.d(r0)     // Catch: java.lang.Throwable -> Lc
            int r0 = r2.s     // Catch: java.lang.Throwable -> Lc
            int r0 = r0 + r3
            r2.s = r0     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r2)
            return
        L19:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wjc.B(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x013b A[Catch: all -> 0x00da, TryCatch #1 {all -> 0x00da, blocks: (B:69:0x00bc, B:71:0x00c0, B:75:0x00d6, B:78:0x00dd, B:82:0x00e5, B:87:0x0120, B:110:0x019b, B:112:0x01a4, B:89:0x013b, B:91:0x0144, B:93:0x014d, B:95:0x0161, B:99:0x016a, B:100:0x016f, B:102:0x0175, B:106:0x0183, B:108:0x0188, B:109:0x0198, B:92:0x014b), top: B:118:0x00bc }] */
    @Override // defpackage.bpe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(long r17, int r19, int r20, int r21, defpackage.zoe r22) {
        /*
            Method dump skipped, instructions count: 529
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wjc.a(long, int, int, int, zoe):void");
    }

    @Override // defpackage.bpe
    public final void b(ija ijaVar, int i, int i2) {
        while (true) {
            pjc pjcVar = this.a;
            if (i <= 0) {
                pjcVar.getClass();
                return;
            }
            int iD = pjcVar.d(i);
            tx txVar = (tx) pjcVar.h;
            xc xcVar = (xc) txVar.o;
            ijaVar.e(((int) (pjcVar.c - txVar.b)) + xcVar.b, xcVar.a, iD);
            i -= iD;
            long j = pjcVar.c + iD;
            pjcVar.c = j;
            tx txVar2 = (tx) pjcVar.h;
            if (j == txVar2.c) {
                pjcVar.h = (tx) txVar2.X;
            }
        }
    }

    @Override // defpackage.bpe
    public final int c(jz3 jz3Var, int i, boolean z) throws EOFException {
        pjc pjcVar = this.a;
        int iD = pjcVar.d(i);
        tx txVar = (tx) pjcVar.h;
        xc xcVar = (xc) txVar.o;
        int i2 = jz3Var.read(xcVar.a, ((int) (pjcVar.c - txVar.b)) + xcVar.b, iD);
        if (i2 == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        long j = pjcVar.c + i2;
        pjcVar.c = j;
        tx txVar2 = (tx) pjcVar.h;
        if (j != txVar2.c) {
            return i2;
        }
        pjcVar.h = (tx) txVar2.X;
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005c A[Catch: all -> 0x0059, TryCatch #0 {all -> 0x0059, blocks: (B:4:0x000b, B:8:0x0019, B:13:0x002a, B:15:0x0043, B:19:0x005e, B:81:0x0114, B:73:0x0101, B:76:0x0109, B:18:0x005c), top: B:90:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0113  */
    @Override // defpackage.bpe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(defpackage.xu5 r7) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wjc.e(xu5):void");
    }

    public final long f(int i) {
        this.u = Math.max(this.u, m(i));
        this.p -= i;
        int i2 = this.q + i;
        this.q = i2;
        int i3 = this.r + i;
        this.r = i3;
        int i4 = this.i;
        if (i3 >= i4) {
            this.r = i3 - i4;
        }
        int i5 = this.s - i;
        this.s = i5;
        int i6 = 0;
        if (i5 < 0) {
            this.s = 0;
        }
        while (true) {
            jn jnVar = this.c;
            SparseArray sparseArray = (SparseArray) jnVar.c;
            if (i6 >= sparseArray.size() - 1) {
                break;
            }
            int i7 = i6 + 1;
            if (i2 < sparseArray.keyAt(i7)) {
                break;
            }
            ((nf3) jnVar.o).accept(sparseArray.valueAt(i6));
            sparseArray.removeAt(i6);
            int i8 = jnVar.b;
            if (i8 > 0) {
                jnVar.b = i8 - 1;
            }
            i6 = i7;
        }
        if (this.p != 0) {
            return this.k[this.r];
        }
        int i9 = this.r;
        if (i9 == 0) {
            i9 = this.i;
        }
        return this.k[i9 - 1] + this.l[r7];
    }

    public final void g(long j, boolean z, boolean z2) {
        long jF;
        int i;
        pjc pjcVar = this.a;
        synchronized (this) {
            try {
                int i2 = this.p;
                jF = -1;
                if (i2 != 0) {
                    long[] jArr = this.n;
                    int i3 = this.r;
                    if (j >= jArr[i3]) {
                        if (z2 && (i = this.s) != i2) {
                            i2 = i + 1;
                        }
                        int iK = k(j, i3, i2, z);
                        if (iK != -1) {
                            jF = f(iK);
                        }
                    }
                }
            } finally {
            }
        }
        pjcVar.c(jF);
    }

    public final void h() {
        long jF;
        pjc pjcVar = this.a;
        synchronized (this) {
            int i = this.p;
            jF = i == 0 ? -1L : f(i);
        }
        pjcVar.c(jF);
    }

    public final long i(int i) {
        int i2 = this.q;
        int i3 = this.p;
        int i4 = (i2 + i3) - i;
        boolean z = false;
        oyb.d(i4 >= 0 && i4 <= i3 - this.s);
        int i5 = this.p - i4;
        this.p = i5;
        this.v = Math.max(this.u, m(i5));
        if (i4 == 0 && this.w) {
            z = true;
        }
        this.w = z;
        jn jnVar = this.c;
        SparseArray sparseArray = (SparseArray) jnVar.c;
        for (int size = sparseArray.size() - 1; size >= 0 && i < sparseArray.keyAt(size); size--) {
            ((nf3) jnVar.o).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        jnVar.b = sparseArray.size() > 0 ? Math.min(jnVar.b, sparseArray.size() - 1) : -1;
        int i6 = this.p;
        if (i6 == 0) {
            return 0L;
        }
        return this.k[o(i6 - 1)] + this.l[r9];
    }

    public final void j(int i) {
        long jI = i(i);
        pjc pjcVar = this.a;
        oyb.d(jI <= pjcVar.c);
        pjcVar.c = jI;
        int i2 = pjcVar.b;
        if (jI != 0) {
            tx txVar = (tx) pjcVar.f;
            if (jI != txVar.b) {
                while (pjcVar.c > txVar.c) {
                    txVar = (tx) txVar.X;
                }
                tx txVar2 = (tx) txVar.X;
                txVar2.getClass();
                pjcVar.b(txVar2);
                tx txVar3 = new tx(i2, 5, txVar.c);
                txVar.X = txVar3;
                if (pjcVar.c == txVar.c) {
                    txVar = txVar3;
                }
                pjcVar.h = txVar;
                if (((tx) pjcVar.g) == txVar2) {
                    pjcVar.g = txVar3;
                    return;
                }
                return;
            }
        }
        pjcVar.b((tx) pjcVar.f);
        tx txVar4 = new tx(i2, 5, pjcVar.c);
        pjcVar.f = txVar4;
        pjcVar.g = txVar4;
        pjcVar.h = txVar4;
    }

    public final int k(long j, int i, int i2, boolean z) {
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            long j2 = this.n[i];
            if (j2 > j) {
                return i3;
            }
            if (!z || (this.m[i] & 1) != 0) {
                if (j2 == j) {
                    return i4;
                }
                i3 = i4;
            }
            i++;
            if (i == this.i) {
                i = 0;
            }
        }
        return i3;
    }

    public xu5 l(xu5 xu5Var) {
        if (this.F == 0 || xu5Var.s == Long.MAX_VALUE) {
            return xu5Var;
        }
        uu5 uu5VarA = xu5Var.a();
        uu5VarA.r = xu5Var.s + this.F;
        return uu5VarA.a();
    }

    public final long m(int i) {
        long jMax = Long.MIN_VALUE;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int iO = o(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            jMax = Math.max(jMax, this.n[iO]);
            if ((this.m[iO] & 1) != 0) {
                break;
            }
            iO--;
            if (iO == -1) {
                iO = this.i - 1;
            }
        }
        return jMax;
    }

    public final int n() {
        return this.q + this.s;
    }

    public final int o(int i) {
        int i2 = this.r + i;
        int i3 = this.i;
        return i2 < i3 ? i2 : i2 - i3;
    }

    public final synchronized int p(long j, boolean z) {
        int iO = o(this.s);
        if (r() && j >= this.n[iO]) {
            if (j > this.v && z) {
                return this.p - this.s;
            }
            int iK = k(j, iO, this.p - this.s, true);
            if (iK == -1) {
                return 0;
            }
            return iK;
        }
        return 0;
    }

    public final synchronized xu5 q() {
        return this.y ? null : this.B;
    }

    public final boolean r() {
        return this.s != this.p;
    }

    public final synchronized boolean s(boolean z) {
        xu5 xu5Var;
        boolean z2 = true;
        if (r()) {
            if (((sjc) this.c.s(n())).a != this.g) {
                return true;
            }
            return t(o(this.s));
        }
        if (!z && !this.w && ((xu5Var = this.B) == null || xu5Var == this.g)) {
            z2 = false;
        }
        return z2;
    }

    public final boolean t(int i) {
        zn4 zn4Var = this.h;
        return zn4Var == null || zn4Var.getState() == 4 || ((this.m[i] & 1073741824) == 0 && this.h.b());
    }

    public final void u() {
        zn4 zn4Var = this.h;
        if (zn4Var == null || zn4Var.getState() != 1) {
            return;
        }
        DrmSession$DrmSessionException drmSession$DrmSessionExceptionD = this.h.d();
        drmSession$DrmSessionExceptionD.getClass();
        throw drmSession$DrmSessionExceptionD;
    }

    public final void v(xu5 xu5Var, qe4 qe4Var) {
        xu5 xu5VarA;
        xu5 xu5Var2 = this.g;
        boolean z = xu5Var2 == null;
        xn4 xn4Var = xu5Var2 == null ? null : xu5Var2.r;
        this.g = xu5Var;
        xn4 xn4Var2 = xu5Var.r;
        no4 no4Var = this.d;
        if (no4Var != null) {
            int iD = no4Var.d(xu5Var);
            uu5 uu5VarA = xu5Var.a();
            uu5VarA.J = iD;
            xu5VarA = uu5VarA.a();
        } else {
            xu5VarA = xu5Var;
        }
        qe4Var.c = xu5VarA;
        qe4Var.b = this.h;
        if (no4Var == null) {
            return;
        }
        if (z || !oze.a(xn4Var, xn4Var2)) {
            zn4 zn4Var = this.h;
            fo4 fo4Var = this.e;
            zn4 zn4VarA = no4Var.a(fo4Var, xu5Var);
            this.h = zn4VarA;
            qe4Var.b = zn4VarA;
            if (zn4Var != null) {
                zn4Var.f(fo4Var);
            }
        }
    }

    public final synchronized long w() {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return r() ? this.j[o(this.s)] : this.C;
    }

    public final int x(qe4 qe4Var, n24 n24Var, int i, boolean z) {
        int i2;
        boolean z2 = (i & 2) != 0;
        tu1 tu1Var = this.b;
        synchronized (this) {
            try {
                n24Var.Y = false;
                i2 = -3;
                if (r()) {
                    xu5 xu5Var = ((sjc) this.c.s(n())).a;
                    if (!z2 && xu5Var == this.g) {
                        int iO = o(this.s);
                        if (t(iO)) {
                            n24Var.b = this.m[iO];
                            if (this.s == this.p - 1 && (z || this.w)) {
                                n24Var.a(536870912);
                            }
                            n24Var.Z = this.n[iO];
                            tu1Var.a = this.l[iO];
                            tu1Var.b = this.k[iO];
                            tu1Var.c = this.o[iO];
                            i2 = -4;
                        } else {
                            n24Var.Y = true;
                        }
                    }
                    v(xu5Var, qe4Var);
                    i2 = -5;
                } else {
                    if (!z && !this.w) {
                        xu5 xu5Var2 = this.B;
                        if (xu5Var2 == null || (!z2 && xu5Var2 == this.g)) {
                        }
                        v(xu5Var2, qe4Var);
                        i2 = -5;
                    }
                    n24Var.b = 4;
                    n24Var.Z = Long.MIN_VALUE;
                    i2 = -4;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i2 == -4 && !n24Var.f(4)) {
            boolean z3 = (i & 1) != 0;
            if ((i & 4) == 0) {
                if (z3) {
                    pjc pjcVar = this.a;
                    pjc.j((tx) pjcVar.g, n24Var, this.b, (ija) pjcVar.e);
                } else {
                    pjc pjcVar2 = this.a;
                    pjcVar2.g = pjc.j((tx) pjcVar2.g, n24Var, this.b, (ija) pjcVar2.e);
                }
            }
            if (!z3) {
                this.s++;
            }
        }
        return i2;
    }

    public final void y(boolean z) {
        jn jnVar;
        SparseArray sparseArray;
        pjc pjcVar = this.a;
        pjcVar.b((tx) pjcVar.f);
        tx txVar = (tx) pjcVar.f;
        int i = 0;
        oyb.k(((xc) txVar.o) == null);
        txVar.b = 0L;
        txVar.c = pjcVar.b;
        tx txVar2 = (tx) pjcVar.f;
        pjcVar.g = txVar2;
        pjcVar.h = txVar2;
        pjcVar.c = 0L;
        ((l34) pjcVar.d).d();
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.x = true;
        this.t = Long.MIN_VALUE;
        this.u = Long.MIN_VALUE;
        this.v = Long.MIN_VALUE;
        this.w = false;
        while (true) {
            jnVar = this.c;
            sparseArray = (SparseArray) jnVar.c;
            if (i >= sparseArray.size()) {
                break;
            }
            ((nf3) jnVar.o).accept(sparseArray.valueAt(i));
            i++;
        }
        jnVar.b = -1;
        sparseArray.clear();
        if (z) {
            this.A = null;
            this.B = null;
            this.y = true;
            this.D = true;
        }
    }

    public final synchronized boolean z(int i) {
        synchronized (this) {
            this.s = 0;
            pjc pjcVar = this.a;
            pjcVar.g = (tx) pjcVar.f;
        }
        int i2 = this.q;
        if (i >= i2 && i <= this.p + i2) {
            this.t = Long.MIN_VALUE;
            this.s = i - i2;
            return true;
        }
        return false;
    }
}

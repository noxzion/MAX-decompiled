package defpackage;

import android.util.SparseArray;
import com.google.android.exoplayer2.drm.DrmSession$DrmSessionException;
import java.io.EOFException;

/* loaded from: classes.dex */
public class vjc implements ape {
    public vu5 A;
    public vu5 B;
    public int C;
    public boolean D;
    public boolean E;
    public long F;
    public boolean G;
    public final pjc a;
    public final mo4 d;
    public final eo4 e;
    public tjc f;
    public vu5 g;
    public yn4 h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean w;
    public boolean z;
    public final tu1 b = new tu1();
    public int i = 1000;
    public int[] j = new int[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public yoe[] o = new yoe[1000];
    public final jn c = new jn(new lpa(20));
    public long t = Long.MIN_VALUE;
    public long u = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public boolean y = true;
    public boolean x = true;

    public vjc(l34 l34Var, mo4 mo4Var, eo4 eo4Var) {
        this.d = mo4Var;
        this.e = eo4Var;
        this.a = new pjc(l34Var);
    }

    public final synchronized boolean A(long j, boolean z) {
        synchronized (this) {
            this.s = 0;
            pjc pjcVar = this.a;
            pjcVar.g = (tx) pjcVar.f;
        }
        int iP = p(0);
        if (s() && j >= this.n[iP] && (j <= this.v || z)) {
            int iL = l(j, iP, this.p - this.s, true);
            if (iL == -1) {
                return false;
            }
            this.t = j;
            this.s += iL;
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
            defpackage.swb.e(r0)     // Catch: java.lang.Throwable -> Lc
            int r0 = r2.s     // Catch: java.lang.Throwable -> Lc
            int r0 = r0 + r3
            r2.s = r0     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r2)
            return
        L19:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vjc.B(int):void");
    }

    @Override // defpackage.ape
    public final int a(iz3 iz3Var, int i, boolean z) throws EOFException {
        pjc pjcVar = this.a;
        int iD = pjcVar.d(i);
        tx txVar = (tx) pjcVar.h;
        wc wcVar = (wc) txVar.o;
        int i2 = iz3Var.read(wcVar.a, ((int) (pjcVar.c - txVar.b)) + wcVar.b, iD);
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

    /* JADX WARN: Removed duplicated region for block: B:24:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0139 A[Catch: all -> 0x00d8, TryCatch #1 {all -> 0x00d8, blocks: (B:69:0x00ba, B:71:0x00be, B:75:0x00d4, B:78:0x00db, B:82:0x00e3, B:87:0x011e, B:110:0x019b, B:112:0x01a4, B:89:0x0139, B:91:0x013d, B:93:0x0148, B:95:0x0161, B:99:0x016a, B:100:0x016f, B:102:0x0175, B:106:0x0183, B:108:0x0188, B:109:0x0198, B:92:0x0146), top: B:118:0x00ba }] */
    @Override // defpackage.ape
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(long r17, int r19, int r20, int r21, defpackage.yoe r22) {
        /*
            Method dump skipped, instructions count: 529
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vjc.b(long, int, int, int, yoe):void");
    }

    @Override // defpackage.ape
    public final void c(int i, yze yzeVar) {
        while (true) {
            pjc pjcVar = this.a;
            if (i <= 0) {
                pjcVar.getClass();
                return;
            }
            int iD = pjcVar.d(i);
            tx txVar = (tx) pjcVar.h;
            wc wcVar = (wc) txVar.o;
            yzeVar.g(((int) (pjcVar.c - txVar.b)) + wcVar.b, wcVar.a, iD);
            i -= iD;
            long j = pjcVar.c + iD;
            pjcVar.c = j;
            tx txVar2 = (tx) pjcVar.h;
            if (j == txVar2.c) {
                pjcVar.h = (tx) txVar2.X;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005c A[Catch: all -> 0x0059, TryCatch #0 {all -> 0x0059, blocks: (B:4:0x000b, B:8:0x0019, B:13:0x002a, B:15:0x0043, B:19:0x005e, B:81:0x0112, B:73:0x00ff, B:76:0x0107, B:18:0x005c), top: B:90:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0111  */
    @Override // defpackage.ape
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(defpackage.vu5 r6) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vjc.d(vu5):void");
    }

    public final long g(int i) {
        this.u = Math.max(this.u, n(i));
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
            ((lpa) jnVar.o).accept(sparseArray.valueAt(i6));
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

    public final void h(long j, boolean z, boolean z2) {
        long jG;
        int i;
        pjc pjcVar = this.a;
        synchronized (this) {
            try {
                int i2 = this.p;
                jG = -1;
                if (i2 != 0) {
                    long[] jArr = this.n;
                    int i3 = this.r;
                    if (j >= jArr[i3]) {
                        if (z2 && (i = this.s) != i2) {
                            i2 = i + 1;
                        }
                        int iL = l(j, i3, i2, z);
                        if (iL != -1) {
                            jG = g(iL);
                        }
                    }
                }
            } finally {
            }
        }
        pjcVar.c(jG);
    }

    public final void i() {
        long jG;
        pjc pjcVar = this.a;
        synchronized (this) {
            int i = this.p;
            jG = i == 0 ? -1L : g(i);
        }
        pjcVar.c(jG);
    }

    public final long j(int i) {
        int i2 = this.q;
        int i3 = this.p;
        int i4 = (i2 + i3) - i;
        boolean z = false;
        swb.e(i4 >= 0 && i4 <= i3 - this.s);
        int i5 = this.p - i4;
        this.p = i5;
        this.v = Math.max(this.u, n(i5));
        if (i4 == 0 && this.w) {
            z = true;
        }
        this.w = z;
        jn jnVar = this.c;
        SparseArray sparseArray = (SparseArray) jnVar.c;
        for (int size = sparseArray.size() - 1; size >= 0 && i < sparseArray.keyAt(size); size--) {
            ((lpa) jnVar.o).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        jnVar.b = sparseArray.size() > 0 ? Math.min(jnVar.b, sparseArray.size() - 1) : -1;
        int i6 = this.p;
        if (i6 == 0) {
            return 0L;
        }
        return this.k[p(i6 - 1)] + this.l[r9];
    }

    public final void k(int i) {
        long j = j(i);
        pjc pjcVar = this.a;
        swb.e(j <= pjcVar.c);
        pjcVar.c = j;
        int i2 = pjcVar.b;
        if (j != 0) {
            tx txVar = (tx) pjcVar.f;
            if (j != txVar.b) {
                while (pjcVar.c > txVar.c) {
                    txVar = (tx) txVar.X;
                }
                tx txVar2 = (tx) txVar.X;
                txVar2.getClass();
                pjcVar.a(txVar2);
                tx txVar3 = new tx(i2, 4, txVar.c);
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
        pjcVar.a((tx) pjcVar.f);
        tx txVar4 = new tx(i2, 4, pjcVar.c);
        pjcVar.f = txVar4;
        pjcVar.g = txVar4;
        pjcVar.h = txVar4;
    }

    public final int l(long j, int i, int i2, boolean z) {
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

    public vu5 m(vu5 vu5Var) {
        if (this.F == 0 || vu5Var.E0 == Long.MAX_VALUE) {
            return vu5Var;
        }
        tu5 tu5VarA = vu5Var.a();
        tu5VarA.o = vu5Var.E0 + this.F;
        return tu5VarA.a();
    }

    public final long n(int i) {
        long jMax = Long.MIN_VALUE;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int iP = p(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            jMax = Math.max(jMax, this.n[iP]);
            if ((this.m[iP] & 1) != 0) {
                break;
            }
            iP--;
            if (iP == -1) {
                iP = this.i - 1;
            }
        }
        return jMax;
    }

    public final int o() {
        return this.q + this.s;
    }

    public final int p(int i) {
        int i2 = this.r + i;
        int i3 = this.i;
        return i2 < i3 ? i2 : i2 - i3;
    }

    public final synchronized int q(long j, boolean z) {
        int iP = p(this.s);
        if (s() && j >= this.n[iP]) {
            if (j > this.v && z) {
                return this.p - this.s;
            }
            int iL = l(j, iP, this.p - this.s, true);
            if (iL == -1) {
                return 0;
            }
            return iL;
        }
        return 0;
    }

    public final synchronized vu5 r() {
        return this.y ? null : this.B;
    }

    public final boolean s() {
        return this.s != this.p;
    }

    public final synchronized boolean t(boolean z) {
        vu5 vu5Var;
        boolean z2 = true;
        if (s()) {
            if (((rjc) this.c.s(o())).a != this.g) {
                return true;
            }
            return u(p(this.s));
        }
        if (!z && !this.w && ((vu5Var = this.B) == null || vu5Var == this.g)) {
            z2 = false;
        }
        return z2;
    }

    public final boolean u(int i) {
        yn4 yn4Var = this.h;
        return yn4Var == null || yn4Var.getState() == 4 || ((this.m[i] & 1073741824) == 0 && this.h.b());
    }

    public final void v() throws DrmSession$DrmSessionException {
        yn4 yn4Var = this.h;
        if (yn4Var == null || yn4Var.getState() != 1) {
            return;
        }
        DrmSession$DrmSessionException drmSession$DrmSessionExceptionD = this.h.d();
        drmSession$DrmSessionExceptionD.getClass();
        throw drmSession$DrmSessionExceptionD;
    }

    public final void w(vu5 vu5Var, otf otfVar) {
        vu5 vu5VarA;
        vu5 vu5Var2 = this.g;
        boolean z = vu5Var2 == null;
        wn4 wn4Var = z ? null : vu5Var2.D0;
        this.g = vu5Var;
        wn4 wn4Var2 = vu5Var.D0;
        mo4 mo4Var = this.d;
        if (mo4Var != null) {
            int iB = mo4Var.b(vu5Var);
            tu5 tu5VarA = vu5Var.a();
            tu5VarA.D = iB;
            vu5VarA = tu5VarA.a();
        } else {
            vu5VarA = vu5Var;
        }
        otfVar.b = vu5VarA;
        otfVar.a = this.h;
        if (mo4Var == null) {
            return;
        }
        if (z || !mze.a(wn4Var, wn4Var2)) {
            yn4 yn4Var = this.h;
            eo4 eo4Var = this.e;
            yn4 yn4VarA = mo4Var.a(eo4Var, vu5Var);
            this.h = yn4VarA;
            otfVar.a = yn4VarA;
            if (yn4Var != null) {
                yn4Var.f(eo4Var);
            }
        }
    }

    public final synchronized int x() {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return s() ? this.j[p(this.s)] : this.C;
    }

    public final int y(otf otfVar, m24 m24Var, int i, boolean z) {
        int i2;
        boolean z2 = (i & 2) != 0;
        tu1 tu1Var = this.b;
        synchronized (this) {
            try {
                m24Var.X = false;
                i2 = -3;
                if (s()) {
                    vu5 vu5Var = ((rjc) this.c.s(o())).a;
                    if (!z2 && vu5Var == this.g) {
                        int iP = p(this.s);
                        if (u(iP)) {
                            m24Var.b = this.m[iP];
                            long j = this.n[iP];
                            m24Var.Y = j;
                            if (j < this.t) {
                                m24Var.a(Integer.MIN_VALUE);
                            }
                            tu1Var.a = this.l[iP];
                            tu1Var.b = this.k[iP];
                            tu1Var.c = this.o[iP];
                            i2 = -4;
                        } else {
                            m24Var.X = true;
                        }
                    }
                    w(vu5Var, otfVar);
                    i2 = -5;
                } else {
                    if (!z && !this.w) {
                        vu5 vu5Var2 = this.B;
                        if (vu5Var2 == null || (!z2 && vu5Var2 == this.g)) {
                        }
                        w(vu5Var2, otfVar);
                        i2 = -5;
                    }
                    m24Var.b = 4;
                    i2 = -4;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i2 == -4 && !m24Var.f(4)) {
            boolean z3 = (i & 1) != 0;
            if ((i & 4) == 0) {
                if (z3) {
                    pjc pjcVar = this.a;
                    pjc.i((tx) pjcVar.g, m24Var, this.b, (yze) pjcVar.e);
                } else {
                    pjc pjcVar2 = this.a;
                    pjcVar2.g = pjc.i((tx) pjcVar2.g, m24Var, this.b, (yze) pjcVar2.e);
                }
            }
            if (!z3) {
                this.s++;
            }
        }
        return i2;
    }

    public final void z(boolean z) {
        jn jnVar;
        SparseArray sparseArray;
        pjc pjcVar = this.a;
        pjcVar.a((tx) pjcVar.f);
        tx txVar = (tx) pjcVar.f;
        int i = 0;
        swb.h(((wc) txVar.o) == null);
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
            ((lpa) jnVar.o).accept(sparseArray.valueAt(i));
            i++;
        }
        jnVar.b = -1;
        sparseArray.clear();
        if (z) {
            this.A = null;
            this.B = null;
            this.y = true;
        }
    }
}

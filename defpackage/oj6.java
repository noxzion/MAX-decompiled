package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes.dex */
public final class oj6 implements cj7, hj7, jyc, h75, tjc {
    public static final Set n1 = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final int A0;
    public final ud B0;
    public final ArrayList C0;
    public final List D0;
    public final ij6 E0;
    public final ij6 F0;
    public final Handler G0;
    public final ArrayList H0;
    public final Map I0;
    public xx2 J0;
    public mj6[] K0;
    public int[] L0;
    public final HashSet M0;
    public final SparseIntArray N0;
    public kj6 O0;
    public int P0;
    public int Q0;
    public boolean R0;
    public boolean S0;
    public int T0;
    public vu5 U0;
    public vu5 V0;
    public boolean W0;
    public final l34 X;
    public voe X0;
    public final vu5 Y;
    public Set Y0;
    public final mo4 Z;
    public int[] Z0;
    public final String a;
    public int a1;
    public final int b;
    public boolean b1;
    public final bi6 c;
    public boolean[] c1;
    public boolean[] d1;
    public long e1;
    public long f1;
    public boolean g1;
    public boolean h1;
    public boolean i1;
    public boolean j1;
    public long k1;
    public wn4 l1;
    public zh6 m1;
    public final th6 o;
    public final eo4 w0;
    public final lk9 x0;
    public final jj7 y0 = new jj7("Loader:HlsSampleStreamWrapper");
    public final af8 z0;

    /* JADX WARN: Type inference failed for: r1v12, types: [ij6] */
    /* JADX WARN: Type inference failed for: r1v13, types: [ij6] */
    public oj6(String str, int i, bi6 bi6Var, th6 th6Var, Map map, l34 l34Var, long j, vu5 vu5Var, mo4 mo4Var, eo4 eo4Var, lk9 lk9Var, af8 af8Var, int i2) {
        this.a = str;
        this.b = i;
        this.c = bi6Var;
        this.o = th6Var;
        this.I0 = map;
        this.X = l34Var;
        this.Y = vu5Var;
        this.Z = mo4Var;
        this.w0 = eo4Var;
        this.x0 = lk9Var;
        this.z0 = af8Var;
        this.A0 = i2;
        ud udVar = new ud(9, (byte) 0);
        udVar.c = null;
        udVar.b = false;
        udVar.o = null;
        this.B0 = udVar;
        this.L0 = new int[0];
        Set set = n1;
        this.M0 = new HashSet(set.size());
        this.N0 = new SparseIntArray(set.size());
        this.K0 = new mj6[0];
        this.d1 = new boolean[0];
        this.c1 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.C0 = arrayList;
        this.D0 = Collections.unmodifiableList(arrayList);
        this.H0 = new ArrayList();
        final int i3 = 0;
        this.E0 = new Runnable(this) { // from class: ij6
            public final /* synthetic */ oj6 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i3) {
                    case 0:
                        this.b.t();
                        break;
                    default:
                        oj6 oj6Var = this.b;
                        oj6Var.R0 = true;
                        oj6Var.t();
                        break;
                }
            }
        };
        final int i4 = 1;
        this.F0 = new Runnable(this) { // from class: ij6
            public final /* synthetic */ oj6 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i4) {
                    case 0:
                        this.b.t();
                        break;
                    default:
                        oj6 oj6Var = this.b;
                        oj6Var.R0 = true;
                        oj6Var.t();
                        break;
                }
            }
        };
        this.G0 = mze.m(null);
        this.e1 = j;
        this.f1 = j;
    }

    public static vu5 h(vu5 vu5Var, vu5 vu5Var2, boolean z) {
        String strC;
        String strQ;
        if (vu5Var == null) {
            return vu5Var2;
        }
        String str = vu5Var2.A0;
        int iG = b49.g(str);
        String str2 = vu5Var.x0;
        if (mze.p(iG, str2) == 1) {
            strQ = mze.q(iG, str2);
            strC = b49.c(strQ);
        } else {
            String strA = b49.a(str2, str);
            strC = str;
            strQ = strA;
        }
        tu5 tu5VarA = vu5Var2.a();
        tu5VarA.a = vu5Var.a;
        tu5VarA.b = vu5Var.b;
        tu5VarA.c = vu5Var.c;
        tu5VarA.d = vu5Var.o;
        tu5VarA.e = vu5Var.X;
        tu5VarA.f = z ? vu5Var.Y : -1;
        tu5VarA.g = z ? vu5Var.Z : -1;
        tu5VarA.h = strQ;
        if (iG == 2) {
            tu5VarA.p = vu5Var.F0;
            tu5VarA.q = vu5Var.G0;
            tu5VarA.r = vu5Var.H0;
        }
        if (strC != null) {
            tu5VarA.k = strC;
        }
        int i = vu5Var.N0;
        if (i != -1 && iG == 1) {
            tu5VarA.x = i;
        }
        y29 y29Var = vu5Var.y0;
        if (y29Var != null) {
            y29 y29Var2 = vu5Var2.y0;
            if (y29Var2 != null) {
                w29[] w29VarArr = y29Var.a;
                if (w29VarArr.length == 0) {
                    y29Var = y29Var2;
                } else {
                    w29[] w29VarArr2 = y29Var2.a;
                    Object[] objArrCopyOf = Arrays.copyOf(w29VarArr2, w29VarArr2.length + w29VarArr.length);
                    System.arraycopy(w29VarArr, 0, objArrCopyOf, w29VarArr2.length, w29VarArr.length);
                    y29Var = new y29((w29[]) objArrCopyOf);
                }
            }
            tu5VarA.i = y29Var;
        }
        return new vu5(tu5VarA);
    }

    public static int m(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 3;
    }

    public final boolean A(long j, boolean z) {
        this.e1 = j;
        if (n()) {
            this.f1 = j;
            return true;
        }
        if (this.R0 && !z) {
            int length = this.K0.length;
            for (int i = 0; i < length; i++) {
                if (this.K0[i].A(j, false) || (!this.d1[i] && this.b1)) {
                }
            }
            return false;
        }
        this.f1 = j;
        this.i1 = false;
        this.C0.clear();
        jj7 jj7Var = this.y0;
        if (jj7Var.C()) {
            if (this.R0) {
                for (mj6 mj6Var : this.K0) {
                    mj6Var.i();
                }
            }
            jj7Var.o();
        } else {
            jj7Var.c = null;
            z();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v15, types: [xp4] */
    @Override // defpackage.h75
    public final ape B(int i, int i2) {
        Integer numValueOf = Integer.valueOf(i2);
        Set set = n1;
        boolean zContains = set.contains(numValueOf);
        HashSet hashSet = this.M0;
        SparseIntArray sparseIntArray = this.N0;
        mj6 mj6Var = null;
        if (zContains) {
            swb.e(set.contains(Integer.valueOf(i2)));
            int i3 = sparseIntArray.get(i2, -1);
            if (i3 != -1) {
                if (hashSet.add(Integer.valueOf(i2))) {
                    this.L0[i3] = i;
                }
                mj6Var = this.L0[i3] == i ? this.K0[i3] : new xp4();
            }
        } else {
            int i4 = 0;
            while (true) {
                mj6[] mj6VarArr = this.K0;
                if (i4 >= mj6VarArr.length) {
                    break;
                }
                if (this.L0[i4] == i) {
                    mj6Var = mj6VarArr[i4];
                    break;
                }
                i4++;
            }
        }
        if (mj6Var == null) {
            if (this.j1) {
                return new xp4();
            }
            int length = this.K0.length;
            boolean z = i2 == 1 || i2 == 2;
            mj6Var = new mj6(this.X, this.Z, this.w0, this.I0);
            mj6Var.t = this.e1;
            if (z) {
                mj6Var.I = this.l1;
                mj6Var.z = true;
            }
            long j = this.k1;
            if (mj6Var.F != j) {
                mj6Var.F = j;
                mj6Var.z = true;
            }
            zh6 zh6Var = this.m1;
            if (zh6Var != null) {
                mj6Var.C = zh6Var.z0;
            }
            mj6Var.f = this;
            int i5 = length + 1;
            int[] iArrCopyOf = Arrays.copyOf(this.L0, i5);
            this.L0 = iArrCopyOf;
            iArrCopyOf[length] = i;
            mj6[] mj6VarArr2 = this.K0;
            int i6 = mze.a;
            Object[] objArrCopyOf = Arrays.copyOf(mj6VarArr2, mj6VarArr2.length + 1);
            objArrCopyOf[mj6VarArr2.length] = mj6Var;
            this.K0 = (mj6[]) objArrCopyOf;
            boolean[] zArrCopyOf = Arrays.copyOf(this.d1, i5);
            this.d1 = zArrCopyOf;
            zArrCopyOf[length] = z;
            this.b1 |= z;
            hashSet.add(Integer.valueOf(i2));
            sparseIntArray.append(i2, length);
            if (m(i2) > m(this.P0)) {
                this.Q0 = length;
                this.P0 = i2;
            }
            this.c1 = Arrays.copyOf(this.c1, i5);
        }
        if (i2 != 5) {
            return mj6Var;
        }
        if (this.O0 == null) {
            this.O0 = new kj6(mj6Var, this.A0);
        }
        return this.O0;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x024e A[PHI: r9
  0x024e: PHI (r9v13 sh6) = (r9v12 sh6), (r9v22 sh6) binds: [B:92:0x0219, B:100:0x023a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0535  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c0 A[PHI: r1
  0x00c0: PHI (r1v17 long) = (r1v16 long), (r1v16 long), (r1v64 long) binds: [B:39:0x009d, B:41:0x00a1, B:43:0x00b6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x021b  */
    @Override // defpackage.jyc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean F(long r56) {
        /*
            Method dump skipped, instructions count: 1342
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oj6.F(long):boolean");
    }

    @Override // defpackage.h75
    public final void K(utc utcVar) {
    }

    @Override // defpackage.hj7
    public final void a() {
        for (mj6 mj6Var : this.K0) {
            mj6Var.z(true);
            yn4 yn4Var = mj6Var.h;
            if (yn4Var != null) {
                yn4Var.f(mj6Var.e);
                mj6Var.h = null;
                mj6Var.g = null;
            }
        }
    }

    @Override // defpackage.jyc
    public final boolean b() {
        return this.y0.C();
    }

    @Override // defpackage.tjc
    public final void c() {
        this.G0.post(this.E0);
    }

    public final void d() {
        swb.h(this.S0);
        this.X0.getClass();
        this.Y0.getClass();
    }

    public final voe e(toe[] toeVarArr) {
        for (int i = 0; i < toeVarArr.length; i++) {
            toe toeVar = toeVarArr[i];
            vu5[] vu5VarArr = new vu5[toeVar.a];
            for (int i2 = 0; i2 < toeVar.a; i2++) {
                vu5 vu5Var = toeVar.c[i2];
                int iB = this.Z.b(vu5Var);
                tu5 tu5VarA = vu5Var.a();
                tu5VarA.D = iB;
                vu5VarArr[i2] = tu5VarA.a();
            }
            toeVarArr[i] = new toe(toeVar.b, vu5VarArr);
        }
        return new voe(toeVarArr);
    }

    @Override // defpackage.jyc
    public final long f() {
        if (n()) {
            return this.f1;
        }
        if (this.i1) {
            return Long.MIN_VALUE;
        }
        return l().w0;
    }

    @Override // defpackage.cj7
    public final void g(fj7 fj7Var, long j, long j2, boolean z) {
        xx2 xx2Var = (xx2) fj7Var;
        this.J0 = null;
        long j3 = xx2Var.a;
        esd esdVar = xx2Var.x0;
        xi7 xi7Var = new xi7(j3, xx2Var.b, esdVar.c, esdVar.o, j, j2, esdVar.b);
        this.x0.getClass();
        this.z0.d(xi7Var, xx2Var.c, this.b, xx2Var.o, xx2Var.X, xx2Var.Y, xx2Var.Z, xx2Var.w0);
        if (z) {
            return;
        }
        if (n() || this.T0 == 0) {
            z();
        }
        if (this.T0 > 0) {
            this.c.c(this);
        }
    }

    public final void j(int i) {
        ArrayList arrayList;
        swb.h(!this.y0.C());
        int i2 = i;
        loop0: while (true) {
            arrayList = this.C0;
            if (i2 >= arrayList.size()) {
                i2 = -1;
                break;
            }
            int i3 = i2;
            while (true) {
                if (i3 >= arrayList.size()) {
                    zh6 zh6Var = (zh6) arrayList.get(i2);
                    for (int i4 = 0; i4 < this.K0.length; i4++) {
                        if (this.K0[i4].o() > zh6Var.f(i4)) {
                            break;
                        }
                    }
                    break loop0;
                }
                if (((zh6) arrayList.get(i3)).C0) {
                    break;
                } else {
                    i3++;
                }
            }
            i2++;
        }
        if (i2 == -1) {
            return;
        }
        long j = l().w0;
        zh6 zh6Var2 = (zh6) arrayList.get(i2);
        mze.I(arrayList, i2, arrayList.size());
        for (int i5 = 0; i5 < this.K0.length; i5++) {
            this.K0[i5].k(zh6Var2.f(i5));
        }
        if (arrayList.isEmpty()) {
            this.f1 = this.e1;
        } else {
            ((zh6) gwf.t(arrayList)).Y0 = true;
        }
        this.i1 = false;
        int i6 = this.P0;
        long j2 = zh6Var2.Z;
        af8 af8Var = this.z0;
        af8Var.m(new i78(1, i6, null, 3, null, af8Var.a(j2), af8Var.a(j)));
    }

    public final zh6 l() {
        return (zh6) rf0.e(this.C0, 1);
    }

    public final boolean n() {
        return this.f1 != -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.cj7
    public final void q(fj7 fj7Var, long j, long j2) {
        xx2 xx2Var = (xx2) fj7Var;
        this.J0 = null;
        th6 th6Var = this.o;
        th6Var.getClass();
        if (xx2Var instanceof mh6) {
            mh6 mh6Var = (mh6) xx2Var;
            th6Var.m = mh6Var.y0;
            Uri uri = mh6Var.b.a;
            byte[] bArr = mh6Var.A0;
            bArr.getClass();
            nfc nfcVar = th6Var.j;
            nfcVar.getClass();
            uri.getClass();
        }
        long j3 = xx2Var.a;
        esd esdVar = xx2Var.x0;
        xi7 xi7Var = new xi7(j3, xx2Var.b, esdVar.c, esdVar.o, j, j2, esdVar.b);
        this.x0.getClass();
        this.z0.f(xi7Var, xx2Var.c, this.b, xx2Var.o, xx2Var.X, xx2Var.Y, xx2Var.Z, xx2Var.w0);
        if (this.S0) {
            this.c.c(this);
        } else {
            F(this.e1);
        }
    }

    @Override // defpackage.jyc
    public final long r() {
        long j;
        if (this.i1) {
            return Long.MIN_VALUE;
        }
        if (n()) {
            return this.f1;
        }
        long jMax = this.e1;
        zh6 zh6VarL = l();
        if (!zh6VarL.W0) {
            ArrayList arrayList = this.C0;
            zh6VarL = arrayList.size() > 1 ? (zh6) rf0.e(arrayList, 2) : null;
        }
        if (zh6VarL != null) {
            jMax = Math.max(jMax, zh6VarL.w0);
        }
        if (this.R0) {
            for (mj6 mj6Var : this.K0) {
                synchronized (mj6Var) {
                    j = mj6Var.v;
                }
                jMax = Math.max(jMax, j);
            }
        }
        return jMax;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t() {
        int i;
        if (!this.W0 && this.Z0 == null && this.R0) {
            int i2 = 0;
            for (mj6 mj6Var : this.K0) {
                if (mj6Var.r() == null) {
                    return;
                }
            }
            voe voeVar = this.X0;
            if (voeVar != null) {
                int i3 = voeVar.a;
                int[] iArr = new int[i3];
                this.Z0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        mj6[] mj6VarArr = this.K0;
                        if (i5 < mj6VarArr.length) {
                            vu5 vu5VarR = mj6VarArr[i5].r();
                            swb.i(vu5VarR);
                            vu5 vu5Var = this.X0.a(i4).c[0];
                            String str = vu5Var.A0;
                            String str2 = vu5VarR.A0;
                            int iG = b49.g(str2);
                            if (iG != 3) {
                                if (iG == b49.g(str)) {
                                    break;
                                } else {
                                    i5++;
                                }
                            } else if (mze.a(str2, str) && (!("application/cea-608".equals(str2) || "application/cea-708".equals(str2)) || vu5VarR.S0 == vu5Var.S0)) {
                                break;
                            } else {
                                i5++;
                            }
                        }
                    }
                    this.Z0[i4] = i5;
                }
                Iterator it = this.H0.iterator();
                while (it.hasNext()) {
                    ((gj6) it.next()).a();
                }
                return;
            }
            int length = this.K0.length;
            int i6 = 0;
            int i7 = -1;
            int i8 = -2;
            while (true) {
                int i9 = 1;
                if (i6 >= length) {
                    break;
                }
                vu5 vu5VarR2 = this.K0[i6].r();
                swb.i(vu5VarR2);
                String str3 = vu5VarR2.A0;
                if (b49.j(str3)) {
                    i9 = 2;
                } else if (!b49.h(str3)) {
                    i9 = b49.i(str3) ? 3 : -2;
                }
                if (m(i9) > m(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            toe toeVar = this.o.h;
            int i10 = toeVar.a;
            this.a1 = -1;
            this.Z0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.Z0[i11] = i11;
            }
            toe[] toeVarArr = new toe[length];
            int i12 = 0;
            while (i12 < length) {
                vu5 vu5VarR3 = this.K0[i12].r();
                swb.i(vu5VarR3);
                String str4 = this.a;
                vu5 vu5Var2 = this.Y;
                if (i12 == i7) {
                    vu5[] vu5VarArr = new vu5[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        vu5 vu5VarD = toeVar.c[i13];
                        if (i8 == 1 && vu5Var2 != null) {
                            vu5VarD = vu5VarD.d(vu5Var2);
                        }
                        vu5VarArr[i13] = i10 == 1 ? vu5VarR3.d(vu5VarD) : h(vu5VarD, vu5VarR3, true);
                    }
                    toeVarArr[i12] = new toe(str4, vu5VarArr);
                    this.a1 = i12;
                    i = 0;
                } else {
                    if (i8 != 2 || !b49.h(vu5VarR3.A0)) {
                        vu5Var2 = null;
                    }
                    int i14 = i12 < i7 ? i12 : i12 - 1;
                    StringBuilder sb = new StringBuilder(me4.e(18, str4));
                    sb.append(str4);
                    sb.append(":muxed:");
                    sb.append(i14);
                    i = 0;
                    toeVarArr[i12] = new toe(sb.toString(), h(vu5Var2, vu5VarR3, false));
                }
                i12++;
                i2 = i;
            }
            int i15 = i2;
            this.X0 = e(toeVarArr);
            swb.h(this.Y0 == null ? 1 : i15);
            this.Y0 = Collections.emptySet();
            this.S0 = true;
            this.c.j();
        }
    }

    @Override // defpackage.jyc
    public final void u(long j) {
        jj7 jj7Var = this.y0;
        if (jj7Var.B() || n()) {
            return;
        }
        boolean zC = jj7Var.C();
        th6 th6Var = this.o;
        List list = this.D0;
        if (zC) {
            this.J0.getClass();
            if (th6Var.n != null ? false : th6Var.q.u(j, this.J0, list)) {
                jj7Var.o();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && th6Var.b((zh6) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            j(size);
        }
        int size2 = (th6Var.n != null || th6Var.q.length() < 2) ? list.size() : th6Var.q.g(j, list);
        if (size2 < this.C0.size()) {
            j(size2);
        }
    }

    public final void v() {
        this.y0.c();
        th6 th6Var = this.o;
        BehindLiveWindowException behindLiveWindowException = th6Var.n;
        if (behindLiveWindowException != null) {
            throw behindLiveWindowException;
        }
        Uri uri = th6Var.o;
        if (uri == null || !th6Var.s) {
            return;
        }
        d84 d84Var = (d84) th6Var.g.b.get(uri);
        d84Var.b.c();
        IOException iOException = d84Var.y0;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // defpackage.h75
    public final void w() {
        this.j1 = true;
        this.G0.post(this.F0);
    }

    public final void x(toe[] toeVarArr, int... iArr) {
        this.X0 = e(toeVarArr);
        this.Y0 = new HashSet();
        for (int i : iArr) {
            this.Y0.add(this.X0.a(i));
        }
        this.a1 = 0;
        Handler handler = this.G0;
        bi6 bi6Var = this.c;
        Objects.requireNonNull(bi6Var);
        handler.post(new oc4(26, bi6Var));
        this.S0 = true;
    }

    @Override // defpackage.cj7
    public final sz0 y(fj7 fj7Var, long j, long j2, IOException iOException, int i) {
        boolean zR;
        sz0 sz0Var;
        int i2;
        xx2 xx2Var = (xx2) fj7Var;
        boolean z = xx2Var instanceof zh6;
        if (z && !((zh6) xx2Var).Z0 && (iOException instanceof HttpDataSource$InvalidResponseCodeException) && ((i2 = ((HttpDataSource$InvalidResponseCodeException) iOException).c) == 410 || i2 == 404)) {
            return jj7.o;
        }
        long j3 = xx2Var.x0.b;
        esd esdVar = xx2Var.x0;
        xi7 xi7Var = new xi7(xx2Var.a, xx2Var.b, esdVar.c, esdVar.o, j, j2, j3);
        mze.M(xx2Var.Z);
        mze.M(xx2Var.w0);
        wi7 wi7Var = new wi7(i, iOException);
        th6 th6Var = this.o;
        nv4 nv4VarO = ek8.o(th6Var.q);
        this.x0.getClass();
        sz0 sz0VarF = lk9.f(nv4VarO, wi7Var);
        if (sz0VarF == null || sz0VarF.b != 2) {
            zR = false;
        } else {
            f55 f55Var = th6Var.q;
            zR = f55Var.r(f55Var.p(th6Var.h.a(xx2Var.o)), sz0VarF.c);
        }
        if (zR) {
            if (z && j3 == 0) {
                ArrayList arrayList = this.C0;
                swb.h(((zh6) arrayList.remove(arrayList.size() - 1)) == xx2Var);
                if (arrayList.isEmpty()) {
                    this.f1 = this.e1;
                } else {
                    ((zh6) gwf.t(arrayList)).Y0 = true;
                }
            }
            sz0Var = jj7.X;
        } else {
            long j4 = lk9.j(wi7Var);
            sz0Var = j4 != -9223372036854775807L ? new sz0(j4, 0, 4, false) : jj7.Y;
        }
        sz0 sz0Var2 = sz0Var;
        boolean z2 = !sz0Var2.a();
        this.z0.h(xi7Var, xx2Var.c, this.b, xx2Var.o, xx2Var.X, xx2Var.Y, xx2Var.Z, xx2Var.w0, iOException, z2);
        if (z2) {
            this.J0 = null;
        }
        if (zR) {
            if (this.S0) {
                this.c.c(this);
            } else {
                F(this.e1);
            }
        }
        return sz0Var2;
    }

    public final void z() {
        for (mj6 mj6Var : this.K0) {
            mj6Var.z(this.g1);
        }
        this.g1 = false;
    }
}

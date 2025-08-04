package defpackage;

import android.net.Uri;
import android.util.SparseArray;
import com.google.android.exoplayer2.ParserException;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class bi6 implements r88, cj6, hyc {
    public final lu7 A0;
    public final boolean B0;
    public final int C0;
    public final boolean D0;
    public final bza E0;
    public p88 F0;
    public int G0;
    public voe H0;
    public oj6[] I0;
    public oj6[] J0;
    public int K0;
    public wwc L0;
    public final mo4 X;
    public final eo4 Y;
    public final lk9 Z;
    public final wh6 a;
    public final f84 b;
    public final e3 c;
    public final bqe o;
    public final af8 w0;
    public final l34 x0;
    public final IdentityHashMap y0;
    public final mod z0;

    public bi6(wh6 wh6Var, f84 f84Var, e3 e3Var, bqe bqeVar, mo4 mo4Var, eo4 eo4Var, lk9 lk9Var, af8 af8Var, l34 l34Var, lu7 lu7Var, boolean z, int i, boolean z2, bza bzaVar) {
        this.a = wh6Var;
        this.b = f84Var;
        this.c = e3Var;
        this.o = bqeVar;
        this.X = mo4Var;
        this.Y = eo4Var;
        this.Z = lk9Var;
        this.w0 = af8Var;
        this.x0 = l34Var;
        this.A0 = lu7Var;
        this.B0 = z;
        this.C0 = i;
        this.D0 = z2;
        this.E0 = bzaVar;
        lu7Var.getClass();
        this.L0 = new wwc(9, new jyc[0]);
        this.y0 = new IdentityHashMap();
        this.z0 = new mod(29);
        this.I0 = new oj6[0];
        this.J0 = new oj6[0];
    }

    public static vu5 h(vu5 vu5Var, vu5 vu5Var2, boolean z) {
        String strQ;
        y29 y29Var;
        int i;
        String str;
        int i2;
        int i3;
        String str2;
        if (vu5Var2 != null) {
            strQ = vu5Var2.x0;
            y29Var = vu5Var2.y0;
            i2 = vu5Var2.N0;
            i = vu5Var2.o;
            i3 = vu5Var2.X;
            str = vu5Var2.c;
            str2 = vu5Var2.b;
        } else {
            strQ = mze.q(1, vu5Var.x0);
            y29Var = vu5Var.y0;
            if (z) {
                i2 = vu5Var.N0;
                i = vu5Var.o;
                i3 = vu5Var.X;
                str = vu5Var.c;
                str2 = vu5Var.b;
            } else {
                i = 0;
                str = null;
                i2 = -1;
                i3 = 0;
                str2 = null;
            }
        }
        String strC = b49.c(strQ);
        int i4 = z ? vu5Var.Y : -1;
        int i5 = z ? vu5Var.Z : -1;
        tu5 tu5Var = new tu5();
        tu5Var.a = vu5Var.a;
        tu5Var.b = str2;
        tu5Var.j = vu5Var.z0;
        tu5Var.k = strC;
        tu5Var.h = strQ;
        tu5Var.i = y29Var;
        tu5Var.f = i4;
        tu5Var.g = i5;
        tu5Var.x = i2;
        tu5Var.d = i;
        tu5Var.e = i3;
        tu5Var.c = str;
        return new vu5(tu5Var);
    }

    @Override // defpackage.r88
    public final long D(long j, wtc wtcVar) {
        oj6[] oj6VarArr = this.J0;
        int length = oj6VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            oj6 oj6Var = oj6VarArr[i];
            if (oj6Var.P0 == 2) {
                th6 th6Var = oj6Var.o;
                int iB = th6Var.q.b();
                Uri[] uriArr = th6Var.e;
                int length2 = uriArr.length;
                f84 f84Var = th6Var.g;
                mi6 mi6VarA = (iB >= length2 || iB == -1) ? null : f84Var.a(uriArr[th6Var.q.i()], true);
                if (mi6VarA != null) {
                    ws6 ws6Var = mi6VarA.r;
                    if (!ws6Var.isEmpty() && mi6VarA.c) {
                        long j2 = mi6VarA.h - f84Var.Z;
                        long j3 = j - j2;
                        int iE = mze.e(Long.valueOf(j3), ws6Var, true);
                        long j4 = ((hi6) ws6Var.get(iE)).X;
                        return wtcVar.a(j3, j4, iE != ws6Var.size() - 1 ? ((hi6) ws6Var.get(iE + 1)).X : j4) + j2;
                    }
                }
            } else {
                i++;
            }
        }
        return j;
    }

    @Override // defpackage.jyc
    public final boolean F(long j) {
        if (this.H0 != null) {
            return this.L0.F(j);
        }
        for (oj6 oj6Var : this.I0) {
            if (!oj6Var.S0) {
                oj6Var.F(oj6Var.e1);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x019a  */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v44, types: [java.util.HashMap] */
    @Override // defpackage.r88
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void L(defpackage.p88 r26, long r27) {
        /*
            Method dump skipped, instructions count: 1101
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bi6.L(p88, long):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0263  */
    /* JADX WARN: Type inference failed for: r25v1 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v32 */
    @Override // defpackage.r88
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long M(defpackage.f55[] r38, boolean[] r39, defpackage.xjc[] r40, boolean[] r41, long r42) {
        /*
            Method dump skipped, instructions count: 834
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bi6.M(f55[], boolean[], xjc[], boolean[], long):long");
    }

    @Override // defpackage.cj6
    public final void a() {
        for (oj6 oj6Var : this.I0) {
            ArrayList arrayList = oj6Var.C0;
            if (!arrayList.isEmpty()) {
                zh6 zh6Var = (zh6) gwf.t(arrayList);
                int iB = oj6Var.o.b(zh6Var);
                if (iB == 1) {
                    zh6Var.Z0 = true;
                } else if (iB == 2 && !oj6Var.i1) {
                    jj7 jj7Var = oj6Var.y0;
                    if (jj7Var.C()) {
                        jj7Var.o();
                    }
                }
            }
        }
        this.F0.c(this);
    }

    @Override // defpackage.jyc
    public final boolean b() {
        return this.L0.b();
    }

    @Override // defpackage.hyc
    public final void c(jyc jycVar) {
        this.F0.c(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0055 A[SYNTHETIC] */
    @Override // defpackage.cj6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean e(android.net.Uri r17, defpackage.wi7 r18, boolean r19) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            oj6[] r2 = r0.I0
            int r3 = r2.length
            r6 = 0
            r7 = 1
        L9:
            if (r6 >= r3) goto La6
            r8 = r2[r6]
            th6 r9 = r8.o
            android.net.Uri[] r10 = r9.e
            boolean r10 = defpackage.mze.l(r10, r1)
            if (r10 != 0) goto L1d
            r8 = r18
            r4 = 1
            r5 = 1
            goto La1
        L1d:
            r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r19 != 0) goto L3f
            f55 r12 = r9.q
            nv4 r12 = defpackage.ek8.o(r12)
            lk9 r8 = r8.x0
            r8.getClass()
            r8 = r18
            sz0 r12 = defpackage.lk9.f(r12, r8)
            if (r12 == 0) goto L41
            int r13 = r12.b
            r14 = 2
            if (r13 != r14) goto L41
            long r12 = r12.c
            goto L42
        L3f:
            r8 = r18
        L41:
            r12 = r10
        L42:
            r14 = 0
        L43:
            android.net.Uri[] r15 = r9.e
            int r5 = r15.length
            r4 = -1
            if (r14 >= r5) goto L55
            r5 = r15[r14]
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L52
            goto L56
        L52:
            int r14 = r14 + 1
            goto L43
        L55:
            r14 = r4
        L56:
            if (r14 != r4) goto L5b
        L58:
            r4 = 1
            r5 = 1
            goto L98
        L5b:
            f55 r5 = r9.q
            int r5 = r5.p(r14)
            if (r5 != r4) goto L64
            goto L58
        L64:
            boolean r4 = r9.s
            android.net.Uri r14 = r9.o
            boolean r14 = r1.equals(r14)
            r4 = r4 | r14
            r9.s = r4
            int r4 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r4 == 0) goto L96
            f55 r4 = r9.q
            boolean r4 = r4.r(r5, r12)
            if (r4 == 0) goto L93
            f84 r4 = r9.g
            java.util.HashMap r4 = r4.b
            java.lang.Object r4 = r4.get(r1)
            d84 r4 = (defpackage.d84) r4
            if (r4 == 0) goto L8e
            boolean r4 = defpackage.d84.a(r4, r12)
            r5 = 1
            r4 = r4 ^ r5
            goto L90
        L8e:
            r5 = 1
            r4 = 0
        L90:
            if (r4 == 0) goto L94
            goto L97
        L93:
            r5 = 1
        L94:
            r4 = 0
            goto L98
        L96:
            r5 = 1
        L97:
            r4 = r5
        L98:
            if (r4 == 0) goto La0
            int r4 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r4 == 0) goto La0
            r4 = r5
            goto La1
        La0:
            r4 = 0
        La1:
            r7 = r7 & r4
            int r6 = r6 + 1
            goto L9
        La6:
            p88 r1 = r0.F0
            r1.c(r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bi6.e(android.net.Uri, wi7, boolean):boolean");
    }

    @Override // defpackage.jyc
    public final long f() {
        return this.L0.f();
    }

    public final oj6 g(String str, int i, Uri[] uriArr, vu5[] vu5VarArr, vu5 vu5Var, List list, Map map, long j) {
        return new oj6(str, i, this, new th6(this.a, this.b, uriArr, vu5VarArr, this.c, this.o, this.z0, list, this.E0), map, this.x0, j, vu5Var, this.X, this.Y, this.Z, this.w0, this.C0);
    }

    @Override // defpackage.r88
    public final void i() throws ParserException {
        for (oj6 oj6Var : this.I0) {
            oj6Var.v();
            if (oj6Var.i1 && !oj6Var.S0) {
                throw ParserException.a(null, "Loading finished before preparation is complete.");
            }
        }
    }

    public final void j() {
        int i = this.G0 - 1;
        this.G0 = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (oj6 oj6Var : this.I0) {
            oj6Var.d();
            i2 += oj6Var.X0.a;
        }
        toe[] toeVarArr = new toe[i2];
        int i3 = 0;
        for (oj6 oj6Var2 : this.I0) {
            oj6Var2.d();
            int i4 = oj6Var2.X0.a;
            int i5 = 0;
            while (i5 < i4) {
                oj6Var2.d();
                toeVarArr[i3] = oj6Var2.X0.a(i5);
                i5++;
                i3++;
            }
        }
        this.H0 = new voe(toeVarArr);
        this.F0.d(this);
    }

    @Override // defpackage.r88
    public final long k(long j) {
        oj6[] oj6VarArr = this.J0;
        if (oj6VarArr.length > 0) {
            boolean zA = oj6VarArr[0].A(j, false);
            int i = 1;
            while (true) {
                oj6[] oj6VarArr2 = this.J0;
                if (i >= oj6VarArr2.length) {
                    break;
                }
                oj6VarArr2[i].A(j, zA);
                i++;
            }
            if (zA) {
                ((SparseArray) this.z0.b).clear();
            }
        }
        return j;
    }

    @Override // defpackage.r88
    public final long o() {
        return -9223372036854775807L;
    }

    @Override // defpackage.r88
    public final voe p() {
        voe voeVar = this.H0;
        voeVar.getClass();
        return voeVar;
    }

    @Override // defpackage.jyc
    public final long r() {
        return this.L0.r();
    }

    @Override // defpackage.r88
    public final void s(long j, boolean z) {
        for (oj6 oj6Var : this.J0) {
            if (oj6Var.R0 && !oj6Var.n()) {
                int length = oj6Var.K0.length;
                for (int i = 0; i < length; i++) {
                    oj6Var.K0[i].h(j, z, oj6Var.c1[i]);
                }
            }
        }
    }

    @Override // defpackage.jyc
    public final void u(long j) {
        this.L0.u(j);
    }
}

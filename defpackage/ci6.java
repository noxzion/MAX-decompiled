package defpackage;

import android.net.Uri;
import android.util.SparseArray;
import androidx.media3.common.ParserException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class ci6 implements s88, dj6 {
    public final s59 A0;
    public final boolean B0;
    public final int C0;
    public final boolean D0;
    public final cza E0;
    public final lv1 F0 = new lv1(18, this);
    public final long G0;
    public q88 H0;
    public int I0;
    public woe J0;
    public pj6[] K0;
    public pj6[] L0;
    public int M0;
    public y83 N0;
    public final no4 X;
    public final fo4 Y;
    public final mk9 Z;
    public final xh6 a;
    public final f84 b;
    public final x3a c;
    public final cqe o;
    public final jn w0;
    public final l34 x0;
    public final IdentityHashMap y0;
    public final gvf z0;

    public ci6(xh6 xh6Var, f84 f84Var, x3a x3aVar, cqe cqeVar, no4 no4Var, fo4 fo4Var, mk9 mk9Var, jn jnVar, l34 l34Var, s59 s59Var, boolean z, int i, boolean z2, cza czaVar, long j) {
        this.a = xh6Var;
        this.b = f84Var;
        this.c = x3aVar;
        this.o = cqeVar;
        this.X = no4Var;
        this.Y = fo4Var;
        this.Z = mk9Var;
        this.w0 = jnVar;
        this.x0 = l34Var;
        this.A0 = s59Var;
        this.B0 = z;
        this.C0 = i;
        this.D0 = z2;
        this.E0 = czaVar;
        this.G0 = j;
        s59Var.getClass();
        po5 po5Var = ws6.b;
        e8c e8cVar = e8c.X;
        this.N0 = new y83(e8cVar, e8cVar);
        this.y0 = new IdentityHashMap();
        this.z0 = new gvf(29);
        this.K0 = new pj6[0];
        this.L0 = new pj6[0];
    }

    public static xu5 e(xu5 xu5Var, xu5 xu5Var2, boolean z) {
        a39 a39Var;
        int i;
        String str;
        int i2;
        int i3;
        String str2;
        String str3;
        List list;
        po5 po5Var = ws6.b;
        List list2 = e8c.X;
        if (xu5Var2 != null) {
            str3 = xu5Var2.j;
            a39Var = xu5Var2.k;
            i2 = xu5Var2.B;
            i = xu5Var2.e;
            i3 = xu5Var2.f;
            str = xu5Var2.d;
            str2 = xu5Var2.b;
            list = xu5Var2.c;
        } else {
            String strV = oze.v(1, xu5Var.j);
            a39Var = xu5Var.k;
            if (z) {
                i2 = xu5Var.B;
                i = xu5Var.e;
                i3 = xu5Var.f;
                str = xu5Var.d;
                str2 = xu5Var.b;
                list2 = xu5Var.c;
            } else {
                i = 0;
                str = null;
                i2 = -1;
                i3 = 0;
                str2 = null;
            }
            List list3 = list2;
            str3 = strV;
            list = list3;
        }
        String strC = c49.c(str3);
        int i4 = z ? xu5Var.g : -1;
        int i5 = z ? xu5Var.h : -1;
        uu5 uu5Var = new uu5();
        uu5Var.a = xu5Var.a;
        uu5Var.b = str2;
        uu5Var.c = ws6.j(list);
        uu5Var.l = c49.l(xu5Var.m);
        uu5Var.m = c49.l(strC);
        uu5Var.i = str3;
        uu5Var.j = a39Var;
        uu5Var.g = i4;
        uu5Var.h = i5;
        uu5Var.A = i2;
        uu5Var.e = i;
        uu5Var.f = i3;
        uu5Var.d = str;
        return new xu5(uu5Var);
    }

    @Override // defpackage.dj6
    public final void a() {
        for (pj6 pj6Var : this.K0) {
            ArrayList arrayList = pj6Var.C0;
            if (!arrayList.isEmpty()) {
                ai6 ai6Var = (ai6) gwf.t(arrayList);
                int iB = pj6Var.o.b(ai6Var);
                if (iB == 1) {
                    ai6Var.a1 = true;
                } else if (iB == 0) {
                    pj6Var.G0.post(new zo5(pj6Var, 2, ai6Var));
                } else if (iB == 2 && !pj6Var.i1) {
                    ul7 ul7Var = pj6Var.y0;
                    if (ul7Var.A()) {
                        ul7Var.s();
                    }
                }
            }
        }
        this.H0.j(this);
    }

    @Override // defpackage.kyc
    public final boolean b() {
        return this.N0.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0055 A[SYNTHETIC] */
    @Override // defpackage.dj6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean c(android.net.Uri r17, defpackage.wi7 r18, boolean r19) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            pj6[] r2 = r0.K0
            int r3 = r2.length
            r6 = 0
            r7 = 1
        L9:
            if (r6 >= r3) goto La6
            r8 = r2[r6]
            uh6 r9 = r8.o
            android.net.Uri[] r10 = r9.e
            boolean r10 = defpackage.oze.m(r10, r1)
            if (r10 != 0) goto L1d
            r8 = r18
            r4 = 1
            r5 = 1
            goto La1
        L1d:
            r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r19 != 0) goto L3f
            g55 r12 = r9.r
            nv4 r12 = defpackage.jjd.k(r12)
            mk9 r8 = r8.x0
            r8.getClass()
            r8 = r18
            sz0 r12 = defpackage.mk9.i(r12, r8)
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
            g55 r5 = r9.r
            int r5 = r5.p(r14)
            if (r5 != r4) goto L64
            goto L58
        L64:
            boolean r4 = r9.t
            android.net.Uri r14 = r9.p
            boolean r14 = r1.equals(r14)
            r4 = r4 | r14
            r9.t = r4
            int r4 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r4 == 0) goto L96
            g55 r4 = r9.r
            boolean r4 = r4.u(r5, r12)
            if (r4 == 0) goto L93
            f84 r4 = r9.g
            java.util.HashMap r4 = r4.b
            java.lang.Object r4 = r4.get(r1)
            e84 r4 = (defpackage.e84) r4
            if (r4 == 0) goto L8e
            boolean r4 = defpackage.e84.a(r4, r12)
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
            q88 r1 = r0.H0
            r1.j(r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ci6.c(android.net.Uri, wi7, boolean):boolean");
    }

    public final pj6 d(String str, int i, Uri[] uriArr, xu5[] xu5VarArr, xu5 xu5Var, List list, Map map, long j) {
        return new pj6(str, i, this.F0, new uh6(this.a, this.b, uriArr, xu5VarArr, this.c, this.o, this.z0, this.G0, list, this.E0), map, this.x0, j, xu5Var, this.X, this.Y, this.Z, this.w0, this.C0);
    }

    @Override // defpackage.kyc
    public final long f() {
        return this.N0.f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x028d  */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v32 */
    @Override // defpackage.s88
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long g(defpackage.g55[] r37, boolean[] r38, defpackage.yjc[] r39, boolean[] r40, long r41) {
        /*
            Method dump skipped, instructions count: 889
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ci6.g(g55[], boolean[], yjc[], boolean[], long):long");
    }

    @Override // defpackage.s88
    public final long h(long j, xtc xtcVar) {
        pj6[] pj6VarArr = this.L0;
        int length = pj6VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            pj6 pj6Var = pj6VarArr[i];
            if (pj6Var.P0 == 2) {
                uh6 uh6Var = pj6Var.o;
                int iB = uh6Var.r.b();
                Uri[] uriArr = uh6Var.e;
                int length2 = uriArr.length;
                f84 f84Var = uh6Var.g;
                ni6 ni6VarB = (iB >= length2 || iB == -1) ? null : f84Var.b(uriArr[uh6Var.r.i()], true);
                if (ni6VarB != null) {
                    ws6 ws6Var = ni6VarB.r;
                    if (!ws6Var.isEmpty() && ni6VarB.c) {
                        long j2 = ni6VarB.h - f84Var.Z;
                        long j3 = j - j2;
                        int iD = oze.d(Long.valueOf(j3), ws6Var, true);
                        long j4 = ((ii6) ws6Var.get(iD)).X;
                        return xtcVar.a(j3, j4, iD != ws6Var.size() - 1 ? ((ii6) ws6Var.get(iD + 1)).X : j4) + j2;
                    }
                }
            } else {
                i++;
            }
        }
        return j;
    }

    @Override // defpackage.s88
    public final void i() throws IOException {
        for (pj6 pj6Var : this.K0) {
            pj6Var.A();
            if (pj6Var.i1 && !pj6Var.S0) {
                throw ParserException.a(null, "Loading finished before preparation is complete.");
            }
        }
    }

    @Override // defpackage.s88
    public final long k(long j) {
        pj6[] pj6VarArr = this.L0;
        if (pj6VarArr.length > 0) {
            boolean zF = pj6VarArr[0].F(j, false);
            int i = 1;
            while (true) {
                pj6[] pj6VarArr2 = this.L0;
                if (i >= pj6VarArr2.length) {
                    break;
                }
                pj6VarArr2[i].F(j, zF);
                i++;
            }
            if (zF) {
                ((SparseArray) this.z0.b).clear();
            }
        }
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0168 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01a9  */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v42, types: [java.util.HashMap] */
    @Override // defpackage.s88
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l(defpackage.q88 r27, long r28) {
        /*
            Method dump skipped, instructions count: 1136
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ci6.l(q88, long):void");
    }

    @Override // defpackage.kyc
    public final boolean m(qj7 qj7Var) {
        if (this.J0 != null) {
            return this.N0.m(qj7Var);
        }
        for (pj6 pj6Var : this.K0) {
            if (!pj6Var.S0) {
                pj7 pj7Var = new pj7();
                pj7Var.a = pj6Var.e1;
                pj6Var.m(new qj7(pj7Var));
            }
        }
        return false;
    }

    @Override // defpackage.s88
    public final long o() {
        return -9223372036854775807L;
    }

    @Override // defpackage.s88
    public final woe p() {
        woe woeVar = this.J0;
        woeVar.getClass();
        return woeVar;
    }

    @Override // defpackage.kyc
    public final long r() {
        return this.N0.r();
    }

    @Override // defpackage.s88
    public final void s(long j, boolean z) {
        for (pj6 pj6Var : this.L0) {
            if (pj6Var.R0 && !pj6Var.y()) {
                int length = pj6Var.K0.length;
                for (int i = 0; i < length; i++) {
                    pj6Var.K0[i].g(j, z, pj6Var.c1[i]);
                }
            }
        }
    }

    @Override // defpackage.kyc
    public final void u(long j) {
        this.N0.u(j);
    }
}

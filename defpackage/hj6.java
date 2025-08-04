package defpackage;

import androidx.media3.exoplayer.hls.SampleQueueMappingException;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class hj6 implements yjc {
    public final int a;
    public final pj6 b;
    public int c = -1;

    public hj6(pj6 pj6Var, int i) {
        this.b = pj6Var;
        this.a = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a() {
        /*
            r6 = this;
            int r0 = r6.c
            r1 = 1
            r2 = -1
            if (r0 != r2) goto L8
            r0 = r1
            goto L9
        L8:
            r0 = 0
        L9:
            defpackage.oyb.d(r0)
            pj6 r0 = r6.b
            r0.d()
            int[] r3 = r0.Z0
            r3.getClass()
            int[] r3 = r0.Z0
            int r4 = r6.a
            r3 = r3[r4]
            r5 = -2
            if (r3 != r2) goto L30
            java.util.Set r1 = r0.Y0
            woe r0 = r0.X0
            uoe r0 = r0.a(r4)
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L36
            r0 = -3
            r3 = r0
            goto L3a
        L30:
            boolean[] r0 = r0.c1
            boolean r2 = r0[r3]
            if (r2 == 0) goto L38
        L36:
            r3 = r5
            goto L3a
        L38:
            r0[r3] = r1
        L3a:
            r6.c = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hj6.a():void");
    }

    public final boolean b() {
        int i = this.c;
        return (i == -1 || i == -3 || i == -2) ? false : true;
    }

    @Override // defpackage.yjc
    public final void c() throws IOException {
        int i = this.c;
        pj6 pj6Var = this.b;
        if (i == -2) {
            pj6Var.d();
            throw new SampleQueueMappingException(wn6.i("Unable to bind a sample queue to TrackGroup with MIME type ", pj6Var.X0.a(this.a).d[0].n, "."));
        }
        if (i == -1) {
            pj6Var.A();
        } else if (i != -3) {
            pj6Var.A();
            pj6Var.K0[i].u();
        }
    }

    @Override // defpackage.yjc
    public final boolean d() {
        if (this.c != -3) {
            if (b()) {
                int i = this.c;
                pj6 pj6Var = this.b;
                if (pj6Var.y() || !pj6Var.K0[i].s(pj6Var.i1)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // defpackage.yjc
    public final int e(long j) {
        int iMin;
        if (!b()) {
            return 0;
        }
        int i = this.c;
        pj6 pj6Var = this.b;
        if (pj6Var.y()) {
            return 0;
        }
        nj6 nj6Var = pj6Var.K0[i];
        int iP = nj6Var.p(j, pj6Var.i1);
        ai6 ai6Var = (ai6) gwf.u(pj6Var.C0);
        if (ai6Var == null || ai6Var.a1) {
            iMin = iP;
        } else {
            iMin = Math.min(iP, ai6Var.f(i) - nj6Var.n());
        }
        nj6Var.B(iMin);
        return iMin;
    }

    @Override // defpackage.yjc
    public final int j(qe4 qe4Var, n24 n24Var, int i) {
        xu5 xu5Var;
        int iX = -3;
        if (this.c == -3) {
            n24Var.a(4);
            return -4;
        }
        if (b()) {
            int i2 = this.c;
            pj6 pj6Var = this.b;
            if (!pj6Var.y()) {
                ArrayList arrayList = pj6Var.C0;
                int i3 = 0;
                if (!arrayList.isEmpty()) {
                    int i4 = 0;
                    loop0: while (i4 < arrayList.size() - 1) {
                        int i5 = ((ai6) arrayList.get(i4)).z0;
                        int length = pj6Var.K0.length;
                        for (int i6 = 0; i6 < length; i6++) {
                            if (pj6Var.c1[i6] && pj6Var.K0[i6].w() == i5) {
                                break loop0;
                            }
                        }
                        i4++;
                    }
                    oze.X(arrayList, 0, i4);
                    ai6 ai6Var = (ai6) arrayList.get(0);
                    xu5 xu5Var2 = ai6Var.o;
                    if (!xu5Var2.equals(pj6Var.V0)) {
                        pj6Var.z0.n(pj6Var.b, xu5Var2, ai6Var.X, ai6Var.Y, ai6Var.Z);
                    }
                    pj6Var.V0 = xu5Var2;
                }
                if ((arrayList.isEmpty() || ((ai6) arrayList.get(0)).a1) && (iX = pj6Var.K0[i2].x(qe4Var, n24Var, i, pj6Var.i1)) == -5) {
                    xu5 xu5VarF = (xu5) qe4Var.c;
                    xu5VarF.getClass();
                    if (i2 == pj6Var.Q0) {
                        int iL = xie.l(pj6Var.K0[i2].w());
                        while (i3 < arrayList.size() && ((ai6) arrayList.get(i3)).z0 != iL) {
                            i3++;
                        }
                        if (i3 < arrayList.size()) {
                            xu5Var = ((ai6) arrayList.get(i3)).o;
                        } else {
                            xu5Var = pj6Var.U0;
                            xu5Var.getClass();
                        }
                        xu5VarF = xu5VarF.f(xu5Var);
                    }
                    qe4Var.c = xu5VarF;
                }
            }
        }
        return iX;
    }
}

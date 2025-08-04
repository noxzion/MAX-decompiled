package defpackage;

import com.google.android.exoplayer2.drm.DrmSession$DrmSessionException;
import com.google.android.exoplayer2.source.hls.SampleQueueMappingException;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class gj6 implements xjc {
    public final int a;
    public final oj6 b;
    public int c = -1;

    public gj6(oj6 oj6Var, int i) {
        this.b = oj6Var;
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
            defpackage.swb.e(r0)
            oj6 r0 = r6.b
            r0.d()
            int[] r3 = r0.Z0
            r3.getClass()
            int[] r3 = r0.Z0
            int r4 = r6.a
            r3 = r3[r4]
            r5 = -2
            if (r3 != r2) goto L30
            java.util.Set r1 = r0.Y0
            voe r0 = r0.X0
            toe r0 = r0.a(r4)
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj6.a():void");
    }

    public final boolean b() {
        int i = this.c;
        return (i == -1 || i == -3 || i == -2) ? false : true;
    }

    @Override // defpackage.xjc
    public final void c() throws DrmSession$DrmSessionException, SampleQueueMappingException {
        int i = this.c;
        oj6 oj6Var = this.b;
        if (i == -2) {
            oj6Var.d();
            String str = oj6Var.X0.a(this.a).c[0].A0;
            StringBuilder sb = new StringBuilder(me4.e(60, str));
            sb.append("Unable to bind a sample queue to TrackGroup with mime type ");
            sb.append(str);
            sb.append(".");
            throw new SampleQueueMappingException(sb.toString());
        }
        if (i == -1) {
            oj6Var.v();
        } else if (i != -3) {
            oj6Var.v();
            oj6Var.K0[i].v();
        }
    }

    @Override // defpackage.xjc
    public final boolean d() {
        if (this.c != -3) {
            if (b()) {
                int i = this.c;
                oj6 oj6Var = this.b;
                if (oj6Var.n() || !oj6Var.K0[i].t(oj6Var.i1)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // defpackage.xjc
    public final int e(long j) {
        int iMin;
        if (!b()) {
            return 0;
        }
        int i = this.c;
        oj6 oj6Var = this.b;
        if (oj6Var.n()) {
            return 0;
        }
        mj6 mj6Var = oj6Var.K0[i];
        int iQ = mj6Var.q(j, oj6Var.i1);
        zh6 zh6Var = (zh6) gwf.u(oj6Var.C0);
        if (zh6Var == null || zh6Var.Z0) {
            iMin = iQ;
        } else {
            iMin = Math.min(iQ, zh6Var.f(i) - mj6Var.o());
        }
        mj6Var.B(iMin);
        return iMin;
    }

    @Override // defpackage.xjc
    public final int h(otf otfVar, m24 m24Var, int i) {
        vu5 vu5Var;
        int iY = -3;
        if (this.c == -3) {
            m24Var.a(4);
            return -4;
        }
        if (b()) {
            int i2 = this.c;
            oj6 oj6Var = this.b;
            if (!oj6Var.n()) {
                ArrayList arrayList = oj6Var.C0;
                int i3 = 0;
                if (!arrayList.isEmpty()) {
                    int i4 = 0;
                    loop0: while (i4 < arrayList.size() - 1) {
                        int i5 = ((zh6) arrayList.get(i4)).z0;
                        int length = oj6Var.K0.length;
                        for (int i6 = 0; i6 < length; i6++) {
                            if (oj6Var.c1[i6] && oj6Var.K0[i6].x() == i5) {
                                break loop0;
                            }
                        }
                        i4++;
                    }
                    mze.I(arrayList, 0, i4);
                    zh6 zh6Var = (zh6) arrayList.get(0);
                    vu5 vu5Var2 = zh6Var.o;
                    if (!vu5Var2.equals(oj6Var.V0)) {
                        oj6Var.z0.b(oj6Var.b, vu5Var2, zh6Var.X, zh6Var.Y, zh6Var.Z);
                    }
                    oj6Var.V0 = vu5Var2;
                }
                if ((arrayList.isEmpty() || ((zh6) arrayList.get(0)).Z0) && (iY = oj6Var.K0[i2].y(otfVar, m24Var, i, oj6Var.i1)) == -5) {
                    vu5 vu5VarD = (vu5) otfVar.b;
                    vu5VarD.getClass();
                    if (i2 == oj6Var.Q0) {
                        int iX = oj6Var.K0[i2].x();
                        while (i3 < arrayList.size() && ((zh6) arrayList.get(i3)).z0 != iX) {
                            i3++;
                        }
                        if (i3 < arrayList.size()) {
                            vu5Var = ((zh6) arrayList.get(i3)).o;
                        } else {
                            vu5Var = oj6Var.U0;
                            vu5Var.getClass();
                        }
                        vu5VarD = vu5VarD.d(vu5Var);
                    }
                    otfVar.b = vu5VarD;
                }
            }
        }
        return iY;
    }
}

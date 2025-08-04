package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class m39 extends qi0 implements Handler.Callback {
    public final zl3 G0;
    public final h45 H0;
    public final Handler I0;
    public final f39 J0;
    public at7 K0;
    public boolean L0;
    public boolean M0;
    public long N0;
    public a39 O0;
    public long P0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m39(h45 h45Var, Looper looper) {
        Handler handler;
        super(5);
        zl3 zl3Var = zl3.o;
        this.H0 = h45Var;
        if (looper == null) {
            handler = null;
        } else {
            int i = oze.a;
            handler = new Handler(looper, this);
        }
        this.I0 = handler;
        this.G0 = zl3Var;
        this.J0 = new f39(1);
        this.P0 = -9223372036854775807L;
    }

    @Override // defpackage.qi0
    public final int D(xu5 xu5Var) {
        if (this.G0.l(xu5Var)) {
            return qi0.b(xu5Var.K == 0 ? 4 : 2, 0, 0, 0);
        }
        return qi0.b(0, 0, 0, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void F(defpackage.a39 r6, java.util.ArrayList r7) {
        /*
            r5 = this;
            r0 = 0
        L1:
            x29[] r1 = r6.a
            int r2 = r1.length
            if (r0 >= r2) goto L46
            r2 = r1[r0]
            xu5 r2 = r2.k()
            if (r2 == 0) goto L3e
            zl3 r3 = r5.G0
            boolean r4 = r3.l(r2)
            if (r4 == 0) goto L3e
            at7 r2 = r3.c(r2)
            r1 = r1[r0]
            byte[] r1 = r1.o()
            r1.getClass()
            f39 r3 = r5.J0
            r3.v()
            int r4 = r1.length
            r3.x(r4)
            java.nio.ByteBuffer r4 = r3.X
            r4.put(r1)
            r3.y()
            a39 r1 = r2.l(r3)
            if (r1 == 0) goto L43
            r5.F(r1, r7)
            goto L43
        L3e:
            r1 = r1[r0]
            r7.add(r1)
        L43:
            int r0 = r0 + 1
            goto L1
        L46:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m39.F(a39, java.util.ArrayList):void");
    }

    public final long G(long j) {
        oyb.k(j != -9223372036854775807L);
        oyb.k(this.P0 != -9223372036854775807L);
        return j - this.P0;
    }

    public final void H(a39 a39Var) {
        h45 h45Var = this.H0;
        n45 n45Var = h45Var.a;
        x78 x78VarA = n45Var.u1.a();
        int i = 0;
        while (true) {
            x29[] x29VarArr = a39Var.a;
            if (i >= x29VarArr.length) {
                break;
            }
            x29VarArr[i].w(x78VarA);
            i++;
        }
        n45Var.u1 = x78VarA.a();
        z78 z78VarB2 = n45Var.b2();
        boolean zEquals = z78VarB2.equals(n45Var.c1);
        qh7 qh7Var = n45Var.B0;
        if (!zEquals) {
            n45Var.c1 = z78VarB2;
            qh7Var.c(14, new r34(17, h45Var));
        }
        qh7Var.c(28, new r34(19, a39Var));
        qh7Var.b();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        H((a39) message.obj);
        return true;
    }

    @Override // defpackage.qi0
    public final String l() {
        return "MetadataRenderer";
    }

    @Override // defpackage.qi0
    public final boolean n() {
        return this.M0;
    }

    @Override // defpackage.qi0
    public final boolean p() {
        return true;
    }

    @Override // defpackage.qi0
    public final void q() {
        this.O0 = null;
        this.K0 = null;
        this.P0 = -9223372036854775807L;
    }

    @Override // defpackage.qi0
    public final void s(long j, boolean z) {
        this.O0 = null;
        this.L0 = false;
        this.M0 = false;
    }

    @Override // defpackage.qi0
    public final void x(xu5[] xu5VarArr, long j, long j2) {
        this.K0 = this.G0.c(xu5VarArr[0]);
        a39 a39Var = this.O0;
        if (a39Var != null) {
            long j3 = this.P0;
            long j4 = a39Var.b;
            long j5 = (j3 + j4) - j2;
            if (j4 != j5) {
                a39Var = new a39(j5, a39Var.a);
            }
            this.O0 = a39Var;
        }
        this.P0 = j2;
    }

    @Override // defpackage.qi0
    public final void z(long j, long j2) {
        boolean z = true;
        while (z) {
            if (!this.L0 && this.O0 == null) {
                f39 f39Var = this.J0;
                f39Var.v();
                qe4 qe4Var = this.c;
                qe4Var.t();
                int iY = y(qe4Var, f39Var, 0);
                if (iY == -4) {
                    if (f39Var.f(4)) {
                        this.L0 = true;
                    } else if (f39Var.Z >= this.A0) {
                        f39Var.z0 = this.N0;
                        f39Var.y();
                        at7 at7Var = this.K0;
                        int i = oze.a;
                        a39 a39VarL = at7Var.l(f39Var);
                        if (a39VarL != null) {
                            ArrayList arrayList = new ArrayList(a39VarL.a.length);
                            F(a39VarL, arrayList);
                            if (!arrayList.isEmpty()) {
                                this.O0 = new a39(G(f39Var.Z), (x29[]) arrayList.toArray(new x29[0]));
                            }
                        }
                    }
                } else if (iY == -5) {
                    xu5 xu5Var = (xu5) qe4Var.c;
                    xu5Var.getClass();
                    this.N0 = xu5Var.s;
                }
            }
            a39 a39Var = this.O0;
            if (a39Var == null || a39Var.b > G(j)) {
                z = false;
            } else {
                a39 a39Var2 = this.O0;
                Handler handler = this.I0;
                if (handler != null) {
                    handler.obtainMessage(1, a39Var2).sendToTarget();
                } else {
                    H(a39Var2);
                }
                this.O0 = null;
                z = true;
            }
            if (this.L0 && this.O0 == null) {
                this.M0 = true;
            }
        }
    }
}

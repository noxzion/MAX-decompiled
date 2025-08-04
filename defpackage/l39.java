package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class l39 extends pi0 implements Handler.Callback {
    public final oa2 B0;
    public final g45 C0;
    public final Handler D0;
    public final e39 E0;
    public xs7 F0;
    public boolean G0;
    public boolean H0;
    public long I0;
    public long J0;
    public y29 K0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l39(g45 g45Var, Looper looper) {
        Handler handler;
        super(5);
        oa2 oa2Var = oa2.X;
        this.C0 = g45Var;
        if (looper == null) {
            handler = null;
        } else {
            int i = mze.a;
            handler = new Handler(looper, this);
        }
        this.D0 = handler;
        this.B0 = oa2Var;
        this.E0 = new e39(1);
        this.J0 = -9223372036854775807L;
    }

    @Override // defpackage.pi0
    public final int A(vu5 vu5Var) {
        if (this.B0.G(vu5Var)) {
            return pi0.b(vu5Var.T0 == 0 ? 4 : 2, 0, 0);
        }
        return pi0.b(0, 0, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void C(defpackage.y29 r6, java.util.ArrayList r7) {
        /*
            r5 = this;
            r0 = 0
        L1:
            w29[] r1 = r6.a
            int r2 = r1.length
            if (r0 >= r2) goto L46
            r2 = r1[r0]
            vu5 r2 = r2.k()
            if (r2 == 0) goto L3e
            oa2 r3 = r5.B0
            boolean r4 = r3.G(r2)
            if (r4 == 0) goto L3e
            xs7 r2 = r3.B(r2)
            r1 = r1[r0]
            byte[] r1 = r1.o()
            r1.getClass()
            e39 r3 = r5.E0
            r3.v()
            int r4 = r1.length
            r3.x(r4)
            java.nio.ByteBuffer r4 = r3.o
            r4.put(r1)
            r3.y()
            y29 r1 = r2.j(r3)
            if (r1 == 0) goto L43
            r5.C(r1, r7)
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l39.C(y29, java.util.ArrayList):void");
    }

    public final void D(y29 y29Var) {
        g45 g45Var = this.C0;
        m45 m45Var = g45Var.a;
        w78 w78VarA = m45Var.n1.a();
        int i = 0;
        while (true) {
            w29[] w29VarArr = y29Var.a;
            if (i >= w29VarArr.length) {
                break;
            }
            w29VarArr[i].p(w78VarA);
            i++;
        }
        m45Var.n1 = new y78(w78VarA);
        y78 y78VarZ1 = m45Var.Z1();
        boolean zEquals = y78VarZ1.equals(m45Var.Z0);
        oz2 oz2Var = m45Var.B0;
        if (!zEquals) {
            m45Var.Z0 = y78VarZ1;
            oz2Var.l(14, new r34(16, g45Var));
        }
        oz2Var.l(28, new r34(18, y29Var));
        oz2Var.h();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        D((y29) message.obj);
        return true;
    }

    @Override // defpackage.pi0
    public final String k() {
        return "MetadataRenderer";
    }

    @Override // defpackage.pi0
    public final boolean m() {
        return this.H0;
    }

    @Override // defpackage.pi0
    public final boolean n() {
        return true;
    }

    @Override // defpackage.pi0
    public final void o() {
        this.K0 = null;
        this.J0 = -9223372036854775807L;
        this.F0 = null;
    }

    @Override // defpackage.pi0
    public final void q(long j, boolean z) {
        this.K0 = null;
        this.J0 = -9223372036854775807L;
        this.G0 = false;
        this.H0 = false;
    }

    @Override // defpackage.pi0
    public final void u(vu5[] vu5VarArr, long j, long j2) {
        this.F0 = this.B0.B(vu5VarArr[0]);
    }

    @Override // defpackage.pi0
    public final void w(long j, long j2) {
        boolean z = true;
        while (z) {
            if (!this.G0 && this.K0 == null) {
                e39 e39Var = this.E0;
                e39Var.v();
                otf otfVar = this.b;
                otfVar.w();
                int iV = v(otfVar, e39Var, 0);
                if (iV == -4) {
                    if (e39Var.f(4)) {
                        this.G0 = true;
                    } else {
                        e39Var.y0 = this.I0;
                        e39Var.y();
                        xs7 xs7Var = this.F0;
                        int i = mze.a;
                        y29 y29VarJ = xs7Var.j(e39Var);
                        if (y29VarJ != null) {
                            ArrayList arrayList = new ArrayList(y29VarJ.a.length);
                            C(y29VarJ, arrayList);
                            if (!arrayList.isEmpty()) {
                                this.K0 = new y29(arrayList);
                                this.J0 = e39Var.Y;
                            }
                        }
                    }
                } else if (iV == -5) {
                    vu5 vu5Var = (vu5) otfVar.b;
                    vu5Var.getClass();
                    this.I0 = vu5Var.E0;
                }
            }
            y29 y29Var = this.K0;
            if (y29Var == null || this.J0 > j) {
                z = false;
            } else {
                Handler handler = this.D0;
                if (handler != null) {
                    handler.obtainMessage(0, y29Var).sendToTarget();
                } else {
                    D(y29Var);
                }
                this.K0 = null;
                this.J0 = -9223372036854775807L;
                z = true;
            }
            if (this.G0 && this.K0 == null) {
                this.H0 = true;
            }
        }
    }
}

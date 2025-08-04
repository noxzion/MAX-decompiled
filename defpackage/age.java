package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import androidx.media3.extractor.text.SubtitleDecoderException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes.dex */
public final class age extends qi0 implements Handler.Callback {
    public final om3 G0;
    public final n24 H0;
    public ww3 I0;
    public final k1e J0;
    public boolean K0;
    public int L0;
    public j1e M0;
    public o1e N0;
    public q1e O0;
    public q1e P0;
    public int Q0;
    public final Handler R0;
    public final h45 S0;
    public final qe4 T0;
    public boolean U0;
    public boolean V0;
    public xu5 W0;
    public long X0;
    public long Y0;
    public long Z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public age(h45 h45Var, Looper looper) {
        Handler handler;
        super(3);
        wwc wwcVar = k1e.V;
        this.S0 = h45Var;
        if (looper == null) {
            handler = null;
        } else {
            int i = oze.a;
            handler = new Handler(looper, this);
        }
        this.R0 = handler;
        this.J0 = wwcVar;
        this.G0 = new om3();
        this.H0 = new n24(1);
        this.T0 = new qe4(19);
        this.Z0 = -9223372036854775807L;
        this.X0 = -9223372036854775807L;
        this.Y0 = -9223372036854775807L;
    }

    @Override // defpackage.qi0
    public final int D(xu5 xu5Var) {
        if (!Objects.equals(xu5Var.n, "application/x-media3-cues")) {
            wwc wwcVar = (wwc) this.J0;
            wwcVar.getClass();
            if (!((smc) wwcVar.b).b(xu5Var)) {
                String str = xu5Var.n;
                if (!Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                    return c49.j(str) ? qi0.b(1, 0, 0, 0) : qi0.b(0, 0, 0, 0);
                }
            }
        }
        return qi0.b(xu5Var.K == 0 ? 4 : 2, 0, 0, 0);
    }

    public final void F() {
        oyb.j("Legacy decoding is disabled, can't handle " + this.W0.n + " samples (expected application/x-media3-cues).", Objects.equals(this.W0.n, "application/cea-608") || Objects.equals(this.W0.n, "application/x-mp4-cea-608") || Objects.equals(this.W0.n, "application/cea-708"));
    }

    public final long G() {
        if (this.Q0 == -1) {
            return Long.MAX_VALUE;
        }
        this.O0.getClass();
        if (this.Q0 >= this.O0.u()) {
            return Long.MAX_VALUE;
        }
        return this.O0.k(this.Q0);
    }

    public final long H(long j) {
        oyb.k(j != -9223372036854775807L);
        oyb.k(this.X0 != -9223372036854775807L);
        return j - this.X0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void J() {
        /*
            r7 = this;
            r0 = 1
            r7.K0 = r0
            xu5 r1 = r7.W0
            r1.getClass()
            k1e r2 = r7.J0
            wwc r2 = (defpackage.wwc) r2
            r2.getClass()
            java.lang.String r3 = r1.n
            if (r3 == 0) goto L4f
            int r4 = r1.G
            r5 = -1
            int r6 = r3.hashCode()
            switch(r6) {
                case 930165504: goto L33;
                case 1566015601: goto L2a;
                case 1566016562: goto L1f;
                default: goto L1d;
            }
        L1d:
            r0 = r5
            goto L3d
        L1f:
            java.lang.String r0 = "application/cea-708"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L28
            goto L1d
        L28:
            r0 = 2
            goto L3d
        L2a:
            java.lang.String r6 = "application/cea-608"
            boolean r6 = r3.equals(r6)
            if (r6 != 0) goto L3d
            goto L1d
        L33:
            java.lang.String r0 = "application/x-mp4-cea-608"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L3c
            goto L1d
        L3c:
            r0 = 0
        L3d:
            switch(r0) {
                case 0: goto L49;
                case 1: goto L49;
                case 2: goto L41;
                default: goto L40;
            }
        L40:
            goto L4f
        L41:
            yx1 r0 = new yx1
            java.util.List r1 = r1.q
            r0.<init>(r4, r1)
            goto L70
        L49:
            rx1 r0 = new rx1
            r0.<init>(r3, r4)
            goto L70
        L4f:
            java.lang.Object r0 = r2.b
            smc r0 = (defpackage.smc) r0
            boolean r2 = r0.b(r1)
            if (r2 == 0) goto L78
            u1e r0 = r0.d(r1)
            qm0 r1 = new qm0
            java.lang.Class r2 = r0.getClass()
            java.lang.String r2 = r2.getSimpleName()
            java.lang.String r3 = "Decoder"
            r2.concat(r3)
            r1.<init>(r0)
            r0 = r1
        L70:
            r7.M0 = r0
            long r1 = r7.A0
            r0.b(r1)
            return
        L78:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Attempted to create decoder for unsupported MIME type: "
            java.lang.String r0 = defpackage.rf0.h(r0, r3)
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.age.J():void");
    }

    public final void K(vw3 vw3Var) {
        ws6 ws6Var = vw3Var.a;
        h45 h45Var = this.S0;
        h45Var.a.B0.f(27, new d52(5, ws6Var));
        n45 n45Var = h45Var.a;
        n45Var.n1 = vw3Var;
        n45Var.B0.f(27, new r34(15, vw3Var));
    }

    public final void L() {
        this.N0 = null;
        this.Q0 = -1;
        q1e q1eVar = this.O0;
        if (q1eVar != null) {
            q1eVar.w();
            this.O0 = null;
        }
        q1e q1eVar2 = this.P0;
        if (q1eVar2 != null) {
            q1eVar2.w();
            this.P0 = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        K((vw3) message.obj);
        return true;
    }

    @Override // defpackage.qi0
    public final String l() {
        return "TextRenderer";
    }

    @Override // defpackage.qi0
    public final boolean n() {
        return this.V0;
    }

    @Override // defpackage.qi0
    public final boolean p() {
        return true;
    }

    @Override // defpackage.qi0
    public final void q() {
        this.W0 = null;
        this.Z0 = -9223372036854775807L;
        vw3 vw3Var = new vw3(H(this.Y0), e8c.X);
        Handler handler = this.R0;
        if (handler != null) {
            handler.obtainMessage(1, vw3Var).sendToTarget();
        } else {
            K(vw3Var);
        }
        this.X0 = -9223372036854775807L;
        this.Y0 = -9223372036854775807L;
        if (this.M0 != null) {
            L();
            j1e j1eVar = this.M0;
            j1eVar.getClass();
            j1eVar.release();
            this.M0 = null;
            this.L0 = 0;
        }
    }

    @Override // defpackage.qi0
    public final void s(long j, boolean z) {
        this.Y0 = j;
        ww3 ww3Var = this.I0;
        if (ww3Var != null) {
            ww3Var.clear();
        }
        vw3 vw3Var = new vw3(H(this.Y0), e8c.X);
        Handler handler = this.R0;
        if (handler != null) {
            handler.obtainMessage(1, vw3Var).sendToTarget();
        } else {
            K(vw3Var);
        }
        this.U0 = false;
        this.V0 = false;
        this.Z0 = -9223372036854775807L;
        xu5 xu5Var = this.W0;
        if (xu5Var == null || Objects.equals(xu5Var.n, "application/x-media3-cues")) {
            return;
        }
        if (this.L0 == 0) {
            L();
            j1e j1eVar = this.M0;
            j1eVar.getClass();
            j1eVar.flush();
            j1eVar.b(this.A0);
            return;
        }
        L();
        j1e j1eVar2 = this.M0;
        j1eVar2.getClass();
        j1eVar2.release();
        this.M0 = null;
        this.L0 = 0;
        J();
    }

    @Override // defpackage.qi0
    public final void x(xu5[] xu5VarArr, long j, long j2) {
        this.X0 = j2;
        xu5 xu5Var = xu5VarArr[0];
        this.W0 = xu5Var;
        if (Objects.equals(xu5Var.n, "application/x-media3-cues")) {
            this.I0 = this.W0.H == 1 ? new nm8() : new xe6(2);
            return;
        }
        F();
        if (this.M0 != null) {
            this.L0 = 1;
        } else {
            J();
        }
    }

    @Override // defpackage.qi0
    public final void z(long j, long j2) {
        boolean z;
        long jK;
        if (this.C0) {
            long j3 = this.Z0;
            if (j3 != -9223372036854775807L && j >= j3) {
                L();
                this.V0 = true;
            }
        }
        if (this.V0) {
            return;
        }
        xu5 xu5Var = this.W0;
        xu5Var.getClass();
        boolean zEquals = Objects.equals(xu5Var.n, "application/x-media3-cues");
        Handler handler = this.R0;
        boolean zB = false;
        zB = false;
        zB = false;
        qe4 qe4Var = this.T0;
        if (zEquals) {
            this.I0.getClass();
            if (!this.U0) {
                n24 n24Var = this.H0;
                if (y(qe4Var, n24Var, 0) == -4) {
                    if (n24Var.f(4)) {
                        this.U0 = true;
                    } else {
                        n24Var.y();
                        ByteBuffer byteBuffer = n24Var.X;
                        byteBuffer.getClass();
                        long j4 = n24Var.Z;
                        byte[] bArrArray = byteBuffer.array();
                        int iArrayOffset = byteBuffer.arrayOffset();
                        int iLimit = byteBuffer.limit();
                        this.G0.getClass();
                        Parcel parcelObtain = Parcel.obtain();
                        parcelObtain.unmarshall(bArrArray, iArrayOffset, iLimit);
                        parcelObtain.setDataPosition(0);
                        Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
                        parcelObtain.recycle();
                        ArrayList parcelableArrayList = bundle.getParcelableArrayList("c");
                        parcelableArrayList.getClass();
                        ts6 ts6VarI = ws6.i();
                        for (int i = 0; i < parcelableArrayList.size(); i++) {
                            Bundle bundle2 = (Bundle) parcelableArrayList.get(i);
                            bundle2.getClass();
                            ts6VarI.a(uw3.a(bundle2));
                        }
                        xw3 xw3Var = new xw3(j4, bundle.getLong("d"), ts6VarI.j());
                        n24Var.v();
                        zB = this.I0.b(xw3Var, j);
                    }
                }
            }
            long jA = this.I0.a(this.Y0);
            if (jA == Long.MIN_VALUE && this.U0 && !zB) {
                this.V0 = true;
            }
            if (jA != Long.MIN_VALUE && jA <= j) {
                zB = true;
            }
            if (zB) {
                ws6 ws6VarC = this.I0.c(j);
                long jD = this.I0.d(j);
                vw3 vw3Var = new vw3(H(jD), ws6VarC);
                if (handler != null) {
                    handler.obtainMessage(1, vw3Var).sendToTarget();
                } else {
                    K(vw3Var);
                }
                this.I0.e(jD);
            }
            this.Y0 = j;
            return;
        }
        F();
        this.Y0 = j;
        if (this.P0 == null) {
            j1e j1eVar = this.M0;
            j1eVar.getClass();
            j1eVar.a(j);
            try {
                j1e j1eVar2 = this.M0;
                j1eVar2.getClass();
                this.P0 = (q1e) j1eVar2.c();
            } catch (SubtitleDecoderException e) {
                ez3.B("Subtitle decoding failed. streamFormat=" + this.W0, e);
                vw3 vw3Var2 = new vw3(H(this.Y0), e8c.X);
                if (handler != null) {
                    handler.obtainMessage(1, vw3Var2).sendToTarget();
                } else {
                    K(vw3Var2);
                }
                L();
                j1e j1eVar3 = this.M0;
                j1eVar3.getClass();
                j1eVar3.release();
                this.M0 = null;
                this.L0 = 0;
                J();
                return;
            }
        }
        if (this.w0 != 2) {
            return;
        }
        if (this.O0 != null) {
            long jG = G();
            z = false;
            while (jG <= j) {
                this.Q0++;
                jG = G();
                z = true;
            }
        } else {
            z = false;
        }
        q1e q1eVar = this.P0;
        boolean z2 = z;
        if (q1eVar != null) {
            z2 = z;
            if (!q1eVar.f(4)) {
                z2 = z;
                if (q1eVar.c <= j) {
                    q1e q1eVar2 = this.O0;
                    if (q1eVar2 != null) {
                        q1eVar2.w();
                    }
                    this.Q0 = q1eVar.h(j);
                    this.O0 = q1eVar;
                    this.P0 = null;
                    z2 = true;
                }
            } else if (!z) {
                z2 = z;
                if (G() == Long.MAX_VALUE) {
                    if (this.L0 == 2) {
                        L();
                        j1e j1eVar4 = this.M0;
                        j1eVar4.getClass();
                        j1eVar4.release();
                        this.M0 = null;
                        this.L0 = 0;
                        J();
                        z2 = z;
                    } else {
                        L();
                        this.V0 = true;
                        z2 = z;
                    }
                }
            }
        }
        if (z2) {
            this.O0.getClass();
            int iH = this.O0.h(j);
            if (iH == 0 || this.O0.u() == 0) {
                jK = this.O0.c;
            } else if (iH == -1) {
                q1e q1eVar3 = this.O0;
                jK = q1eVar3.k(q1eVar3.u() - 1);
            } else {
                jK = this.O0.k(iH - 1);
            }
            vw3 vw3Var3 = new vw3(H(jK), this.O0.q(j));
            if (handler != null) {
                handler.obtainMessage(1, vw3Var3).sendToTarget();
            } else {
                K(vw3Var3);
            }
        }
        if (this.L0 == 2) {
            return;
        }
        while (!this.U0) {
            try {
                o1e o1eVar = this.N0;
                if (o1eVar == null) {
                    j1e j1eVar5 = this.M0;
                    j1eVar5.getClass();
                    o1eVar = (o1e) j1eVar5.e();
                    if (o1eVar == null) {
                        return;
                    } else {
                        this.N0 = o1eVar;
                    }
                }
                if (this.L0 == 1) {
                    o1eVar.b = 4;
                    j1e j1eVar6 = this.M0;
                    j1eVar6.getClass();
                    j1eVar6.d(o1eVar);
                    this.N0 = null;
                    this.L0 = 2;
                    return;
                }
                int iY = y(qe4Var, o1eVar, 0);
                if (iY == -4) {
                    if (o1eVar.f(4)) {
                        this.U0 = true;
                        this.K0 = false;
                    } else {
                        xu5 xu5Var2 = (xu5) qe4Var.c;
                        if (xu5Var2 == null) {
                            return;
                        }
                        o1eVar.z0 = xu5Var2.s;
                        o1eVar.y();
                        this.K0 &= !o1eVar.f(1);
                    }
                    if (!this.K0) {
                        j1e j1eVar7 = this.M0;
                        j1eVar7.getClass();
                        j1eVar7.d(o1eVar);
                        this.N0 = null;
                    }
                } else if (iY == -3) {
                    return;
                }
            } catch (SubtitleDecoderException e2) {
                ez3.B("Subtitle decoding failed. streamFormat=" + this.W0, e2);
                vw3 vw3Var4 = new vw3(H(this.Y0), e8c.X);
                if (handler != null) {
                    handler.obtainMessage(1, vw3Var4).sendToTarget();
                } else {
                    K(vw3Var4);
                }
                L();
                j1e j1eVar8 = this.M0;
                j1eVar8.getClass();
                j1eVar8.release();
                this.M0 = null;
                this.L0 = 0;
                J();
                return;
            }
        }
    }
}

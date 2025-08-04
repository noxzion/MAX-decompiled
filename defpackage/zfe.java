package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class zfe extends pi0 implements Handler.Callback {
    public final Handler B0;
    public final g45 C0;
    public final g02 D0;
    public final otf E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public int I0;
    public vu5 J0;
    public i1e K0;
    public n1e L0;
    public p1e M0;
    public p1e N0;
    public int O0;
    public long P0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zfe(g45 g45Var, Looper looper) {
        Handler handler;
        super(3);
        g02 g02Var = g02.Y;
        this.C0 = g45Var;
        if (looper == null) {
            handler = null;
        } else {
            int i = mze.a;
            handler = new Handler(looper, this);
        }
        this.B0 = handler;
        this.D0 = g02Var;
        this.E0 = new otf();
        this.P0 = -9223372036854775807L;
    }

    @Override // defpackage.pi0
    public final int A(vu5 vu5Var) {
        this.D0.getClass();
        String str = vu5Var.A0;
        if ("text/vtt".equals(str) || "text/x-ssa".equals(str) || "application/ttml+xml".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-subrip".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/cea-608".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/cea-708".equals(str) || "application/dvbsubs".equals(str) || "application/pgs".equals(str) || "text/x-exoplayer-cues".equals(str)) {
            return pi0.b(vu5Var.T0 == 0 ? 4 : 2, 0, 0);
        }
        return b49.i(vu5Var.A0) ? pi0.b(1, 0, 0) : pi0.b(0, 0, 0);
    }

    public final long C() {
        if (this.O0 == -1) {
            return Long.MAX_VALUE;
        }
        this.M0.getClass();
        if (this.O0 >= this.M0.u()) {
            return Long.MAX_VALUE;
        }
        return this.M0.k(this.O0);
    }

    public final void D(SubtitleDecoderException subtitleDecoderException) {
        String strValueOf = String.valueOf(this.J0);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 39);
        sb.append("Subtitle decoding failed. streamFormat=");
        sb.append(strValueOf);
        oyb.b(sb.toString(), subtitleDecoderException);
        List listEmptyList = Collections.emptyList();
        Handler handler = this.B0;
        if (handler != null) {
            handler.obtainMessage(0, listEmptyList).sendToTarget();
        } else {
            m45 m45Var = this.C0.a;
            m45Var.getClass();
            m45Var.B0.m(27, new d52(4, listEmptyList));
        }
        F();
        i1e i1eVar = this.K0;
        i1eVar.getClass();
        i1eVar.release();
        this.K0 = null;
        this.I0 = 0;
        E();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void E() {
        /*
            Method dump skipped, instructions count: 348
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zfe.E():void");
    }

    public final void F() {
        this.L0 = null;
        this.O0 = -1;
        p1e p1eVar = this.M0;
        if (p1eVar != null) {
            p1eVar.v();
            this.M0 = null;
        }
        p1e p1eVar2 = this.N0;
        if (p1eVar2 != null) {
            p1eVar2.v();
            this.N0 = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        List list = (List) message.obj;
        m45 m45Var = this.C0.a;
        m45Var.getClass();
        m45Var.B0.m(27, new d52(4, list));
        return true;
    }

    @Override // defpackage.pi0
    public final String k() {
        return "TextRenderer";
    }

    @Override // defpackage.pi0
    public final boolean m() {
        return this.G0;
    }

    @Override // defpackage.pi0
    public final boolean n() {
        return true;
    }

    @Override // defpackage.pi0
    public final void o() {
        this.J0 = null;
        this.P0 = -9223372036854775807L;
        List listEmptyList = Collections.emptyList();
        Handler handler = this.B0;
        if (handler != null) {
            handler.obtainMessage(0, listEmptyList).sendToTarget();
        } else {
            m45 m45Var = this.C0.a;
            m45Var.getClass();
            m45Var.B0.m(27, new d52(4, listEmptyList));
        }
        F();
        i1e i1eVar = this.K0;
        i1eVar.getClass();
        i1eVar.release();
        this.K0 = null;
        this.I0 = 0;
    }

    @Override // defpackage.pi0
    public final void q(long j, boolean z) {
        List listEmptyList = Collections.emptyList();
        Handler handler = this.B0;
        if (handler != null) {
            handler.obtainMessage(0, listEmptyList).sendToTarget();
        } else {
            m45 m45Var = this.C0.a;
            m45Var.getClass();
            m45Var.B0.m(27, new d52(4, listEmptyList));
        }
        this.F0 = false;
        this.G0 = false;
        this.P0 = -9223372036854775807L;
        if (this.I0 == 0) {
            F();
            i1e i1eVar = this.K0;
            i1eVar.getClass();
            i1eVar.flush();
            return;
        }
        F();
        i1e i1eVar2 = this.K0;
        i1eVar2.getClass();
        i1eVar2.release();
        this.K0 = null;
        this.I0 = 0;
        E();
    }

    @Override // defpackage.pi0
    public final void u(vu5[] vu5VarArr, long j, long j2) {
        this.J0 = vu5VarArr[0];
        if (this.K0 != null) {
            this.I0 = 1;
        } else {
            E();
        }
    }

    @Override // defpackage.pi0
    public final void w(long j, long j2) {
        boolean z;
        otf otfVar = this.E0;
        if (this.z0) {
            long j3 = this.P0;
            if (j3 != -9223372036854775807L && j >= j3) {
                F();
                this.G0 = true;
            }
        }
        if (this.G0) {
            return;
        }
        if (this.N0 == null) {
            i1e i1eVar = this.K0;
            i1eVar.getClass();
            i1eVar.a(j);
            try {
                i1e i1eVar2 = this.K0;
                i1eVar2.getClass();
                this.N0 = i1eVar2.c();
            } catch (SubtitleDecoderException e) {
                D(e);
                return;
            }
        }
        if (this.Y != 2) {
            return;
        }
        if (this.M0 != null) {
            long jC = C();
            z = false;
            while (jC <= j) {
                this.O0++;
                jC = C();
                z = true;
            }
        } else {
            z = false;
        }
        p1e p1eVar = this.N0;
        if (p1eVar != null) {
            if (p1eVar.f(4)) {
                if (!z && C() == Long.MAX_VALUE) {
                    if (this.I0 == 2) {
                        F();
                        i1e i1eVar3 = this.K0;
                        i1eVar3.getClass();
                        i1eVar3.release();
                        this.K0 = null;
                        this.I0 = 0;
                        E();
                    } else {
                        F();
                        this.G0 = true;
                    }
                }
            } else if (p1eVar.c <= j) {
                p1e p1eVar2 = this.M0;
                if (p1eVar2 != null) {
                    p1eVar2.v();
                }
                this.O0 = p1eVar.h(j);
                this.M0 = p1eVar;
                this.N0 = null;
                z = true;
            }
        }
        if (z) {
            this.M0.getClass();
            List listQ = this.M0.q(j);
            Handler handler = this.B0;
            if (handler != null) {
                handler.obtainMessage(0, listQ).sendToTarget();
            } else {
                m45 m45Var = this.C0.a;
                m45Var.getClass();
                m45Var.B0.m(27, new d52(4, listQ));
            }
        }
        if (this.I0 == 2) {
            return;
        }
        while (!this.F0) {
            try {
                n1e n1eVar = this.L0;
                if (n1eVar == null) {
                    i1e i1eVar4 = this.K0;
                    i1eVar4.getClass();
                    n1eVar = (n1e) i1eVar4.e();
                    if (n1eVar == null) {
                        return;
                    } else {
                        this.L0 = n1eVar;
                    }
                }
                if (this.I0 == 1) {
                    n1eVar.b = 4;
                    i1e i1eVar5 = this.K0;
                    i1eVar5.getClass();
                    i1eVar5.l(n1eVar);
                    this.L0 = null;
                    this.I0 = 2;
                    return;
                }
                int iV = v(otfVar, n1eVar, 0);
                if (iV == -4) {
                    if (n1eVar.f(4)) {
                        this.F0 = true;
                        this.H0 = false;
                    } else {
                        vu5 vu5Var = (vu5) otfVar.b;
                        if (vu5Var == null) {
                            return;
                        }
                        n1eVar.y0 = vu5Var.E0;
                        n1eVar.y();
                        this.H0 &= !n1eVar.f(1);
                    }
                    if (!this.H0) {
                        i1e i1eVar6 = this.K0;
                        i1eVar6.getClass();
                        i1eVar6.l(n1eVar);
                        this.L0 = null;
                    }
                } else if (iV == -3) {
                    return;
                }
            } catch (SubtitleDecoderException e2) {
                D(e2);
                return;
            }
        }
    }
}

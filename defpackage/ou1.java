package defpackage;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class ou1 extends pi0 {
    public final m24 B0;
    public final yze C0;
    public long D0;
    public nu1 E0;
    public long F0;

    public ou1() {
        super(6);
        this.B0 = new m24(1);
        this.C0 = new yze(3, false);
    }

    @Override // defpackage.pi0
    public final int A(vu5 vu5Var) {
        return "application/x-camera-motion".equals(vu5Var.A0) ? pi0.b(4, 0, 0) : pi0.b(0, 0, 0);
    }

    @Override // defpackage.pi0, defpackage.iza
    public final void a(int i, Object obj) {
        if (i == 8) {
            this.E0 = (nu1) obj;
        }
    }

    @Override // defpackage.pi0
    public final String k() {
        return "CameraMotionRenderer";
    }

    @Override // defpackage.pi0
    public final boolean m() {
        return l();
    }

    @Override // defpackage.pi0
    public final boolean n() {
        return true;
    }

    @Override // defpackage.pi0
    public final void o() {
        nu1 nu1Var = this.E0;
        if (nu1Var != null) {
            nu1Var.c();
        }
    }

    @Override // defpackage.pi0
    public final void q(long j, boolean z) {
        this.F0 = Long.MIN_VALUE;
        nu1 nu1Var = this.E0;
        if (nu1Var != null) {
            nu1Var.c();
        }
    }

    @Override // defpackage.pi0
    public final void u(vu5[] vu5VarArr, long j, long j2) {
        this.D0 = j2;
    }

    @Override // defpackage.pi0
    public final void w(long j, long j2) {
        float[] fArr;
        while (!l() && this.F0 < 100000 + j) {
            m24 m24Var = this.B0;
            m24Var.v();
            otf otfVar = this.b;
            otfVar.w();
            if (v(otfVar, m24Var, 0) != -4 || m24Var.f(4)) {
                return;
            }
            this.F0 = m24Var.Y;
            if (this.E0 != null && !m24Var.f(Integer.MIN_VALUE)) {
                m24Var.y();
                ByteBuffer byteBuffer = m24Var.o;
                int i = mze.a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] bArrArray = byteBuffer.array();
                    int iLimit = byteBuffer.limit();
                    yze yzeVar = this.C0;
                    yzeVar.F(iLimit, bArrArray);
                    yzeVar.H(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i2 = 0; i2 < 3; i2++) {
                        fArr2[i2] = Float.intBitsToFloat(yzeVar.j());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.E0.b(this.F0 - this.D0, fArr);
                }
            }
        }
    }
}

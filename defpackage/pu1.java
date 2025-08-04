package defpackage;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class pu1 extends qi0 {
    public final n24 G0;
    public final ija H0;
    public long I0;
    public j45 J0;
    public long K0;

    public pu1() {
        super(6);
        this.G0 = new n24(1);
        this.H0 = new ija();
    }

    @Override // defpackage.qi0
    public final int D(xu5 xu5Var) {
        return "application/x-camera-motion".equals(xu5Var.n) ? qi0.b(4, 0, 0, 0) : qi0.b(0, 0, 0, 0);
    }

    @Override // defpackage.qi0, defpackage.jza
    public final void a(int i, Object obj) {
        if (i == 8) {
            this.J0 = (j45) obj;
        }
    }

    @Override // defpackage.qi0
    public final String l() {
        return "CameraMotionRenderer";
    }

    @Override // defpackage.qi0
    public final boolean n() {
        return m();
    }

    @Override // defpackage.qi0
    public final boolean p() {
        return true;
    }

    @Override // defpackage.qi0
    public final void q() {
        j45 j45Var = this.J0;
        if (j45Var != null) {
            j45Var.c();
        }
    }

    @Override // defpackage.qi0
    public final void s(long j, boolean z) {
        this.K0 = Long.MIN_VALUE;
        j45 j45Var = this.J0;
        if (j45Var != null) {
            j45Var.c();
        }
    }

    @Override // defpackage.qi0
    public final void x(xu5[] xu5VarArr, long j, long j2) {
        this.I0 = j2;
    }

    @Override // defpackage.qi0
    public final void z(long j, long j2) {
        float[] fArr;
        while (!m() && this.K0 < 100000 + j) {
            n24 n24Var = this.G0;
            n24Var.v();
            qe4 qe4Var = this.c;
            qe4Var.t();
            if (y(qe4Var, n24Var, 0) != -4 || n24Var.f(4)) {
                return;
            }
            long j3 = n24Var.Z;
            this.K0 = j3;
            boolean z = j3 < this.A0;
            if (this.J0 != null && !z) {
                n24Var.y();
                ByteBuffer byteBuffer = n24Var.X;
                int i = oze.a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] bArrArray = byteBuffer.array();
                    int iLimit = byteBuffer.limit();
                    ija ijaVar = this.H0;
                    ijaVar.E(iLimit, bArrArray);
                    ijaVar.G(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i2 = 0; i2 < 3; i2++) {
                        fArr2[i2] = Float.intBitsToFloat(ijaVar.i());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.J0.b(this.K0 - this.I0, fArr);
                }
            }
        }
    }
}

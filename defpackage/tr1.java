package defpackage;

import android.hardware.camera2.TotalCaptureResult;

/* loaded from: classes.dex */
public final class tr1 implements zr1 {
    public final zq1 a;
    public final kp0 b;
    public final int c;
    public boolean d = false;

    public tr1(zq1 zq1Var, int i, kp0 kp0Var) {
        this.a = zq1Var;
        this.c = i;
        this.b = kp0Var;
    }

    @Override // defpackage.zr1
    public final ch7 a(TotalCaptureResult totalCaptureResult) {
        if (!w30.g(this.c, totalCaptureResult)) {
            return ct0.w(Boolean.FALSE);
        }
        this.d = true;
        j36 j36VarA = j36.a(hwf.f(new rgc(24, this)));
        sr1 sr1Var = new sr1(0);
        mh4 mh4VarJ = pa2.j();
        j36VarA.getClass();
        return ct0.N(j36VarA, new e3(sr1Var), mh4VarJ);
    }

    @Override // defpackage.zr1
    public final boolean b() {
        return this.c == 0;
    }

    @Override // defpackage.zr1
    public final void c() {
        if (this.d) {
            this.a.h.a(false, true);
            this.b.b = false;
        }
    }
}

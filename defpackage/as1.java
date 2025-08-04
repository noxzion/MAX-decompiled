package defpackage;

import android.hardware.camera2.TotalCaptureResult;

/* loaded from: classes.dex */
public final class as1 implements yq1 {
    public sn1 a;
    public final vn1 b = hwf.f(new rgc(27, this));
    public final ak0 c;

    public as1(ak0 ak0Var) {
        this.c = ak0Var;
    }

    @Override // defpackage.yq1
    public final boolean a(TotalCaptureResult totalCaptureResult) {
        ak0 ak0Var = this.c;
        if (ak0Var != null && !ak0Var.a(totalCaptureResult)) {
            return false;
        }
        this.a.b(totalCaptureResult);
        return true;
    }
}

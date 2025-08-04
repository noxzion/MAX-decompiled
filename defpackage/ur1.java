package defpackage;

import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;

/* loaded from: classes.dex */
public final class ur1 implements zr1 {
    public final zq1 a;
    public boolean b = false;

    public ur1(zq1 zq1Var) {
        this.a = zq1Var;
    }

    @Override // defpackage.zr1
    public final ch7 a(TotalCaptureResult totalCaptureResult) {
        Integer num;
        Integer num2;
        as6 as6VarW = ct0.w(Boolean.TRUE);
        if (totalCaptureResult == null || (num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)) == null) {
            return as6VarW;
        }
        int iIntValue = num.intValue();
        if ((iIntValue == 1 || iIntValue == 2) && (num2 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE)) != null && num2.intValue() == 0) {
            this.b = true;
            this.a.h.e(false);
        }
        return as6VarW;
    }

    @Override // defpackage.zr1
    public final boolean b() {
        return true;
    }

    @Override // defpackage.zr1
    public final void c() {
        if (this.b) {
            this.a.h.a(true, false);
        }
    }
}

package defpackage;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.ImageCapturePixelHDRPlusQuirk;

/* loaded from: classes.dex */
public final class dq6 extends rr1 {
    public static final dq6 c = new dq6(new j06());
    public final j06 b;

    public dq6(j06 j06Var) {
        this.b = j06Var;
    }

    @Override // defpackage.rr1
    public final void a(pye pyeVar, w30 w30Var) {
        super.a(pyeVar, w30Var);
        if (!(pyeVar instanceof cq6)) {
            throw new IllegalArgumentException("config is not ImageCaptureConfig");
        }
        cq6 cq6Var = (cq6) pyeVar;
        fc9 fc9VarC = fc9.c();
        z80 z80Var = cq6.b;
        if (cq6Var.l(z80Var)) {
            j06 j06Var = this.b;
            int iIntValue = ((Integer) cq6Var.h(z80Var)).intValue();
            j06Var.getClass();
            if (((ImageCapturePixelHDRPlusQuirk) zf4.a.j(ImageCapturePixelHDRPlusQuirk.class)) != null) {
                if (iIntValue == 0) {
                    CaptureRequest.Key key = CaptureRequest.CONTROL_ENABLE_ZSL;
                    fc9VarC.j(js1.Q(key), Boolean.TRUE);
                } else if (iIntValue == 1) {
                    CaptureRequest.Key key2 = CaptureRequest.CONTROL_ENABLE_ZSL;
                    fc9VarC.j(js1.Q(key2), Boolean.FALSE);
                }
            }
        }
        w30Var.c(new js1(7, hga.a(fc9VarC)));
    }
}

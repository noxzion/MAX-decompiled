package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.core.CameraControl$OperationCanceledException;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class ene {
    public final zq1 a;
    public final vb9 b = new vb9(0);
    public final boolean c;
    public final Executor d;
    public boolean e;
    public sn1 f;
    public boolean g;

    public ene(zq1 zq1Var, et1 et1Var, ryc rycVar) {
        this.a = zq1Var;
        this.d = rycVar;
        this.c = pa2.w(new rgc(23, et1Var));
        zq1Var.p(new yq1() { // from class: dne
            @Override // defpackage.yq1
            public final boolean a(TotalCaptureResult totalCaptureResult) {
                ene eneVar = this.a;
                if (eneVar.f != null) {
                    Integer num = (Integer) totalCaptureResult.getRequest().get(CaptureRequest.FLASH_MODE);
                    if ((num != null && num.intValue() == 2) == eneVar.g) {
                        eneVar.f.b(null);
                        eneVar.f = null;
                    }
                }
                return false;
            }
        });
    }

    public static void b(vb9 vb9Var, Integer num) {
        if (gt0.C()) {
            vb9Var.k(num);
        } else {
            vb9Var.i(num);
        }
    }

    public final void a(sn1 sn1Var, boolean z) {
        if (!this.c) {
            if (sn1Var != null) {
                sn1Var.d(new IllegalStateException("No flash unit"));
                return;
            }
            return;
        }
        boolean z2 = this.e;
        vb9 vb9Var = this.b;
        if (!z2) {
            b(vb9Var, 0);
            if (sn1Var != null) {
                sn1Var.d(new CameraControl$OperationCanceledException("Camera is not active."));
                return;
            }
            return;
        }
        this.g = z;
        this.a.r(z);
        b(vb9Var, Integer.valueOf(z ? 1 : 0));
        sn1 sn1Var2 = this.f;
        if (sn1Var2 != null) {
            sn1Var2.d(new CameraControl$OperationCanceledException("There is a new enableTorch being set"));
        }
        this.f = sn1Var;
    }
}

package defpackage;

import androidx.camera.core.CameraControl$OperationCanceledException;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.impl.CameraControlInternal$CameraControlException;

/* loaded from: classes.dex */
public final class xr1 extends ps1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ sn1 b;

    public xr1() {
        this.a = 1;
        this.b = null;
    }

    @Override // defpackage.ps1
    public final void a(int i) {
        switch (this.a) {
            case 0:
                this.b.d(new ImageCaptureException("Capture request is cancelled because camera is closed", null));
                break;
            case 1:
                sn1 sn1Var = this.b;
                if (sn1Var != null) {
                    sn1Var.d(new CameraControl$OperationCanceledException("Camera is closed"));
                    break;
                }
                break;
            default:
                sn1 sn1Var2 = this.b;
                if (sn1Var2 != null) {
                    sn1Var2.d(new CameraControl$OperationCanceledException("Camera is closed"));
                    break;
                }
                break;
        }
    }

    @Override // defpackage.ps1
    public final void b(int i, ws1 ws1Var) {
        switch (this.a) {
            case 0:
                this.b.b(null);
                break;
            case 1:
                sn1 sn1Var = this.b;
                if (sn1Var != null) {
                    sn1Var.b(ws1Var);
                    break;
                }
                break;
            default:
                sn1 sn1Var2 = this.b;
                if (sn1Var2 != null) {
                    sn1Var2.b(null);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.ps1
    public final void c(int i, bqc bqcVar) {
        switch (this.a) {
            case 0:
                this.b.d(new ImageCaptureException("Capture request failed with reason ".concat("ERROR"), null));
                break;
            case 1:
                sn1 sn1Var = this.b;
                if (sn1Var != null) {
                    sn1Var.d(new CameraControlInternal$CameraControlException());
                    break;
                }
                break;
            default:
                sn1 sn1Var2 = this.b;
                if (sn1Var2 != null) {
                    sn1Var2.d(new CameraControlInternal$CameraControlException());
                    break;
                }
                break;
        }
    }

    public /* synthetic */ xr1(sn1 sn1Var, int i) {
        this.a = i;
        this.b = sn1Var;
    }
}

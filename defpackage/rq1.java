package defpackage;

import androidx.camera.core.CameraControl$OperationCanceledException;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final /* synthetic */ class rq1 implements tn1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ew0 b;

    public /* synthetic */ rq1(ew0 ew0Var, int i) {
        this.a = i;
        this.b = ew0Var;
    }

    @Override // defpackage.tn1
    public final String z(final sn1 sn1Var) {
        int i = this.a;
        final ew0 ew0Var = this.b;
        ew0Var.getClass();
        switch (i) {
            case 0:
                final int i2 = 1;
                ((Executor) ew0Var.o).execute(new Runnable() { // from class: qq1
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i2) {
                            case 0:
                                ew0 ew0Var2 = ew0Var;
                                ew0Var2.Y = true;
                                CameraControl$OperationCanceledException cameraControl$OperationCanceledException = new CameraControl$OperationCanceledException("Camera2CameraControl was updated with new options.");
                                sn1 sn1Var2 = (sn1) ew0Var2.w0;
                                if (sn1Var2 != null) {
                                    sn1Var2.d(cameraControl$OperationCanceledException);
                                    ew0Var2.w0 = null;
                                }
                                ew0Var2.w0 = sn1Var;
                                if (ew0Var2.b) {
                                    zq1 zq1Var = (zq1) ew0Var2.c;
                                    zq1Var.getClass();
                                    ct0.A(hwf.f(new rgc(22, zq1Var))).c(new b(25, ew0Var2), (Executor) ew0Var2.o);
                                    ew0Var2.Y = false;
                                    break;
                                }
                                break;
                            default:
                                ew0 ew0Var3 = ew0Var;
                                ew0Var3.Y = true;
                                CameraControl$OperationCanceledException cameraControl$OperationCanceledException2 = new CameraControl$OperationCanceledException("Camera2CameraControl was updated with new options.");
                                sn1 sn1Var3 = (sn1) ew0Var3.w0;
                                if (sn1Var3 != null) {
                                    sn1Var3.d(cameraControl$OperationCanceledException2);
                                    ew0Var3.w0 = null;
                                }
                                ew0Var3.w0 = sn1Var;
                                if (ew0Var3.b) {
                                    zq1 zq1Var2 = (zq1) ew0Var3.c;
                                    zq1Var2.getClass();
                                    ct0.A(hwf.f(new rgc(22, zq1Var2))).c(new b(25, ew0Var3), (Executor) ew0Var3.o);
                                    ew0Var3.Y = false;
                                    break;
                                }
                                break;
                        }
                    }
                });
                return "addCaptureRequestOptions";
            default:
                final int i3 = 0;
                ((Executor) ew0Var.o).execute(new Runnable() { // from class: qq1
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i3) {
                            case 0:
                                ew0 ew0Var2 = ew0Var;
                                ew0Var2.Y = true;
                                CameraControl$OperationCanceledException cameraControl$OperationCanceledException = new CameraControl$OperationCanceledException("Camera2CameraControl was updated with new options.");
                                sn1 sn1Var2 = (sn1) ew0Var2.w0;
                                if (sn1Var2 != null) {
                                    sn1Var2.d(cameraControl$OperationCanceledException);
                                    ew0Var2.w0 = null;
                                }
                                ew0Var2.w0 = sn1Var;
                                if (ew0Var2.b) {
                                    zq1 zq1Var = (zq1) ew0Var2.c;
                                    zq1Var.getClass();
                                    ct0.A(hwf.f(new rgc(22, zq1Var))).c(new b(25, ew0Var2), (Executor) ew0Var2.o);
                                    ew0Var2.Y = false;
                                    break;
                                }
                                break;
                            default:
                                ew0 ew0Var3 = ew0Var;
                                ew0Var3.Y = true;
                                CameraControl$OperationCanceledException cameraControl$OperationCanceledException2 = new CameraControl$OperationCanceledException("Camera2CameraControl was updated with new options.");
                                sn1 sn1Var3 = (sn1) ew0Var3.w0;
                                if (sn1Var3 != null) {
                                    sn1Var3.d(cameraControl$OperationCanceledException2);
                                    ew0Var3.w0 = null;
                                }
                                ew0Var3.w0 = sn1Var;
                                if (ew0Var3.b) {
                                    zq1 zq1Var2 = (zq1) ew0Var3.c;
                                    zq1Var2.getClass();
                                    ct0.A(hwf.f(new rgc(22, zq1Var2))).c(new b(25, ew0Var3), (Executor) ew0Var3.o);
                                    ew0Var3.Y = false;
                                    break;
                                }
                                break;
                        }
                    }
                });
                return "clearCaptureRequestOptions";
        }
    }
}

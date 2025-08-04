package defpackage;

import android.hardware.camera2.CameraManager;

/* loaded from: classes.dex */
public final class fr1 extends CameraManager.AvailabilityCallback implements av1 {
    public final String a;
    public boolean b = true;
    public final /* synthetic */ lr1 c;

    public fr1(lr1 lr1Var, String str) {
        this.c = lr1Var;
        this.a = str;
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraAvailable(String str) {
        if (this.a.equals(str)) {
            this.b = true;
            if (this.c.W0 == 4) {
                this.c.J(false);
            }
        }
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraUnavailable(String str) {
        if (this.a.equals(str)) {
            this.b = false;
        }
    }
}

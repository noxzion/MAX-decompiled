package defpackage;

import androidx.camera.camera2.internal.compat.quirk.AutoFlashUnderExposedQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureIntentPreviewQuirk;
import androidx.camera.camera2.internal.compat.quirk.CrashWhenTakingPhotoWithAutoFlashAEModeQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailWithAutoFlashQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailedForVideoSnapshotQuirk;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class kp0 {
    public static final kp0 c;
    public boolean a;
    public boolean b;

    static {
        boolean z = false;
        c = new kp0(z, z);
    }

    public /* synthetic */ kp0(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public kp0(xe6 xe6Var, int i) {
        boolean z;
        switch (i) {
            case 4:
                this.b = false;
                this.a = xe6Var.j(AutoFlashUnderExposedQuirk.class) != null;
                break;
            case 5:
            default:
                this.a = xe6Var.i(ImageCaptureFailWithAutoFlashQuirk.class);
                this.b = zf4.a.j(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class) != null;
                break;
            case 6:
                Iterator it = xe6Var.k(CaptureIntentPreviewQuirk.class).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                    } else if (((CaptureIntentPreviewQuirk) it.next()).c()) {
                        z = true;
                    }
                }
                this.a = z;
                this.b = xe6Var.i(ImageCaptureFailedForVideoSnapshotQuirk.class);
                break;
        }
    }
}

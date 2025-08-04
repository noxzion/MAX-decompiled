package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.media.ImageWriter;
import androidx.camera.camera2.internal.compat.quirk.ZslDisablerQuirk;

/* loaded from: classes.dex */
public final class ewf {
    public final et1 a;
    public final fwf b;
    public boolean c = false;
    public boolean d = false;
    public final boolean e;
    public final boolean f;
    public yic g;
    public sw1 h;
    public cs6 i;
    public ImageWriter j;

    public ewf(et1 et1Var) {
        boolean z;
        this.e = false;
        this.f = false;
        this.a = et1Var;
        int[] iArr = (int[]) et1Var.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr != null) {
            for (int i : iArr) {
                if (i == 4) {
                    z = true;
                    break;
                }
            }
            z = false;
        } else {
            z = false;
        }
        this.e = z;
        this.f = zf4.a.j(ZslDisablerQuirk.class) != null;
        this.b = new fwf(3, new hs1());
    }
}

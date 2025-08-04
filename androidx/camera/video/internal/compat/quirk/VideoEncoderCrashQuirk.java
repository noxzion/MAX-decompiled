package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import defpackage.fu1;
import defpackage.ma0;

/* loaded from: classes.dex */
public class VideoEncoderCrashQuirk implements VideoQualityQuirk {
    @Override // androidx.camera.video.internal.compat.quirk.VideoQualityQuirk
    public final boolean a(fu1 fu1Var, ma0 ma0Var) {
        return ("positivo".equalsIgnoreCase(Build.BRAND) && "twist 2 pro".equalsIgnoreCase(Build.MODEL)) && fu1Var.g() == 0 && ma0Var == ma0.d;
    }
}

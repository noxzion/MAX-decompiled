package androidx.camera.core.impl.utils;

import android.view.Surface;
import defpackage.x3;

/* loaded from: classes.dex */
public abstract class SurfaceUtil {
    static {
        System.loadLibrary("surface_util_jni");
    }

    public static x3 a(Surface surface) {
        int[] iArrNativeGetSurfaceInfo = nativeGetSurfaceInfo(surface);
        x3 x3Var = new x3();
        x3Var.a = 0;
        x3Var.b = 0;
        x3Var.c = 0;
        x3Var.a = iArrNativeGetSurfaceInfo[0];
        x3Var.b = iArrNativeGetSurfaceInfo[1];
        x3Var.c = iArrNativeGetSurfaceInfo[2];
        return x3Var;
    }

    private static native int[] nativeGetSurfaceInfo(Surface surface);
}

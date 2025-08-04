package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.camera.core.impl.CameraValidator$CameraIdListIncorrectException;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public abstract class fv1 {
    public static final wu1 a;

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new db7(2));
        a = new wu1(linkedHashSet);
    }

    public static void a(Context context, otf otfVar, wu1 wu1Var) throws CameraValidator$CameraIdListIncorrectException {
        Integer numB;
        int i = 0;
        IllegalArgumentException illegalArgumentException = null;
        if (Build.VERSION.SDK_INT >= 34 && km0.b(context) != 0) {
            LinkedHashSet linkedHashSetG = otfVar.G();
            if (linkedHashSetG.isEmpty()) {
                throw new CameraValidator$CameraIdListIncorrectException("No cameras available", 0, null);
            }
            km0.b(context);
            linkedHashSetG.size();
            return;
        }
        if (wu1Var != null) {
            try {
                numB = wu1Var.b();
                if (numB == null) {
                    return;
                }
            } catch (IllegalStateException unused) {
                return;
            }
        } else {
            numB = null;
        }
        String str = Build.DEVICE;
        PackageManager packageManager = context.getPackageManager();
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera") && (wu1Var == null || numB.intValue() == 1)) {
                wu1.c.c(otfVar.G());
                i = 1;
            }
        } catch (IllegalArgumentException e) {
            illegalArgumentException = e;
        }
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera.front") && (wu1Var == null || numB.intValue() == 0)) {
                wu1.b.c(otfVar.G());
                i++;
            }
        } catch (IllegalArgumentException e2) {
            illegalArgumentException = e2;
        }
        try {
            a.c(otfVar.G());
            i++;
        } catch (IllegalArgumentException unused2) {
        }
        if (illegalArgumentException == null) {
            return;
        }
        otfVar.G().toString();
        throw new CameraValidator$CameraIdListIncorrectException("Expected camera missing from device.", i, illegalArgumentException);
    }
}

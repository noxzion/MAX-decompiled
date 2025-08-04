package defpackage;

import android.util.Size;
import java.util.List;

/* loaded from: classes.dex */
public interface br6 extends q0c {
    public static final z80 B = new z80(js.class, null, "camerax.core.imageOutput.targetAspectRatio");
    public static final z80 C;
    public static final z80 D;
    public static final z80 E;
    public static final z80 F;
    public static final z80 G;
    public static final z80 H;
    public static final z80 I;
    public static final z80 J;
    public static final z80 K;

    static {
        Class cls = Integer.TYPE;
        C = new z80(cls, null, "camerax.core.imageOutput.targetRotation");
        D = new z80(cls, null, "camerax.core.imageOutput.appTargetRotation");
        E = new z80(cls, null, "camerax.core.imageOutput.mirrorMode");
        F = new z80(Size.class, null, "camerax.core.imageOutput.targetResolution");
        G = new z80(Size.class, null, "camerax.core.imageOutput.defaultResolution");
        H = new z80(Size.class, null, "camerax.core.imageOutput.maxResolution");
        I = new z80(List.class, null, "camerax.core.imageOutput.supportedResolutions");
        J = new z80(ibc.class, null, "camerax.core.imageOutput.resolutionSelector");
        K = new z80(List.class, null, "camerax.core.imageOutput.customOrderedResolutions");
    }

    static void A(br6 br6Var) {
        boolean zL = br6Var.l(B);
        boolean z = ((Size) br6Var.d(F, null)) != null;
        if (zL && z) {
            throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        }
        if (((ibc) br6Var.d(J, null)) != null) {
            if (zL || z) {
                throw new IllegalArgumentException("Cannot use setTargetResolution or setTargetAspectRatio with setResolutionSelector on the same config.");
            }
        }
    }

    default int B(int i) {
        return ((Integer) d(C, Integer.valueOf(i))).intValue();
    }
}

package defpackage;

import android.util.Range;

/* loaded from: classes.dex */
public interface pye extends gde, qq6 {
    public static final z80 k0 = new z80(c2d.class, null, "camerax.core.useCase.defaultSessionConfig");
    public static final z80 l0 = new z80(pw1.class, null, "camerax.core.useCase.defaultCaptureConfig");
    public static final z80 m0 = new z80(ks1.class, null, "camerax.core.useCase.sessionConfigUnpacker");
    public static final z80 n0 = new z80(rr1.class, null, "camerax.core.useCase.captureConfigUnpacker");
    public static final z80 o0;
    public static final z80 p0;
    public static final z80 q0;
    public static final z80 r0;
    public static final z80 s0;
    public static final z80 t0;
    public static final z80 u0;

    static {
        Class cls = Integer.TYPE;
        o0 = new z80(cls, null, "camerax.core.useCase.surfaceOccupancyPriority");
        p0 = new z80(Range.class, null, "camerax.core.useCase.targetFrameRate");
        Class cls2 = Boolean.TYPE;
        q0 = new z80(cls2, null, "camerax.core.useCase.zslDisabled");
        r0 = new z80(cls2, null, "camerax.core.useCase.highResolutionDisabled");
        s0 = new z80(rye.class, null, "camerax.core.useCase.captureType");
        t0 = new z80(cls, null, "camerax.core.useCase.previewStabilizationMode");
        u0 = new z80(cls, null, "camerax.core.useCase.videoStabilizationMode");
    }

    default rye t() {
        return (rye) h(s0);
    }

    default int u() {
        return ((Integer) d(u0, 0)).intValue();
    }

    default int y() {
        return ((Integer) d(t0, 0)).intValue();
    }
}

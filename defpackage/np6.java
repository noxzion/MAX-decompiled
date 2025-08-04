package defpackage;

/* loaded from: classes.dex */
public final class np6 implements pye, br6, yhe {
    public final hga a;
    public static final z80 b = new z80(gp6.class, null, "camerax.core.imageAnalysis.backpressureStrategy");
    public static final z80 c = new z80(Integer.TYPE, null, "camerax.core.imageAnalysis.imageQueueDepth");
    public static final z80 o = new z80(or6.class, null, "camerax.core.imageAnalysis.imageReaderProxyProvider");
    public static final z80 X = new z80(jp6.class, null, "camerax.core.imageAnalysis.outputImageFormat");
    public static final z80 Y = new z80(Boolean.class, null, "camerax.core.imageAnalysis.onePixelShiftEnabled");
    public static final z80 Z = new z80(Boolean.class, null, "camerax.core.imageAnalysis.outputImageRotationEnabled");

    public np6(hga hgaVar) {
        this.a = hgaVar;
    }

    @Override // defpackage.q0c
    public final ia3 getConfig() {
        return this.a;
    }

    @Override // defpackage.qq6
    public final int getInputFormat() {
        return 35;
    }
}

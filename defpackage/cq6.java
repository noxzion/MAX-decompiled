package defpackage;

/* loaded from: classes.dex */
public final class cq6 implements pye, br6, z17 {
    public static final z80 A0;
    public static final z80 X;
    public static final z80 Y;
    public static final z80 Z;
    public static final z80 b;
    public static final z80 c;
    public static final z80 o;
    public static final z80 w0;
    public static final z80 x0;
    public static final z80 y0;
    public static final z80 z0;
    public final hga a;

    static {
        Class cls = Integer.TYPE;
        b = new z80(cls, null, "camerax.core.imageCapture.captureMode");
        c = new z80(cls, null, "camerax.core.imageCapture.flashMode");
        o = new z80(nw1.class, null, "camerax.core.imageCapture.captureBundle");
        X = new z80(Integer.class, null, "camerax.core.imageCapture.bufferFormat");
        Y = new z80(Integer.class, null, "camerax.core.imageCapture.outputFormat");
        Z = new z80(or6.class, null, "camerax.core.imageCapture.imageReaderProxyProvider");
        w0 = new z80(Boolean.TYPE, null, "camerax.core.imageCapture.useSoftwareJpegEncoder");
        x0 = new z80(cls, null, "camerax.core.imageCapture.flashType");
        y0 = new z80(cls, null, "camerax.core.imageCapture.jpegCompressionQuality");
        z0 = new z80(aq6.class, null, "camerax.core.imageCapture.screenFlash");
        A0 = new z80(Boolean.class, null, "camerax.core.useCase.isPostviewEnabled");
    }

    public cq6(hga hgaVar) {
        this.a = hgaVar;
    }

    @Override // defpackage.q0c
    public final ia3 getConfig() {
        return this.a;
    }

    @Override // defpackage.qq6
    public final int getInputFormat() {
        return ((Integer) h(qq6.z)).intValue();
    }
}

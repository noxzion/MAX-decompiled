package defpackage;

/* loaded from: classes.dex */
public final class i2f implements pye, br6, yhe {
    public static final z80 b = new z80(d7f.class, null, "camerax.video.VideoCapture.videoOutput");
    public static final z80 c = new z80(t26.class, null, "camerax.video.VideoCapture.videoEncoderInfoFinder");
    public static final z80 o = new z80(Boolean.class, null, "camerax.video.VideoCapture.forceEnableSurfaceProcessing");
    public final hga a;

    public i2f(hga hgaVar) {
        e07.k(hgaVar.a.containsKey(b));
        this.a = hgaVar;
    }

    @Override // defpackage.q0c
    public final ia3 getConfig() {
        return this.a;
    }

    @Override // defpackage.qq6
    public final int getInputFormat() {
        return 34;
    }
}

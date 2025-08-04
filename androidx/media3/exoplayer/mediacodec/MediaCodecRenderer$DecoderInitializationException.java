package androidx.media3.exoplayer.mediacodec;

import defpackage.p28;
import defpackage.xu5;

/* loaded from: classes.dex */
public class MediaCodecRenderer$DecoderInitializationException extends Exception {
    public final String a;
    public final boolean b;
    public final p28 c;
    public final String o;

    public MediaCodecRenderer$DecoderInitializationException(xu5 xu5Var, MediaCodecUtil$DecoderQueryException mediaCodecUtil$DecoderQueryException, boolean z, int i) {
        this("Decoder init failed: [" + i + "], " + xu5Var, mediaCodecUtil$DecoderQueryException, xu5Var.n, z, null, "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_" + (i < 0 ? "neg_" : "") + Math.abs(i));
    }

    public MediaCodecRenderer$DecoderInitializationException(String str, Throwable th, String str2, boolean z, p28 p28Var, String str3) {
        super(str, th);
        this.a = str2;
        this.b = z;
        this.c = p28Var;
        this.o = str3;
    }
}

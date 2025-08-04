package androidx.media3.exoplayer.audio;

import defpackage.rf0;
import defpackage.th2;
import defpackage.xu5;

/* loaded from: classes.dex */
public final class AudioSink$InitializationException extends Exception {
    public final int a;
    public final boolean b;

    /* JADX WARN: Illegal instructions before constructor call */
    public AudioSink$InitializationException(int i, int i2, int i3, int i4, xu5 xu5Var, boolean z, RuntimeException runtimeException) {
        StringBuilder sbI = rf0.i("AudioTrack init failed ", i, " Config(", i2, ", ");
        th2.l(sbI, i3, ", ", i4, ") ");
        sbI.append(xu5Var);
        sbI.append(z ? " (recoverable)" : "");
        super(sbI.toString(), runtimeException);
        this.a = i;
        this.b = z;
    }
}

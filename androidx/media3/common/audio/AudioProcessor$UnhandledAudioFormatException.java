package androidx.media3.common.audio;

import defpackage.h50;

/* loaded from: classes.dex */
public final class AudioProcessor$UnhandledAudioFormatException extends Exception {
    public final h50 a;

    public AudioProcessor$UnhandledAudioFormatException(h50 h50Var) {
        this("Unhandled input format:", h50Var);
    }

    public AudioProcessor$UnhandledAudioFormatException(String str, h50 h50Var) {
        super(str + " " + h50Var);
        this.a = h50Var;
    }
}

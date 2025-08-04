package androidx.media3.exoplayer.audio;

import androidx.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;
import defpackage.xu5;

/* loaded from: classes.dex */
public final class AudioSink$ConfigurationException extends Exception {
    public final xu5 a;

    public AudioSink$ConfigurationException(AudioProcessor$UnhandledAudioFormatException audioProcessor$UnhandledAudioFormatException, xu5 xu5Var) {
        super(audioProcessor$UnhandledAudioFormatException);
        this.a = xu5Var;
    }

    public AudioSink$ConfigurationException(xu5 xu5Var, String str) {
        super(str);
        this.a = xu5Var;
    }
}

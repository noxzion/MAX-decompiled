package com.google.android.exoplayer2.audio;

import defpackage.vu5;

/* loaded from: classes.dex */
public final class AudioSink$ConfigurationException extends Exception {
    public final vu5 a;

    public AudioSink$ConfigurationException(AudioProcessor$UnhandledAudioFormatException audioProcessor$UnhandledAudioFormatException, vu5 vu5Var) {
        super(audioProcessor$UnhandledAudioFormatException);
        this.a = vu5Var;
    }

    public AudioSink$ConfigurationException(String str, vu5 vu5Var) {
        super(str);
        this.a = vu5Var;
    }
}

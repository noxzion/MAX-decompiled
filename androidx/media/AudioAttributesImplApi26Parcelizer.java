package androidx.media;

import android.media.AudioAttributes;
import defpackage.g1f;

/* loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(g1f g1fVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) g1fVar.g(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = g1fVar.f(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, g1f g1fVar) {
        g1fVar.getClass();
        g1fVar.k(audioAttributesImplApi26.a, 1);
        g1fVar.j(audioAttributesImplApi26.b, 2);
    }
}

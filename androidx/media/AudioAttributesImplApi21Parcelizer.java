package androidx.media;

import android.media.AudioAttributes;
import defpackage.g1f;

/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(g1f g1fVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) g1fVar.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = g1fVar.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, g1f g1fVar) {
        g1fVar.getClass();
        g1fVar.k(audioAttributesImplApi21.a, 1);
        g1fVar.j(audioAttributesImplApi21.b, 2);
    }
}

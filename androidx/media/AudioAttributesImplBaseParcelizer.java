package androidx.media;

import defpackage.g1f;

/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(g1f g1fVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = g1fVar.f(audioAttributesImplBase.a, 1);
        audioAttributesImplBase.b = g1fVar.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = g1fVar.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = g1fVar.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, g1f g1fVar) {
        g1fVar.getClass();
        g1fVar.j(audioAttributesImplBase.a, 1);
        g1fVar.j(audioAttributesImplBase.b, 2);
        g1fVar.j(audioAttributesImplBase.c, 3);
        g1fVar.j(audioAttributesImplBase.d, 4);
    }
}

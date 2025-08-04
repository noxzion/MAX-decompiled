package androidx.media;

import defpackage.g1f;
import defpackage.i1f;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(g1f g1fVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        i1f i1fVarH = audioAttributesCompat.a;
        if (g1fVar.e(1)) {
            i1fVarH = g1fVar.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) i1fVarH;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, g1f g1fVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        g1fVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        g1fVar.i(1);
        g1fVar.l(audioAttributesImpl);
    }
}

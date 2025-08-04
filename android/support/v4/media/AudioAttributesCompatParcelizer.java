package android.support.v4.media;

import androidx.media.AudioAttributesCompat;
import defpackage.g1f;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public final class AudioAttributesCompatParcelizer extends androidx.media.AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(g1f g1fVar) {
        return androidx.media.AudioAttributesCompatParcelizer.read(g1fVar);
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, g1f g1fVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        androidx.media.AudioAttributesCompatParcelizer.write(audioAttributesCompat, g1fVar);
    }
}

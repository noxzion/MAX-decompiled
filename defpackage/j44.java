package defpackage;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;

/* loaded from: classes.dex */
public abstract class j44 {
    public static a50 a(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z) {
        if (!AudioManager.isOffloadedPlaybackSupported(audioFormat, audioAttributes)) {
            return a50.d;
        }
        z40 z40Var = new z40();
        z40Var.a = true;
        z40Var.c = z;
        return z40Var.a();
    }
}

package defpackage;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;

/* loaded from: classes.dex */
public abstract class k44 {
    public static a50 a(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z) {
        int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormat, audioAttributes);
        if (playbackOffloadSupport == 0) {
            return a50.d;
        }
        z40 z40Var = new z40();
        boolean z2 = oze.a > 32 && playbackOffloadSupport == 2;
        z40Var.a = true;
        z40Var.b = z2;
        z40Var.c = z;
        return z40Var.a();
    }
}

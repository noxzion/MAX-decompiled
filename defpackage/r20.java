package defpackage;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;

/* loaded from: classes.dex */
public abstract class r20 {
    public static int[] a() {
        ts6 ts6VarI = ws6.i();
        for (int i : v20.e) {
            if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(i).setSampleRate(48000).build(), new AudioAttributes.Builder().setUsage(1).setContentType(3).setFlags(0).build())) {
                ts6VarI.a(Integer.valueOf(i));
            }
        }
        ts6VarI.a(2);
        return xie.H(ts6VarI.j());
    }
}

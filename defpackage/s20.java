package defpackage;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;

/* loaded from: classes.dex */
public abstract class s20 {
    public static ws6 a(k20 k20Var) {
        ts6 ts6VarI = ws6.i();
        rue it = w20.e.keySet().iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            int iIntValue = num.intValue();
            if (oze.a >= oze.r(iIntValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(48000).build(), (AudioAttributes) k20Var.b().b)) {
                ts6VarI.a(num);
            }
        }
        ts6VarI.a(2);
        return ts6VarI.j();
    }

    public static int b(int i, int i2, k20 k20Var) {
        for (int i3 = 10; i3 > 0; i3--) {
            int iT = oze.t(i3);
            if (iT != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i).setSampleRate(i2).setChannelMask(iT).build(), (AudioAttributes) k20Var.b().b)) {
                return i3;
            }
        }
        return 0;
    }
}

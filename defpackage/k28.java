package defpackage;

import android.media.AudioDeviceInfo;
import android.media.AudioTrack;

/* loaded from: classes.dex */
public abstract class k28 {
    public static void a(a60 a60Var, Object obj) {
        i30 i30Var;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
        c54 c54Var = (c54) a60Var;
        if (audioDeviceInfo == null) {
            i30Var = null;
        } else {
            c54Var.getClass();
            i30Var = new i30(audioDeviceInfo);
        }
        c54Var.c0 = i30Var;
        a30 a30Var = c54Var.y;
        if (a30Var != null) {
            a30Var.h(audioDeviceInfo);
        }
        AudioTrack audioTrack = c54Var.w;
        if (audioTrack != null) {
            m44.a(audioTrack, c54Var.c0);
        }
    }
}

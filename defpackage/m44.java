package defpackage;

import android.media.AudioTrack;

/* loaded from: classes.dex */
public abstract class m44 {
    public static void a(AudioTrack audioTrack, i30 i30Var) {
        audioTrack.setPreferredDevice(i30Var == null ? null : i30Var.a);
    }
}

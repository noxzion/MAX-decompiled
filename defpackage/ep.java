package defpackage;

import android.content.Context;
import android.media.AudioManager;
import org.webrtc.MediaStreamTrack;

/* loaded from: classes2.dex */
public final /* synthetic */ class ep implements r3e, c4e {
    public final /* synthetic */ Context a;

    @Override // defpackage.c4e
    public d4e c(lga lgaVar) {
        ope opeVar = (ope) lgaVar.X;
        if (opeVar == null) {
            throw new IllegalArgumentException("Must set a callback to create the configuration.".toString());
        }
        String str = (String) lgaVar.o;
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.".toString());
        }
        return new wz5(this.a, str, opeVar, true, true);
    }

    @Override // defpackage.r3e
    public Object get() {
        return (AudioManager) this.a.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
    }
}

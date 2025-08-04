package defpackage;

import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaControllerCompat;

/* loaded from: classes.dex */
public final class db8 extends MediaControllerCompat.Callback {
    public final /* synthetic */ jb8 a;

    public db8(jb8 jb8Var) {
        this.a = jb8Var;
    }

    @Override // android.support.v4.media.session.MediaControllerCompat.Callback
    public final void onMetadataChanged(MediaMetadataCompat mediaMetadataCompat) {
        MediaDescriptionCompat description = mediaMetadataCompat == null ? null : mediaMetadataCompat.getDescription();
        jb8 jb8Var = this.a;
        jb8Var.a1 = description;
        jb8Var.h();
        jb8Var.l();
    }

    @Override // android.support.v4.media.session.MediaControllerCompat.Callback
    public final void onSessionDestroyed() {
        jb8 jb8Var = this.a;
        MediaControllerCompat mediaControllerCompat = jb8Var.Y0;
        if (mediaControllerCompat != null) {
            mediaControllerCompat.unregisterCallback(jb8Var.Z0);
            jb8Var.Y0 = null;
        }
    }
}

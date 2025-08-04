package defpackage;

import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Parcel;
import java.lang.ref.WeakReference;
import java.util.List;

/* loaded from: classes.dex */
public final class s38 extends MediaController.Callback {
    public final WeakReference a;

    public s38(s48 s48Var) {
        this.a = new WeakReference(s48Var);
    }

    @Override // android.media.session.MediaController.Callback
    public final void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
        s48 s48Var = (s48) this.a.get();
        if (s48Var == null || playbackInfo == null) {
            return;
        }
        s48Var.a(new w38(playbackInfo.getPlaybackType(), new m20(new l20(playbackInfo.getAudioAttributes())), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume()));
    }

    @Override // android.media.session.MediaController.Callback
    public final void onExtrasChanged(Bundle bundle) {
        vc8.a(bundle);
        s48 s48Var = (s48) this.a.get();
        if (s48Var != null) {
            s48Var.c(bundle);
        }
    }

    @Override // android.media.session.MediaController.Callback
    public final void onMetadataChanged(MediaMetadata mediaMetadata) {
        a88 a88VarCreateFromParcel;
        s48 s48Var = (s48) this.a.get();
        if (s48Var != null) {
            yr yrVar = a88.c;
            if (mediaMetadata != null) {
                Parcel parcelObtain = Parcel.obtain();
                mediaMetadata.writeToParcel(parcelObtain, 0);
                parcelObtain.setDataPosition(0);
                a88VarCreateFromParcel = a88.CREATOR.createFromParcel(parcelObtain);
                parcelObtain.recycle();
                a88VarCreateFromParcel.b = mediaMetadata;
            } else {
                a88VarCreateFromParcel = null;
            }
            s48Var.d(a88VarCreateFromParcel);
        }
    }

    @Override // android.media.session.MediaController.Callback
    public final void onPlaybackStateChanged(PlaybackState playbackState) {
        s48 s48Var = (s48) this.a.get();
        if (s48Var == null || s48Var.c != null) {
            return;
        }
        s48Var.e(cya.a(playbackState));
    }

    @Override // android.media.session.MediaController.Callback
    public final void onQueueChanged(List list) {
        s48 s48Var = (s48) this.a.get();
        if (s48Var != null) {
            s48Var.f(sc8.a(list));
        }
    }

    @Override // android.media.session.MediaController.Callback
    public final void onQueueTitleChanged(CharSequence charSequence) {
        s48 s48Var = (s48) this.a.get();
        if (s48Var != null) {
            s48Var.g(charSequence);
        }
    }

    @Override // android.media.session.MediaController.Callback
    public final void onSessionDestroyed() {
        s48 s48Var = (s48) this.a.get();
        if (s48Var != null) {
            s48Var.e.b.release();
        }
    }

    @Override // android.media.session.MediaController.Callback
    public final void onSessionEvent(String str, Bundle bundle) {
        vc8.a(bundle);
        s48 s48Var = (s48) this.a.get();
        if (s48Var != null) {
            s48Var.h(str, bundle);
        }
    }
}

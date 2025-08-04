package defpackage;

import android.content.Context;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* loaded from: classes.dex */
public final class y20 extends AudioDeviceCallback {
    public final /* synthetic */ a30 a;

    public y20(a30 a30Var) {
        this.a = a30Var;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        a30 a30Var = this.a;
        a30Var.g(w20.b((Context) a30Var.b, (k20) a30Var.y0, (i30) a30Var.x0));
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        a30 a30Var = this.a;
        if (oze.m(audioDeviceInfoArr, (i30) a30Var.x0)) {
            a30Var.x0 = null;
        }
        a30Var.g(w20.b((Context) a30Var.b, (k20) a30Var.y0, (i30) a30Var.x0));
    }
}

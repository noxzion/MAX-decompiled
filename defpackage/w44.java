package defpackage;

import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;

/* loaded from: classes.dex */
public final class w44 {
    public final AudioTrack a;
    public final a30 b;
    public v44 c = new AudioRouting.OnRoutingChangedListener() { // from class: v44
        @Override // android.media.AudioRouting.OnRoutingChangedListener
        public final void onRoutingChanged(AudioRouting audioRouting) {
            this.a.b(audioRouting);
        }
    };

    /* JADX WARN: Type inference failed for: r3v1, types: [v44] */
    public w44(AudioTrack audioTrack, a30 a30Var) {
        this.a = audioTrack;
        this.b = a30Var;
        audioTrack.addOnRoutingChangedListener(this.c, new Handler(Looper.myLooper()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(AudioRouting audioRouting) {
        if (this.c == null || audioRouting.getRoutedDevice() == null) {
            return;
        }
        this.b.h(audioRouting.getRoutedDevice());
    }

    public void c() {
        v44 v44Var = this.c;
        v44Var.getClass();
        this.a.removeOnRoutingChangedListener(v44Var);
        this.c = null;
    }
}

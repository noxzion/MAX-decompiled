package defpackage;

import ru.ok.android.externcalls.sdk.connection.MediaConnectionListener;

/* loaded from: classes.dex */
public final class j41 implements qk1 {
    public final /* synthetic */ d5b a;

    public j41(d5b d5bVar) {
        this.a = d5bVar;
    }

    @Override // defpackage.qk1, ru.ok.android.externcalls.sdk.connection.MediaConnectionListener
    public final void onMediaConnected(MediaConnectionListener.ConnectedInfo connectedInfo) {
        if (connectedInfo.isFirstConnection()) {
            return;
        }
        ((a5b) this.a).n(p31.c);
    }

    @Override // defpackage.qk1, ru.ok.android.externcalls.sdk.connection.MediaConnectionListener
    public final void onMediaDisconnected(MediaConnectionListener.DisconnectedInfo disconnectedInfo) {
        ((a5b) this.a).n(q31.c);
    }
}

package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* loaded from: classes2.dex */
public final class fwa extends BroadcastReceiver {
    public final Context a;
    public final jwa b;
    public final IntentFilter c;
    public boolean d;

    public fwa(Context context, jwa jwaVar) {
        this.a = context;
        this.b = jwaVar;
        IntentFilter intentFilter = new IntentFilter();
        this.c = intentFilter;
        intentFilter.addAction("ru.ok.video.ACTION_VIDEO_PLAY");
        intentFilter.addAction("ru.ok.video.ACTION_VIDEO_PAUSE");
        intentFilter.addAction("ru.ok.video.ACTION_VIDEO_STOP");
        this.d = false;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        jwa jwaVar;
        String action = intent.getAction();
        if (action == null || !this.c.hasAction(action)) {
            return;
        }
        jwaVar = this.b;
        switch (action) {
            case "ru.ok.video.ACTION_VIDEO_PLAY":
                jwaVar.b(1);
                break;
            case "ru.ok.video.ACTION_VIDEO_STOP":
                jwaVar.b(3);
                break;
            case "ru.ok.video.ACTION_VIDEO_PAUSE":
                jwaVar.b(2);
                break;
        }
    }
}

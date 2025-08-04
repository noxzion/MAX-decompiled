package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class yme extends BroadcastReceiver {
    public zme a;

    @Override // android.content.BroadcastReceiver
    public final synchronized void onReceive(Context context, Intent intent) {
        zme zmeVar = this.a;
        if (zmeVar == null) {
            return;
        }
        if (zmeVar.c()) {
            zme zmeVar2 = this.a;
            ((xme) zmeVar2.Y).f.schedule(zmeVar2, 0L, TimeUnit.SECONDS);
            context.unregisterReceiver(this);
            this.a = null;
        }
    }
}

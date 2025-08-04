package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.a24;
import defpackage.itf;
import defpackage.rf0;
import defpackage.ue3;

/* loaded from: classes.dex */
public class ConstraintProxyUpdateReceiver extends BroadcastReceiver {
    public static final String a = a24.e0("ConstrntProxyUpdtRecvr");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent != null ? intent.getAction() : null;
        if ("androidx.work.impl.background.systemalarm.UpdateProxies".equals(action)) {
            itf.d(context).d.c(new ue3(intent, context, goAsync(), 0));
        } else {
            a24.B().t(a, rf0.h("Ignoring unknown action ", action));
        }
    }
}

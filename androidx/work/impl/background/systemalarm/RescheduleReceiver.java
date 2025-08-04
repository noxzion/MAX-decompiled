package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.a24;
import defpackage.itf;

/* loaded from: classes.dex */
public class RescheduleReceiver extends BroadcastReceiver {
    public static final String a = a24.e0("RescheduleReceiver");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        a24.B().t(a, "Received intent " + intent);
        try {
            itf itfVarD = itf.d(context);
            BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
            itfVarD.getClass();
            synchronized (itf.m) {
                try {
                    BroadcastReceiver.PendingResult pendingResult = itfVarD.i;
                    if (pendingResult != null) {
                        pendingResult.finish();
                    }
                    itfVarD.i = pendingResultGoAsync;
                    if (itfVarD.h) {
                        pendingResultGoAsync.finish();
                        itfVarD.i = null;
                    }
                } finally {
                }
            }
        } catch (IllegalStateException e) {
            a24.B().y(a, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e);
        }
    }
}

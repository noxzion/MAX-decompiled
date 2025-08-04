package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;
import defpackage.a24;
import defpackage.bfa;
import defpackage.cfa;
import defpackage.itf;

/* loaded from: classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {
    public static final String a = a24.e0("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        a24 a24VarB = a24.B();
        String str = a;
        a24VarB.t(str, "Requesting diagnostics");
        try {
            itf.d(context).a((cfa) new bfa(DiagnosticsWorker.class).build());
        } catch (IllegalStateException e) {
            a24.B().y(str, "WorkManager is not initialized", e);
        }
    }
}

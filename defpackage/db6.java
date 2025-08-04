package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.common.api.Status;

/* loaded from: classes2.dex */
public final class db6 extends BroadcastReceiver {
    public final /* synthetic */ eb6 a;

    public db6(eb6 eb6Var) {
        this.a = eb6Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("com.google.android.gms.auth.api.phone.SMS_RETRIEVED".equals(intent.getAction())) {
            Bundle extras = intent.getExtras();
            Status status = extras != null ? (Status) extras.getParcelable("com.google.android.gms.auth.api.phone.EXTRA_STATUS") : null;
            eb6 eb6Var = this.a;
            if (status != null && status.a == 0) {
                xs7.E(eb6Var.d, null, null, new cb6(eb6Var, extras, null), 3);
                return;
            }
            udd.u(eb6Var.e, new uu3("onMessageReceived: error; status = " + status + ", " + (extras != null ? extras.keySet() : null)), null, new Object[0]);
        }
    }
}

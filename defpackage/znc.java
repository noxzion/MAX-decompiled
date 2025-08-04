package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class znc extends BroadcastReceiver {
    public final HashSet a = new HashSet();

    public znc(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        context.registerReceiver(this, intentFilter);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                kdf kdfVar = (kdf) it.next();
                kdfVar.getClass();
                udd.q("kdf", "onScreenOff");
                if (kdfVar.l) {
                    kdfVar.l = false;
                    if (kdfVar.k) {
                        kdfVar.a();
                    }
                }
            }
            return;
        }
        if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
            Iterator it2 = this.a.iterator();
            while (it2.hasNext()) {
                kdf kdfVar2 = (kdf) it2.next();
                fn6 fn6Var = udd.e;
                if (fn6Var != null) {
                    kdfVar2.getClass();
                    if (fn6Var.c()) {
                        fn6Var.d(tn7.X, "kdf", "onScreenOn, isAppVisible=" + kdfVar2.k + ", isScreenOn=" + kdfVar2.l, null);
                    }
                }
                if (!kdfVar2.l) {
                    kdfVar2.l = true;
                    if (kdfVar2.k) {
                        kdfVar2.b();
                    }
                }
            }
        }
    }
}

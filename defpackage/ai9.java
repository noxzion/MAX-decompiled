package defpackage;

import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;

/* loaded from: classes.dex */
public final class ai9 extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {
    public final di9 a;

    public ai9(di9 di9Var) {
        this.a = di9Var;
    }

    public final void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
        int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
        boolean z = overrideNetworkType == 3 || overrideNetworkType == 4 || overrideNetworkType == 5;
        di9.g(z ? 10 : 5, this.a);
    }
}

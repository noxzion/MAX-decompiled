package defpackage;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;

/* loaded from: classes.dex */
public abstract class wh9 {
    public static final String a = a24.e0("NetworkStateTracker");

    public static final uh9 a(ConnectivityManager connectivityManager) {
        NetworkCapabilities networkCapabilitiesA;
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        boolean z = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        try {
            networkCapabilitiesA = jh9.a(connectivityManager, kh9.a(connectivityManager));
        } catch (SecurityException e) {
            a24.B().y(a, "Unable to validate active network", e);
        }
        boolean zB = networkCapabilitiesA != null ? jh9.b(networkCapabilitiesA, 16) : false;
        return new uh9(z, zB, connectivityManager.isActiveNetworkMetered(), (activeNetworkInfo == null || activeNetworkInfo.isRoaming()) ? false : true);
    }
}

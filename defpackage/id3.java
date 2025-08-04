package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

/* loaded from: classes2.dex */
public final class id3 extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ id3(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        switch (this.a) {
            case 0:
                jd3 jd3Var = (jd3) this.b;
                udd.q(jd3Var.l, "onAvailable");
                jd3Var.n(hd3.a((hd3) jd3Var.k.get(), true, true, 28));
                break;
            default:
                super.onAvailable(network);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        switch (this.a) {
            case 0:
                jd3 jd3Var = (jd3) this.b;
                jd3Var.getClass();
                jd3Var.h = jd3.j(networkCapabilities);
                jd3 jd3Var2 = (jd3) this.b;
                String str = jd3Var2.l;
                fn6 fn6Var = udd.e;
                if (fn6Var != null && fn6Var.c()) {
                    fn6Var.d(tn7.X, str, "onCapabilitiesChanged, current connection is " + jd3Var2.h + ", capabilities=" + networkCapabilities, null);
                }
                ((jd3) this.b).o(network, networkCapabilities);
                break;
            default:
                a24.B().t(wh9.a, "Network capabilities changed: " + networkCapabilities);
                vh9 vh9Var = (vh9) this.b;
                vh9Var.q(wh9.a(vh9Var.Y));
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        switch (this.a) {
            case 0:
                String str = ((jd3) this.b).l;
                fn6 fn6Var = udd.e;
                if (fn6Var != null && fn6Var.c()) {
                    fn6Var.d(tn7.X, str, "onLost", null);
                }
                jd3 jd3Var = (jd3) this.b;
                jd3Var.n(hd3.a((hd3) jd3Var.k.get(), false, false, 30));
                break;
            default:
                a24.B().t(wh9.a, "Network connection lost");
                vh9 vh9Var = (vh9) this.b;
                vh9Var.q(wh9.a(vh9Var.Y));
                break;
        }
    }
}

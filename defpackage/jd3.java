package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class jd3 implements ed3 {
    public final Context a;
    public final Executor b;
    public final nfc c;
    public final t97 d;
    public final AtomicReference e;
    public final r7e f;
    public final r7e g;
    public volatile wd3 h;
    public final CopyOnWriteArraySet i;
    public final id3 j;
    public final AtomicReference k;
    public final String l;

    public jd3(Context context, Executor executor, nfc nfcVar, r7e r7eVar) {
        this.a = context;
        this.b = executor;
        this.c = nfcVar;
        this.d = r7eVar;
        AtomicReference atomicReference = new AtomicReference(Boolean.FALSE);
        this.e = atomicReference;
        final int i = 0;
        this.f = new r7e(new s16(this) { // from class: gd3
            public final /* synthetic */ jd3 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return (ConnectivityManager) this.b.a.getSystemService("connectivity");
                    default:
                        return (TelephonyManager) this.b.a.getSystemService("phone");
                }
            }
        });
        final int i2 = 1;
        this.g = new r7e(new s16(this) { // from class: gd3
            public final /* synthetic */ jd3 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return (ConnectivityManager) this.b.a.getSystemService("connectivity");
                    default:
                        return (TelephonyManager) this.b.a.getSystemService("phone");
                }
            }
        });
        this.h = wd3.b;
        this.i = new CopyOnWriteArraySet();
        this.j = new id3(0, this);
        this.k = new AtomicReference(hd3.f);
        this.l = jd3.class.getName();
        atomicReference.set(Boolean.valueOf(m(false)));
        an anVar = new an(5, this);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.RESTRICT_BACKGROUND_CHANGED");
        d8.z(context, anVar, intentFilter, null, 4);
    }

    public static wd3 j(NetworkCapabilities networkCapabilities) {
        if (networkCapabilities == null) {
            return wd3.b;
        }
        if (networkCapabilities.hasTransport(1)) {
            return wd3.c;
        }
        if (!networkCapabilities.hasTransport(0)) {
            return wd3.b;
        }
        int linkDownstreamBandwidthKbps = networkCapabilities.getLinkDownstreamBandwidthKbps();
        return linkDownstreamBandwidthKbps <= 150 ? wd3.o : linkDownstreamBandwidthKbps <= 23000 ? wd3.X : wd3.Y;
    }

    @Override // defpackage.ed3
    public final boolean a() {
        return k().getRestrictBackgroundStatus() != 3;
    }

    @Override // defpackage.ed3
    public final wd3 b() {
        wd3 wd3Var = this.h;
        wd3 wd3VarJ = wd3.b;
        if (wd3Var != wd3VarJ) {
            return this.h;
        }
        Network activeNetwork = k().getActiveNetwork();
        if (activeNetwork != null) {
            try {
                wd3VarJ = j(k().getNetworkCapabilities(activeNetwork));
            } catch (SecurityException e) {
                l("failed getNetworkCapabilities", e);
                wd3VarJ = wd3.b;
            }
        }
        this.h = wd3VarJ;
        return wd3VarJ;
    }

    @Override // defpackage.ed3
    public final void c(dd3 dd3Var) {
        if (dd3Var != null) {
            this.i.add(dd3Var);
        }
    }

    @Override // defpackage.ed3
    public final boolean d() {
        hd3 hd3Var = (hd3) this.k.get();
        if (hd3Var != null && ((Boolean) this.e.get()).booleanValue()) {
            return hd3Var.e;
        }
        NetworkCapabilities networkCapabilitiesI = i(h());
        if (networkCapabilitiesI != null) {
            return networkCapabilitiesI.hasTransport(4);
        }
        return false;
    }

    @Override // defpackage.ed3
    public final void e(dd3 dd3Var) {
        if (dd3Var != null) {
            this.i.remove(dd3Var);
        }
    }

    @Override // defpackage.ed3
    public final boolean f() {
        boolean z = false;
        if (((Boolean) this.e.get()).booleanValue()) {
            hd3 hd3Var = (hd3) this.k.get();
            if (hd3Var.a) {
                return hd3Var.b;
            }
            return false;
        }
        RuntimeException runtimeException = new RuntimeException() { // from class: one.me.net.connection.impl.internal.ConnectionInfoNougatImpl$RegisterDefaultNetworkCallbackException
        };
        udd.S(this.l, "default network callback is not registered yet", runtimeException);
        ((r4a) ((g15) ((ma7) this.d.getValue()).a.c(g15.class))).c(runtimeException, true);
        NetworkInfo activeNetworkInfo = k().getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting()) {
            z = true;
        }
        String str = this.l;
        fn6 fn6Var = udd.e;
        if (fn6Var == null || !fn6Var.c()) {
            return z;
        }
        fn6Var.d(tn7.X, str, us8.k("fallbackOnDeprecatedCheckOfConnection: isConnected = ", z), null);
        return z;
    }

    @Override // defpackage.ed3
    public final boolean g() {
        return ((TelephonyManager) this.g.getValue()).isNetworkRoaming();
    }

    public final Network h() {
        String str = this.l;
        try {
            Network activeNetwork = k().getActiveNetwork();
            if (activeNetwork != null) {
                return activeNetwork;
            }
            udd.T(str, "Unable to get active network (background/blocked?)", new Object[0]);
            return null;
        } catch (Throwable th) {
            udd.s(str, "Failed to get active network", th);
            return null;
        }
    }

    public final NetworkCapabilities i(Network network) {
        String str = this.l;
        try {
            NetworkCapabilities networkCapabilities = k().getNetworkCapabilities(network);
            if (networkCapabilities != null) {
                return networkCapabilities;
            }
            udd.T(str, "Unable to get active network capabilities (background/blocked?)", new Object[0]);
            return null;
        } catch (Throwable th) {
            udd.s(str, "Failed to get active network capabilities", th);
            return null;
        }
    }

    @Override // defpackage.ed3
    public final void invalidate() {
        String str = this.l;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "invalidate", null);
        }
        this.e.set(Boolean.valueOf(m(true)));
        if (((Boolean) this.e.get()).booleanValue()) {
            return;
        }
        o(null, null);
    }

    public final ConnectivityManager k() {
        return (ConnectivityManager) this.f.getValue();
    }

    public final void l(String str, Throwable th) {
        udd.s(this.l, str, th);
        nfc nfcVar = this.c;
        nfcVar.getClass();
        udd.s("ConnectionInfo", str, th);
        ((b9e) ((w4) nfcVar.b).c(b9e.class)).c().a(null, th);
    }

    public final boolean m(boolean z) {
        String str = this.l;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "registerNetworkCallback", null);
        }
        if (z) {
            try {
                k().unregisterNetworkCallback(this.j);
            } catch (Throwable th) {
                udd.s(this.l, "registerNetworkCallback, unable to unregister default network callback", th);
            }
        }
        try {
            k().registerDefaultNetworkCallback(this.j);
            String str2 = this.l;
            fn6 fn6Var2 = udd.e;
            if (fn6Var2 != null && fn6Var2.c()) {
                fn6Var2.d(tn7.Y, str2, "registerNetworkCallback, default network callback successfully registered", null);
            }
            return true;
        } catch (Throwable th2) {
            l("Unable to register default network callback", th2);
            return false;
        }
    }

    public final void n(hd3 hd3Var) {
        if (hhd.f((hd3) this.k.get(), hd3Var)) {
            udd.q(this.l, "inet equals!");
            return;
        }
        this.k.set(hd3Var);
        hd3 hd3Var2 = (hd3) this.k.get();
        if (!hd3Var2.a ? false : hd3Var2.b) {
            String str = this.l;
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.Y, str, "updateInet, " + hd3Var + " has working connection", null);
            }
        } else {
            udd.T(this.l, "updateInet, " + hd3Var + " has no working connection", new Object[0]);
        }
        this.b.execute(new ds1(15, this));
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0105 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x003f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0023 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(android.net.Network r18, android.net.NetworkCapabilities r19) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jd3.o(android.net.Network, android.net.NetworkCapabilities):void");
    }
}

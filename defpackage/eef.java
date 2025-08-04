package defpackage;

import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import org.apache.http.cookie.ClientCookie;
import ru.ok.android.externcalls.analytics.internal.upload.AbstractUploader;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;
import ru.ok.android.externcalls.sdk.n;
import ru.ok.android.externcalls.sdk.stat.signaling.SignalingStat;

/* loaded from: classes2.dex */
public final class eef {
    public final Runnable a;
    public lpf c;
    public final Handler d;
    public boolean f;
    public final ExecutorService g;
    public volatile String h;
    public long i;
    public final boolean k;
    public lv1 m;
    public final SignalingStat n;
    public final qw9 o;
    public final uy4 p;
    public final d4b q;
    public long r;
    public final Object b = new Object();
    public final Object e = new Object();
    public volatile long j = SystemClock.elapsedRealtime();
    public volatile long l = 0;

    public eef(long j, n nVar, SignalingStat signalingStat, ExecutorService executorService, xwb xwbVar, ywb ywbVar, qw9 qw9Var, boolean z, uy4 uy4Var) {
        Uri.Builder builderBuildUpon = Uri.parse(uy4Var.d).buildUpon();
        String str = uy4Var.c;
        if (str != null) {
            builderBuildUpon.appendQueryParameter("userId", str);
        }
        builderBuildUpon.appendQueryParameter(ApiProtocol.KEY_TOKEN, uy4Var.b).appendQueryParameter(ApiProtocol.PARAM_CONVERSATION_ID, uy4Var.a);
        if (uy4Var.h >= 6) {
            builderBuildUpon.appendQueryParameter("deviceIdx", String.valueOf(uy4Var.o));
        }
        Long l = uy4Var.f;
        if (l != null) {
            builderBuildUpon.appendQueryParameter(ApiProtocol.PARAM_PEER_ID, String.valueOf(l));
        }
        Locale locale = uy4Var.n;
        if (locale != null) {
            builderBuildUpon.appendQueryParameter("locale", locale.getLanguage());
        }
        this.h = c(builderBuildUpon, uy4Var);
        this.i = j;
        this.a = nVar;
        this.n = signalingStat;
        this.g = executorService;
        this.o = qw9Var;
        this.r = 20000L;
        this.k = z;
        this.p = uy4Var;
        this.q = new d4b(xwbVar, 5, ywbVar);
        this.d = new Handler(Looper.myLooper(), new fi4(7, this));
        a("init");
    }

    public static String c(Uri.Builder builder, uy4 uy4Var) {
        Uri.Builder builderAppendQueryParameter = builder.appendQueryParameter(ClientCookie.VERSION_ATTR, Integer.toString(uy4Var.h)).appendQueryParameter("capabilities", uy4Var.i).appendQueryParameter("device", Build.MANUFACTURER + "/" + Build.MODEL).appendQueryParameter("platform", AbstractUploader.SDK_TYPE_STRING).appendQueryParameter("clientType", uy4Var.g).appendQueryParameter("appVersion", uy4Var.e).appendQueryParameter("osVersion", String.valueOf(Build.VERSION.SDK_INT)).appendQueryParameter("ispAsOrg", uy4Var.k).appendQueryParameter("locCc", uy4Var.l).appendQueryParameter("locReg", uy4Var.m);
        Integer num = uy4Var.j;
        if (num != null) {
            builderAppendQueryParameter.appendQueryParameter("ispAsNo", String.valueOf(num));
        }
        return builderAppendQueryParameter.build().toString();
    }

    public static String e(String str, String str2, String str3) {
        Uri.Builder builderBuildUpon;
        Uri uri = Uri.parse(str);
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames.contains(str2)) {
            builderBuildUpon = uri.buildUpon().clearQuery();
            for (String str4 : queryParameterNames) {
                if (str2.equals(str4)) {
                    builderBuildUpon.appendQueryParameter(str4, str3);
                } else {
                    builderBuildUpon.appendQueryParameter(str4, uri.getQueryParameter(str4));
                }
            }
        } else {
            builderBuildUpon = uri.buildUpon();
            builderBuildUpon.appendQueryParameter(str2, str3);
        }
        return builderBuildUpon.build().toString();
    }

    public final void a(String str) {
        this.q.n("connect, ".concat(str));
        if (this.r > 0) {
            this.d.removeMessages(2);
        }
        synchronized (this.e) {
            try {
                if (this.f) {
                    this.q.n("cant connect because released");
                    return;
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j = this.j;
                if (j == 0 || jElapsedRealtime - j <= this.i) {
                    this.n.onConnect();
                    this.g.execute(new def(this, 0));
                } else {
                    this.n.onTimeout();
                    this.q.n("not connecting, lastPongTime = " + j + " time = " + jElapsedRealtime);
                    Runnable runnable = this.a;
                    if (runnable != null) {
                        runnable.run();
                    }
                    b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        this.q.n("transport.dispose");
        synchronized (this.e) {
            try {
                if (this.f) {
                    return;
                }
                this.f = true;
                this.d.removeCallbacksAndMessages(null);
                this.g.execute(new def(this, 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        this.q.n("handleDisconnected");
        if (this.r > 0) {
            this.d.removeMessages(2);
        }
        synchronized (this.b) {
            this.c = null;
        }
        synchronized (this.e) {
            try {
                if (!this.f) {
                    this.d.sendEmptyMessageDelayed(1, 2000L);
                }
            } finally {
            }
        }
        lv1 lv1Var = this.m;
        if (lv1Var != null) {
            synchronized (((mfd) lv1Var.b).f) {
                ((mfd) lv1Var.b).r = false;
            }
        }
    }

    public final void f(String str) {
        this.g.execute(new cef(this, str, 0));
    }
}

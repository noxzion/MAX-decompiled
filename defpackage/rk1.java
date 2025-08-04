package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.telephony.TelephonyManager;
import java.util.concurrent.TimeUnit;
import ru.ok.android.externcalls.analytics.CallAnalyticsSender;
import ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader;

/* loaded from: classes2.dex */
public final class rk1 {
    public final otf a;
    public final bae b;
    public final mk9 c;
    public final ea6 d;
    public final otf e;
    public final stf f;
    public final j8e g;
    public final ok1 h;
    public final ew i;
    public final x41 j;
    public volatile boolean k;
    public final tz0 l;
    public final u7 m;

    public rk1(Context context, otf otfVar, fje fjeVar, ConnectivityManager connectivityManager, TelephonyManager telephonyManager, xwb xwbVar, mw0 mw0Var, dt3 dt3Var) {
        this.a = otfVar;
        bae baeVar = new bae(1, mw0Var);
        this.b = baeVar;
        mk9 mk9Var = new mk9(8);
        this.c = mk9Var;
        ea6 ea6Var = new ea6(10, dt3Var);
        this.d = ea6Var;
        otf otfVar2 = new otf(connectivityManager, telephonyManager);
        this.e = otfVar2;
        this.f = new stf(otfVar, connectivityManager, telephonyManager, xwbVar);
        j8e j8eVar = new j8e();
        j8eVar.a = otfVar;
        j8eVar.b = connectivityManager;
        j8eVar.c = telephonyManager;
        j8eVar.o = new k2e();
        this.g = j8eVar;
        this.h = new ok1(otfVar, xwbVar, baeVar, mk9Var, ea6Var, otfVar2, fjeVar);
        ew ewVar = new ew();
        this.i = ewVar;
        CallAnalyticsSender callAnalyticsSender = (CallAnalyticsSender) otfVar.b;
        x41 x41Var = new x41(callAnalyticsSender, fjeVar);
        this.j = x41Var;
        this.l = new tz0(callAnalyticsSender, new ez2(context, xwbVar, fjeVar), fjeVar);
        this.m = new u7(x41Var, fjeVar);
        c97 c97Var = (c97) ewVar.c;
        if (c97Var != null) {
            bj4.a(c97Var);
        }
        ewVar.c = ms9.k(MultiFileUploader.UPLOAD_NEXT_INTERVAL, MultiFileUploader.UPLOAD_NEXT_INTERVAL, TimeUnit.MILLISECONDS, cnc.b()).p(new vbe(ewVar));
    }
}

package defpackage;

import android.os.Looper;
import com.google.android.gms.location.LocationRequest;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.http.HttpStatus;

/* loaded from: classes2.dex */
public final /* synthetic */ class lm7 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ wf6 b;

    public /* synthetic */ lm7(wf6 wf6Var, int i) {
        this.a = i;
        this.b = wf6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        wf6 wf6Var = this.b;
        wf6Var.getClass();
        switch (i) {
            case 0:
                udd.q("wf6", "stop");
                AtomicBoolean atomicBoolean = wf6Var.a;
                if (!atomicBoolean.get()) {
                    udd.q("wf6", "stop: not started, return");
                }
                atomicBoolean.set(false);
                ua6 ua6Var = wf6Var.b;
                HashMap map = ua6Var.b;
                ta6 ta6Var = (ta6) map.get(wf6Var);
                if (ta6Var != null) {
                    l0g l0gVar = ua6Var.a;
                    l0gVar.getClass();
                    String simpleName = ta6.class.getSimpleName();
                    a24.l(simpleName, "Listener type must not be empty");
                    l0gVar.b(new ih7(ta6Var, simpleName), 2418).j(mh4.X, mk9.Z);
                    map.remove(wf6Var);
                    break;
                }
                break;
            default:
                udd.q("wf6", "start");
                if (wf6Var.a.get()) {
                    udd.q("wf6", "start: already started, return");
                }
                if (!urd.j(wf6Var.d, urd.e)) {
                    udd.q("wf6", "start: no permissions");
                    wf6Var.c.U0();
                    break;
                } else {
                    ua6 ua6Var2 = wf6Var.b;
                    jm7 jm7VarA = wf6Var.a();
                    ua6Var2.getClass();
                    LocationRequest locationRequest = new LocationRequest();
                    int i2 = jm7VarA.b;
                    if (i2 != 0) {
                        int iT = hr1.t(i2);
                        int i3 = 105;
                        if (iT != 0) {
                            if (iT == 1) {
                                i3 = HttpStatus.SC_PROCESSING;
                            } else if (iT != 2) {
                                Locale locale = Locale.ENGLISH;
                                udd.s("ua6", "Unknown priority " + wn6.r(jm7VarA.b) + " set to PRIORITY_NO_POWER", null);
                            } else {
                                i3 = 100;
                            }
                        }
                        kjd.W(i3);
                        locationRequest.a = i3;
                    }
                    Long l = jm7VarA.c;
                    if (l != null) {
                        long jLongValue = l.longValue();
                        a24.h("intervalMillis must be greater than or equal to 0", jLongValue >= 0);
                        long j = locationRequest.c;
                        long j2 = locationRequest.b;
                        if (j == j2 / 6) {
                            locationRequest.c = jLongValue / 6;
                        }
                        if (locationRequest.x0 == j2) {
                            locationRequest.x0 = jLongValue;
                        }
                        locationRequest.b = jLongValue;
                    }
                    Long l2 = jm7VarA.d;
                    if (l2 != null) {
                        long jLongValue2 = l2.longValue();
                        a24.i(jLongValue2 >= 0, "illegal fastest interval: %d", l2);
                        locationRequest.c = jLongValue2;
                    }
                    ta6 ta6Var2 = new ta6(wf6Var);
                    l0g l0gVar2 = ua6Var2.a;
                    l0gVar2.getClass();
                    Looper looperMyLooper = Looper.myLooper();
                    a24.p(looperMyLooper, "invalid null looper");
                    lt4 lt4Var = new lt4(looperMyLooper, ta6Var2, ta6.class.getSimpleName());
                    ud udVar = new ud(l0gVar2, lt4Var);
                    j1c j1cVar = new j1c(udVar, 15, locationRequest);
                    i6g i6gVar = new i6g();
                    i6gVar.a = j1cVar;
                    i6gVar.c = udVar;
                    i6gVar.o = lt4Var;
                    i6gVar.b = 2436;
                    ih7 ih7Var = (ih7) lt4Var.c;
                    a24.p(ih7Var, "Key must not be null");
                    lt4 lt4Var2 = (lt4) i6gVar.o;
                    int i4 = i6gVar.b;
                    v4b v4bVar = new v4b(i6gVar, lt4Var2, i4);
                    rbf rbfVar = new rbf(i6gVar, ih7Var);
                    a24.p((ih7) lt4Var2.c, "Listener has already been released.");
                    qa6 qa6Var = l0gVar2.y0;
                    qa6Var.getClass();
                    vde vdeVar = new vde();
                    qa6Var.e(vdeVar, i4, l0gVar2);
                    ozf ozfVar = new ozf(new c0g(new pzf(v4bVar, rbfVar), vdeVar), qa6Var.x0.get(), l0gVar2);
                    z59 z59Var = qa6Var.B0;
                    z59Var.sendMessage(z59Var.obtainMessage(8, ozfVar));
                    ua6Var2.b.put(wf6Var, ta6Var2);
                    wf6Var.a.set(true);
                    break;
                }
        }
    }
}

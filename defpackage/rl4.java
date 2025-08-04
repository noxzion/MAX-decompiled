package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.os.IBinder;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public abstract class rl4 extends Service {
    public static final HashMap x0 = new HashMap();
    public int X;
    public boolean Y;
    public boolean Z;
    public final String a = null;
    public final int b = 0;
    public final int c = 0;
    public ql4 o;
    public boolean w0;

    public static void a(rl4 rl4Var, List list) {
        rl4Var.getClass();
    }

    public static boolean b(int i) {
        return i == 2 || i == 5 || i == 7;
    }

    public final void c() {
        this.o.getClass();
        if (!r0.b.k) {
            if (oze.a >= 28 || !this.Z) {
                this.w0 |= stopSelfResult(this.X);
            } else {
                stopSelf();
                this.w0 = true;
            }
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        throw new UnsupportedOperationException();
    }

    @Override // android.app.Service
    public final void onCreate() {
        String str = this.a;
        if (str != null && oze.a >= 26) {
            NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
            notificationManager.getClass();
            NotificationChannel notificationChannel = new NotificationChannel(str, getString(this.b), 2);
            int i = this.c;
            if (i != 0) {
                notificationChannel.setDescription(getString(i));
            }
            notificationManager.createNotificationChannel(notificationChannel);
        }
        Class<?> cls = getClass();
        HashMap map = x0;
        ql4 ql4Var = (ql4) map.get(cls);
        if (ql4Var == null) {
            int i2 = oze.a;
            ml4 ml4Var = (ml4) l38.a.getAccessor().c(ml4.class);
            ml4Var.c(false);
            ql4 ql4Var2 = new ql4(getApplicationContext(), ml4Var, false, cls);
            map.put(cls, ql4Var2);
            ql4Var = ql4Var2;
        }
        this.o = ql4Var;
        oyb.k(ql4Var.e == null);
        ql4Var.e = this;
        if (ql4Var.b.h) {
            oze.p(null).postAtFrontOfQueue(new ii4(ql4Var, 2, this));
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        ql4 ql4Var = this.o;
        ql4Var.getClass();
        oyb.k(ql4Var.e == this);
        ql4Var.e = null;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        String action;
        String stringExtra;
        ml4 ml4Var;
        this.X = i2;
        this.Z = false;
        if (intent != null) {
            action = intent.getAction();
            stringExtra = intent.getStringExtra("content_id");
            this.Y |= intent.getBooleanExtra("foreground", false) || "androidx.media3.exoplayer.downloadService.action.RESTART".equals(action);
        } else {
            action = null;
            stringExtra = null;
        }
        if (action == null) {
            action = "androidx.media3.exoplayer.downloadService.action.INIT";
        }
        ql4 ql4Var = this.o;
        ql4Var.getClass();
        ml4Var = ql4Var.b;
        switch (action) {
            case "androidx.media3.exoplayer.downloadService.action.SET_STOP_REASON":
                intent.getClass();
                if (!intent.hasExtra("stop_reason")) {
                    ez3.A("Ignored SET_STOP_REASON: Missing stop_reason extra");
                    break;
                } else {
                    int intExtra = intent.getIntExtra("stop_reason", 0);
                    ml4Var.f++;
                    ml4Var.c.obtainMessage(4, intExtra, 0, stringExtra).sendToTarget();
                    break;
                }
            case "androidx.media3.exoplayer.downloadService.action.REMOVE_DOWNLOAD":
                if (stringExtra != null) {
                    ml4Var.f++;
                    ml4Var.c.obtainMessage(8, stringExtra).sendToTarget();
                    break;
                } else {
                    ez3.A("Ignored REMOVE_DOWNLOAD: Missing content_id extra");
                    break;
                }
            case "androidx.media3.exoplayer.downloadService.action.RESTART":
            case "androidx.media3.exoplayer.downloadService.action.INIT":
                break;
            case "androidx.media3.exoplayer.downloadService.action.RESUME_DOWNLOADS":
                ml4Var.c(false);
                break;
            case "androidx.media3.exoplayer.downloadService.action.REMOVE_ALL_DOWNLOADS":
                ml4Var.f++;
                ml4Var.c.obtainMessage(9).sendToTarget();
                break;
            case "androidx.media3.exoplayer.downloadService.action.ADD_DOWNLOAD":
                intent.getClass();
                pl4 pl4Var = (pl4) intent.getParcelableExtra("download_request");
                if (pl4Var != null) {
                    int intExtra2 = intent.getIntExtra("stop_reason", 0);
                    ml4Var.f++;
                    ml4Var.c.obtainMessage(7, intExtra2, 0, pl4Var).sendToTarget();
                    break;
                } else {
                    ez3.A("Ignored ADD_DOWNLOAD: Missing download_request extra");
                    break;
                }
            case "androidx.media3.exoplayer.downloadService.action.SET_REQUIREMENTS":
                intent.getClass();
                yac yacVar = (yac) intent.getParcelableExtra("requirements");
                if (yacVar != null) {
                    if (!yacVar.equals((yac) ml4Var.m.d)) {
                        ga0 ga0Var = ml4Var.m;
                        an anVar = (an) ga0Var.f;
                        anVar.getClass();
                        Context context = (Context) ga0Var.a;
                        context.unregisterReceiver(anVar);
                        ga0Var.f = null;
                        if (oze.a >= 24 && ((abc) ga0Var.g) != null) {
                            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                            connectivityManager.getClass();
                            abc abcVar = (abc) ga0Var.g;
                            abcVar.getClass();
                            connectivityManager.unregisterNetworkCallback(abcVar);
                            ga0Var.g = null;
                        }
                        ga0 ga0Var2 = new ga0(ml4Var.a, ml4Var.d, yacVar);
                        ml4Var.m = ga0Var2;
                        ml4Var.b(ml4Var.m, ga0Var2.f());
                        break;
                    }
                } else {
                    ez3.A("Ignored SET_REQUIREMENTS: Missing requirements extra");
                    break;
                }
                break;
            case "androidx.media3.exoplayer.downloadService.action.PAUSE_DOWNLOADS":
                ml4Var.c(true);
                break;
            default:
                ez3.A("Ignored unrecognized action: ".concat(action));
                break;
        }
        int i3 = oze.a;
        this.w0 = false;
        if (ml4Var.g == 0 && ml4Var.f == 0) {
            c();
        }
        return 1;
    }

    @Override // android.app.Service
    public final void onTaskRemoved(Intent intent) {
        this.Z = true;
    }
}

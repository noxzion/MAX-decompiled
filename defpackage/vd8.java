package defpackage;

import android.app.Service;
import android.content.Intent;
import android.media.session.MediaSessionManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ExecutionException;
import one.me.android.media.service.OneMeMediaSessionService;

/* loaded from: classes.dex */
public abstract class vd8 extends Service {
    public ue X;
    public i94 Y;
    public og0 Z;
    public final Object a = new Object();
    public final Handler b = new Handler(Looper.getMainLooper());
    public final yr c = new yr(0);
    public ud8 o;

    public final void a(kc8 kc8Var) {
        kc8 kc8Var2;
        boolean z = true;
        oyb.c("session is already released", !kc8Var.a.i());
        synchronized (this.a) {
            kc8Var2 = (kc8) this.c.get(kc8Var.a.i);
            if (kc8Var2 != null && kc8Var2 != kc8Var) {
                z = false;
            }
            oyb.c("Session ID should be unique", z);
            this.c.put(kc8Var.a.i, kc8Var);
        }
        if (kc8Var2 == null) {
            oze.W(this.b, new px4(this, c(), kc8Var, 15));
        }
    }

    public final og0 b() {
        og0 og0Var;
        synchronized (this.a) {
            try {
                if (this.Z == null) {
                    this.Z = new og0(5, this);
                }
                og0Var = this.Z;
            } catch (Throwable th) {
                throw th;
            }
        }
        return og0Var;
    }

    public final ue c() {
        ue ueVar;
        synchronized (this.a) {
            try {
                if (this.X == null) {
                    if (this.Y == null) {
                        bq0 bq0Var = new bq0(getApplicationContext());
                        oyb.k(!bq0Var.c);
                        i94 i94Var = new i94(bq0Var);
                        bq0Var.c = true;
                        this.Y = i94Var;
                    }
                    this.X = new ue(this, this.Y, b());
                }
                ueVar = this.X;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ueVar;
    }

    public final boolean d(kc8 kc8Var) {
        boolean zContainsKey;
        synchronized (this.a) {
            zContainsKey = this.c.containsKey(kc8Var.a.i);
        }
        return zContainsKey;
    }

    public final void e(kc8 kc8Var, boolean z) {
        r38 r38VarB;
        r38 r38Var;
        ws6 ws6VarV0;
        ue ueVarC = c();
        if (!((vd8) ueVarC.c).d(kc8Var) || (r38VarB = ueVarC.b(kc8Var)) == null || r38VarB.x0().q() || r38VarB.getPlaybackState() == 1) {
            ueVarC.d(true);
            return;
        }
        int i = ueVarC.a + 1;
        ueVarC.a = i;
        ch7 ch7Var = (ch7) ((HashMap) ueVarC.i).get(kc8Var);
        if (ch7Var == null || !ch7Var.isDone()) {
            r38Var = null;
        } else {
            try {
                r38Var = (r38) swb.u(ch7Var);
            } catch (ExecutionException unused) {
            }
        }
        if (r38Var != null) {
            r38Var.K();
            q38 q38Var = r38Var.c;
            if (q38Var.isConnected()) {
                ws6VarV0 = q38Var.V0();
            } else {
                po5 po5Var = ws6.b;
                ws6VarV0 = e8c.X;
            }
        } else {
            po5 po5Var2 = ws6.b;
            ws6VarV0 = e8c.X;
        }
        oze.W(new Handler(kc8Var.c().z1()), new g88(0, ueVarC, kc8Var, ws6VarV0, new ph0(ueVarC, i, kc8Var, 9), z));
    }

    public final boolean f(kc8 kc8Var, boolean z) {
        try {
            e(kc8Var, c().i(kc8Var, z));
            return true;
        } catch (IllegalStateException e) {
            if (oze.a < 31 || !td8.a(e)) {
                throw e;
            }
            ez3.B("Failed to start foreground", e);
            this.b.post(new eq6(11, this));
            return false;
        }
    }

    public final void g(kc8 kc8Var) {
        synchronized (this.a) {
            oyb.c("session not found", this.c.containsKey(kc8Var.a.i));
            this.c.remove(kc8Var.a.i);
        }
        oze.W(this.b, new zo5(c(), 23, kc8Var));
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        String action;
        ud8 ud8Var;
        wd8 wd8Var;
        if (intent == null || (action = intent.getAction()) == null) {
            return null;
        }
        if (action.equals("androidx.media3.session.MediaSessionService")) {
            synchronized (this.a) {
                ud8Var = this.o;
                oyb.l(ud8Var);
            }
            return ud8Var;
        }
        if (!action.equals("android.media.browse.MediaBrowserService")) {
            return null;
        }
        if (TextUtils.isEmpty("android.media.session.MediaController")) {
            throw new IllegalArgumentException("packageName should be nonempty");
        }
        new MediaSessionManager.RemoteUserInfo("android.media.session.MediaController", -1, -1);
        Bundle bundle = Bundle.EMPTY;
        udd.q("OneMeMediaSessionService", "onGetSession");
        kc8 kc8Var = ((OneMeMediaSessionService) this).w0;
        if (kc8Var == null) {
            return null;
        }
        a(kc8Var);
        cd8 cd8Var = kc8Var.a;
        synchronized (cd8Var.a) {
            try {
                if (cd8Var.w == null) {
                    uc8 uc8Var = cd8Var.k.a.h.j.a.c;
                    wd8 wd8Var2 = new wd8(cd8Var);
                    wd8Var2.a(uc8Var);
                    cd8Var.w = wd8Var2;
                }
                wd8Var = cd8Var.w;
            } catch (Throwable th) {
                throw th;
            }
        }
        return wd8Var.onBind(new Intent("android.media.browse.MediaBrowserService"));
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        synchronized (this.a) {
            this.o = new ud8(this);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        synchronized (this.a) {
            try {
                ud8 ud8Var = this.o;
                if (ud8Var != null) {
                    ud8Var.c.clear();
                    ud8Var.d.removeCallbacksAndMessages(null);
                    Iterator it = ud8Var.f.iterator();
                    while (it.hasNext()) {
                        try {
                            ((hn6) it.next()).c(0);
                        } catch (RemoteException unused) {
                        }
                    }
                    this.o = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        kc8 kc8Var;
        kc8 kc8Var2;
        if (intent == null) {
            return 1;
        }
        og0 og0VarB = b();
        Uri data = intent.getData();
        if (data != null) {
            synchronized (kc8.b) {
                try {
                    Iterator it = kc8.c.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            kc8Var2 = null;
                            break;
                        }
                        kc8Var2 = (kc8) it.next();
                        if (oze.a(kc8Var2.a.b, data)) {
                        }
                    }
                } finally {
                }
            }
            kc8Var = kc8Var2;
        } else {
            kc8Var = null;
        }
        og0VarB.getClass();
        if ("android.intent.action.MEDIA_BUTTON".equals(intent.getAction())) {
            if (kc8Var == null) {
                if (TextUtils.isEmpty("android.media.session.MediaController")) {
                    throw new IllegalArgumentException("packageName should be nonempty");
                }
                new MediaSessionManager.RemoteUserInfo("android.media.session.MediaController", -1, -1);
                Bundle bundle = Bundle.EMPTY;
                udd.q("OneMeMediaSessionService", "onGetSession");
                kc8Var = ((OneMeMediaSessionService) this).w0;
                if (kc8Var == null) {
                    return 1;
                }
                a(kc8Var);
            }
            cd8 cd8Var = kc8Var.a;
            cd8Var.l.post(new zo5(cd8Var, 22, intent));
        } else if (kc8Var != null && "androidx.media3.session.CUSTOM_NOTIFICATION_ACTION".equals(intent.getAction())) {
            Bundle extras = intent.getExtras();
            Object obj = extras != null ? extras.get("androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION") : null;
            String str = obj instanceof String ? (String) obj : null;
            if (str == null) {
                return 1;
            }
            Bundle extras2 = intent.getExtras();
            Object obj2 = extras2 != null ? extras2.get("androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION_EXTRAS") : null;
            Bundle bundle2 = obj2 instanceof Bundle ? (Bundle) obj2 : Bundle.EMPTY;
            ue ueVarC = c();
            r38 r38VarB = ueVarC.b(kc8Var);
            if (r38VarB != null) {
                oze.W(new Handler(kc8Var.c().z1()), new f88(ueVarC, kc8Var, str, bundle2, r38VarB));
            }
        }
        return 1;
    }
}

package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.os.PowerManager;
import android.view.View;
import java.io.IOException;

/* loaded from: classes.dex */
public final class zme implements Runnable {
    public static final Object Z = new Object();
    public static Boolean w0;
    public static Boolean x0;
    public final Object X;
    public final Object Y;
    public final /* synthetic */ int a = 1;
    public final long b;
    public final Object c;
    public final Object o;

    public zme(View view, vzb vzbVar, View view2, szb szbVar, ryb rybVar, long j) {
        this.c = vzbVar;
        this.o = view2;
        this.X = szbVar;
        this.Y = rybVar;
        this.b = j;
    }

    public static boolean a(Context context) {
        boolean zBooleanValue;
        synchronized (Z) {
            try {
                Boolean bool = x0;
                zBooleanValue = (bool == null && bool == null) ? context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 : bool.booleanValue();
                x0 = Boolean.valueOf(zBooleanValue);
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    public static boolean b(Context context) {
        boolean zBooleanValue;
        synchronized (Z) {
            try {
                Boolean bool = w0;
                zBooleanValue = (bool == null && bool == null) ? context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0 : bool.booleanValue();
                w0 = Boolean.valueOf(zBooleanValue);
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean c() {
        /*
            r2 = this;
            monitor-enter(r2)
            java.lang.Object r0 = r2.c     // Catch: java.lang.Throwable -> L14
            android.content.Context r0 = (android.content.Context) r0     // Catch: java.lang.Throwable -> L14
            java.lang.String r1 = "connectivity"
            java.lang.Object r0 = r0.getSystemService(r1)     // Catch: java.lang.Throwable -> L14
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0     // Catch: java.lang.Throwable -> L14
            if (r0 == 0) goto L16
            android.net.NetworkInfo r0 = r0.getActiveNetworkInfo()     // Catch: java.lang.Throwable -> L14
            goto L17
        L14:
            r0 = move-exception
            goto L24
        L16:
            r0 = 0
        L17:
            if (r0 == 0) goto L21
            boolean r0 = r0.isConnected()     // Catch: java.lang.Throwable -> L14
            if (r0 == 0) goto L21
            r0 = 1
            goto L22
        L21:
            r0 = 0
        L22:
            monitor-exit(r2)
            return r0
        L24:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zme.c():boolean");
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                xme xmeVar = (xme) this.Y;
                Context context = (Context) this.c;
                boolean zB = b(context);
                PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) this.X;
                if (zB) {
                    wakeLock.acquire(ke3.a);
                }
                try {
                    try {
                        xmeVar.d(true);
                        if (!((z29) this.o).i()) {
                            xmeVar.d(false);
                            if (!b(context)) {
                                return;
                            }
                        } else if (!a(context) || c()) {
                            if (xmeVar.e()) {
                                xmeVar.d(false);
                            } else {
                                xmeVar.f(this.b);
                            }
                            if (!b(context)) {
                                return;
                            }
                        } else {
                            yme ymeVar = new yme();
                            ymeVar.a = this;
                            context.registerReceiver(ymeVar, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                            if (!b(context)) {
                                return;
                            }
                        }
                    } catch (IOException e) {
                        e.getMessage();
                        xmeVar.d(false);
                        if (!b(context)) {
                            return;
                        }
                    }
                    try {
                        wakeLock.release();
                        return;
                    } catch (RuntimeException unused) {
                        return;
                    }
                } catch (Throwable th) {
                    if (b(context)) {
                        try {
                            wakeLock.release();
                        } catch (RuntimeException unused2) {
                        }
                    }
                    throw th;
                }
            default:
                Rect rectC = vzb.c((vzb) this.c, (View) this.o);
                if (rectC == null) {
                    return;
                }
                String str = ((vzb) this.c).d;
                fn6 fn6Var = udd.e;
                if (fn6Var != null && fn6Var.c()) {
                    tn7 tn7Var = tn7.X;
                    ryb rybVar = (ryb) this.Y;
                    fn6Var.d(tn7Var, str, "Play reaction effect without pending, reaction:" + ((Object) rybVar) + ", l:" + this.b, null);
                }
                vzb vzbVar = (vzb) this.c;
                szb szbVar = (szb) this.X;
                vzb.d(vzbVar, szbVar.b, szbVar.a, rectC);
                return;
        }
    }

    public zme(xme xmeVar, Context context, z29 z29Var, long j) {
        this.Y = xmeVar;
        this.c = context;
        this.b = j;
        this.o = z29Var;
        this.X = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
    }
}

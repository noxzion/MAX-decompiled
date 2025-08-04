package defpackage;

import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.PowerManager;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class xqd implements Runnable {
    public final /* synthetic */ int a = 1;
    public long b;
    public final Object c;
    public final Object o;

    public xqd(pf8 pf8Var) {
        this.o = pf8Var;
        this.c = new wqd(pf8Var, this);
    }

    public boolean a() {
        ConnectivityManager connectivityManager = (ConnectivityManager) ((FirebaseMessaging) this.o).b.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public boolean b() throws IOException {
        try {
            return ((FirebaseMessaging) this.o).a() != null;
        } catch (IOException e) {
            String message = e.getMessage();
            if ("SERVICE_NOT_AVAILABLE".equals(message) || "INTERNAL_SERVER_ERROR".equals(message) || "InternalServerError".equals(message)) {
                e.getMessage();
                return false;
            }
            if (e.getMessage() == null) {
                return false;
            }
            throw e;
        } catch (SecurityException unused) {
            return false;
        }
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        switch (this.a) {
            case 0:
                pf8 pf8Var = (pf8) this.o;
                ((u16) pf8Var.c).invoke((wqd) this.c);
                ((Handler) pf8Var.k).removeCallbacks(this);
                ((Handler) pf8Var.k).postDelayed(this, 1000L);
                this.b++;
                return;
            case 1:
                b0d b0dVarT = b0d.t();
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.o;
                boolean zW = b0dVarT.w(firebaseMessaging.b);
                PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) this.c;
                if (zW) {
                    wakeLock.acquire();
                }
                try {
                    try {
                        synchronized (firebaseMessaging) {
                            firebaseMessaging.i = true;
                        }
                        if (!firebaseMessaging.h.i()) {
                            synchronized (firebaseMessaging) {
                                firebaseMessaging.i = false;
                            }
                            if (!b0d.t().w(firebaseMessaging.b)) {
                                return;
                            }
                        } else if (!b0d.t().v(firebaseMessaging.b) || a()) {
                            if (b()) {
                                synchronized (firebaseMessaging) {
                                    firebaseMessaging.i = false;
                                }
                            } else {
                                firebaseMessaging.h(this.b);
                            }
                            if (!b0d.t().w(firebaseMessaging.b)) {
                                return;
                            }
                        } else {
                            an anVar = new an();
                            anVar.b = this;
                            ((FirebaseMessaging) ((xqd) anVar.b).o).b.registerReceiver(anVar, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                            if (!b0d.t().w(firebaseMessaging.b)) {
                                return;
                            }
                        }
                    } catch (IOException e) {
                        e.getMessage();
                        synchronized (firebaseMessaging) {
                            firebaseMessaging.i = false;
                            if (!b0d.t().w(firebaseMessaging.b)) {
                                return;
                            }
                        }
                    }
                    wakeLock.release();
                    return;
                } catch (Throwable th) {
                    if (b0d.t().w(firebaseMessaging.b)) {
                        wakeLock.release();
                    }
                    throw th;
                }
            default:
                if (((wpe) this.o).o) {
                    return;
                }
                wpe wpeVar = (wpe) this.o;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                wpeVar.getClass();
                long jA = omc.a(timeUnit);
                long j = this.b;
                if (j > jA) {
                    try {
                        Thread.sleep(j - jA);
                    } catch (InterruptedException e2) {
                        Thread.currentThread().interrupt();
                        xs7.F(e2);
                        return;
                    }
                }
                if (((wpe) this.o).o) {
                    return;
                }
                ((Runnable) this.c).run();
                return;
        }
    }

    public xqd(FirebaseMessaging firebaseMessaging, long j) {
        new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new zf9("firebase-iid-executor", 0));
        this.o = firebaseMessaging;
        this.b = j;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) firebaseMessaging.b.getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.c = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
    }

    public xqd(Runnable runnable, wpe wpeVar, long j) {
        this.c = runnable;
        this.o = wpeVar;
        this.b = j;
    }
}

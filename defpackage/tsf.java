package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class tsf implements ServiceConnection {
    public rsf X;
    public boolean Y;
    public final Context a;
    public final Intent b;
    public final ScheduledExecutorService c;
    public final ArrayDeque o;

    public tsf(Context context) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(0, new zf9("Firebase-FirebaseInstanceIdServiceConnection", 0));
        this.o = new ArrayDeque();
        this.Y = false;
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = new Intent("com.google.firebase.MESSAGING_EVENT").setPackage(applicationContext.getPackageName());
        this.c = scheduledThreadPoolExecutor;
    }

    public final synchronized void a() {
        nfc nfcVarP;
        Context context;
        while (!this.o.isEmpty()) {
            try {
                rsf rsfVar = this.X;
                if (rsfVar == null || !rsfVar.isBinderAlive()) {
                    if (!this.Y) {
                        this.Y = true;
                        try {
                            nfcVarP = nfc.p();
                            context = this.a;
                        } catch (SecurityException unused) {
                        }
                        if (!nfcVarP.s(context, context.getClass().getName(), this.b, this, 65, null)) {
                            this.Y = false;
                            while (true) {
                                ArrayDeque arrayDeque = this.o;
                                if (arrayDeque.isEmpty()) {
                                    break;
                                } else {
                                    ((ssf) arrayDeque.poll()).b.d(null);
                                }
                            }
                        }
                    }
                    return;
                }
                this.X.a((ssf) this.o.poll());
            } finally {
            }
        }
    }

    public final synchronized n6g b(Intent intent) {
        ssf ssfVar;
        ssfVar = new ssf(intent);
        ScheduledExecutorService scheduledExecutorService = this.c;
        ssfVar.b.a.b(scheduledExecutorService, new xle(19, scheduledExecutorService.schedule(new pfe(16, ssfVar), 20L, TimeUnit.SECONDS)));
        this.o.add(ssfVar);
        a();
        return ssfVar.b.a;
    }

    @Override // android.content.ServiceConnection
    public final synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Objects.toString(componentName);
            }
            this.Y = false;
            if (iBinder instanceof rsf) {
                this.X = (rsf) iBinder;
                a();
            } else {
                Objects.toString(iBinder);
                while (true) {
                    ArrayDeque arrayDeque = this.o;
                    if (arrayDeque.isEmpty()) {
                        return;
                    } else {
                        ((ssf) arrayDeque.poll()).b.d(null);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Objects.toString(componentName);
        }
        a();
    }
}

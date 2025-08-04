package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class l5g implements ServiceConnection {
    public final k5g X;
    public ComponentName Y;
    public final /* synthetic */ c6g Z;
    public final HashMap a = new HashMap();
    public int b = 2;
    public boolean c;
    public IBinder o;

    public l5g(c6g c6gVar, k5g k5gVar) {
        this.Z = c6gVar;
        this.X = k5gVar;
    }

    public final void a(String str, Executor executor) {
        this.b = 3;
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        if (Build.VERSION.SDK_INT >= 31) {
            StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder(vmPolicy).permitUnsafeIntentLaunch().build());
        }
        try {
            c6g c6gVar = this.Z;
            nfc nfcVar = c6gVar.d;
            Context context = c6gVar.b;
            boolean zS = nfcVar.s(context, str, this.X.a(context), this, 4225, executor);
            this.c = zS;
            if (zS) {
                this.Z.c.sendMessageDelayed(this.Z.c.obtainMessage(1, this.X), this.Z.f);
            } else {
                this.b = 2;
                try {
                    c6g c6gVar2 = this.Z;
                    c6gVar2.d.r(c6gVar2.b, this);
                } catch (IllegalArgumentException unused) {
                }
            }
            StrictMode.setVmPolicy(vmPolicy);
        } catch (Throwable th) {
            StrictMode.setVmPolicy(vmPolicy);
            throw th;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.Z.a) {
            try {
                this.Z.c.removeMessages(1, this.X);
                this.o = iBinder;
                this.Y = componentName;
                Iterator it = this.a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.b = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.Z.a) {
            try {
                this.Z.c.removeMessages(1, this.X);
                this.o = null;
                this.Y = componentName;
                Iterator it = this.a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.b = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

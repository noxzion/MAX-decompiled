package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Looper;
import android.os.Messenger;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.cloudmessaging.zzt;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class o5g implements ServiceConnection {
    public final SparseArray X;
    public final /* synthetic */ i6g Y;
    public int a = 0;
    public final Messenger b;
    public f2b c;
    public final ArrayDeque o;

    public o5g(i6g i6gVar) {
        this.Y = i6gVar;
        z59 z59Var = new z59(Looper.getMainLooper(), new ald(1, this), 4);
        Looper.getMainLooper();
        this.b = new Messenger(z59Var);
        this.o = new ArrayDeque();
        this.X = new SparseArray();
    }

    public final synchronized void a(int i, String str) {
        b(str, null);
    }

    public final synchronized void b(String str, SecurityException securityException) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                "Disconnected: ".concat(String.valueOf(str));
            }
            int i = this.a;
            if (i == 0) {
                throw new IllegalStateException();
            }
            if (i != 1 && i != 2) {
                if (i != 3) {
                    return;
                }
                this.a = 4;
                return;
            }
            this.a = 4;
            nfc.p().r((Context) this.Y.a, this);
            zzt zztVar = new zzt(str, securityException);
            Iterator it = this.o.iterator();
            while (it.hasNext()) {
                ((v5g) it.next()).c(zztVar);
            }
            this.o.clear();
            for (int i2 = 0; i2 < this.X.size(); i2++) {
                ((v5g) this.X.valueAt(i2)).c(zztVar);
            }
            this.X.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c() {
        if (this.a == 2 && this.o.isEmpty() && this.X.size() == 0) {
            this.a = 3;
            nfc.p().r((Context) this.Y.a, this);
        }
    }

    public final synchronized boolean d(v5g v5gVar) {
        int i = this.a;
        if (i != 0) {
            if (i == 1) {
                this.o.add(v5gVar);
                return true;
            }
            if (i != 2) {
                return false;
            }
            this.o.add(v5gVar);
            ((ScheduledExecutorService) this.Y.c).execute(new i4g(this, 0));
            return true;
        }
        this.o.add(v5gVar);
        if (this.a != 0) {
            throw new IllegalStateException();
        }
        this.a = 1;
        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent.setPackage("com.google.android.gms");
        try {
            nfc nfcVarP = nfc.p();
            Context context = (Context) this.Y.a;
            if (nfcVarP.s(context, context.getClass().getName(), intent, this, 1, null)) {
                ((ScheduledExecutorService) this.Y.c).schedule(new i4g(this, 1), 30L, TimeUnit.SECONDS);
            } else {
                a(0, "Unable to bind to service");
            }
        } catch (SecurityException e) {
            b("Unable to bind to service", e);
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ((ScheduledExecutorService) this.Y.c).execute(new c4g(this, 0, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        ((ScheduledExecutorService) this.Y.c).execute(new i4g(this, 2));
    }
}

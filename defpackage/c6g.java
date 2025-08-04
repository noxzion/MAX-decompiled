package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.Executor;
import ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader;

/* loaded from: classes.dex */
public final class c6g {
    public static final Object h = new Object();
    public static c6g i;
    public static HandlerThread j;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile z59 c;
    public final nfc d;
    public final long e;
    public final long f;
    public volatile Executor g;

    public c6g(Context context, Looper looper) {
        ald aldVar = new ald(2, this);
        this.b = context.getApplicationContext();
        z59 z59Var = new z59(looper, aldVar, 5);
        Looper.getMainLooper();
        this.c = z59Var;
        this.d = nfc.p();
        this.e = MultiFileUploader.UPLOAD_NEXT_INTERVAL;
        this.f = 300000L;
        this.g = null;
    }

    public final void a(String str, ServiceConnection serviceConnection, boolean z) {
        k5g k5gVar = new k5g(str, z);
        a24.p(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.a) {
            try {
                l5g l5gVar = (l5g) this.a.get(k5gVar);
                if (l5gVar == null) {
                    throw new IllegalStateException("Nonexistent connection status for service config: ".concat(k5gVar.toString()));
                }
                if (!l5gVar.a.containsKey(serviceConnection)) {
                    throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=".concat(k5gVar.toString()));
                }
                l5gVar.a.remove(serviceConnection);
                if (l5gVar.a.isEmpty()) {
                    this.c.sendMessageDelayed(this.c.obtainMessage(0, k5gVar), this.e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b(k5g k5gVar, y2g y2gVar, String str) {
        boolean z;
        synchronized (this.a) {
            try {
                l5g l5gVar = (l5g) this.a.get(k5gVar);
                Executor executor = this.g;
                if (l5gVar == null) {
                    l5gVar = new l5g(this, k5gVar);
                    l5gVar.a.put(y2gVar, y2gVar);
                    l5gVar.a(str, executor);
                    this.a.put(k5gVar, l5gVar);
                } else {
                    this.c.removeMessages(0, k5gVar);
                    if (l5gVar.a.containsKey(y2gVar)) {
                        throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=".concat(k5gVar.toString()));
                    }
                    l5gVar.a.put(y2gVar, y2gVar);
                    int i2 = l5gVar.b;
                    if (i2 == 1) {
                        y2gVar.onServiceConnected(l5gVar.Y, l5gVar.o);
                    } else if (i2 == 2) {
                        l5gVar.a(str, executor);
                    }
                }
                z = l5gVar.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }
}

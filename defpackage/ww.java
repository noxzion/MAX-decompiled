package defpackage;

import android.os.Looper;
import androidx.core.os.OperationCanceledException;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class ww implements Runnable {
    public static final ThreadPoolExecutor w0;
    public static z59 x0;
    public final CountDownLatch Y;
    public final /* synthetic */ l2g Z;
    public final uh a;
    public final x59 b;
    public volatile int c = 1;
    public final AtomicBoolean o = new AtomicBoolean();
    public final AtomicBoolean X = new AtomicBoolean();

    static {
        l30 l30Var = new l30(4);
        w0 = new ThreadPoolExecutor(5, 128, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue(10), l30Var);
    }

    public ww(l2g l2gVar) {
        this.Z = l2gVar;
        uh uhVar = new uh(this);
        this.a = uhVar;
        this.b = new x59(this, uhVar);
        this.Y = new CountDownLatch(1);
    }

    public final void a() throws InterruptedException {
        try {
            l2g l2gVar = this.Z;
            Iterator it = l2gVar.k.iterator();
            if (it.hasNext()) {
                ((fzf) it.next()).getClass();
                throw new UnsupportedOperationException();
            }
            try {
                l2gVar.j.tryAcquire(0, 5L, TimeUnit.SECONDS);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } catch (OperationCanceledException e) {
            if (!this.o.get()) {
                throw e;
            }
        }
    }

    public final void b(Object obj) {
        z59 z59Var;
        synchronized (ww.class) {
            try {
                if (x0 == null) {
                    x0 = new z59(Looper.getMainLooper(), 0, false);
                }
                z59Var = x0;
            } catch (Throwable th) {
                throw th;
            }
        }
        z59Var.obtainMessage(1, new y59(this, obj)).sendToTarget();
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.Z.b();
    }
}

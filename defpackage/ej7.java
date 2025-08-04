package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import com.google.android.exoplayer2.upstream.Loader$UnexpectedLoaderException;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class ej7 extends Handler implements Runnable {
    public int X;
    public Thread Y;
    public boolean Z;
    public final /* synthetic */ int a;
    public final int b;
    public final long c;
    public IOException o;
    public volatile boolean w0;
    public final Object x0;
    public Object y0;
    public final /* synthetic */ Object z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ej7(Object obj, Looper looper, Object obj2, Object obj3, int i, long j, int i2) {
        super(looper);
        this.a = i2;
        this.z0 = obj;
        this.x0 = obj2;
        this.y0 = obj3;
        this.b = i;
        this.c = j;
    }

    public final void a(boolean z) {
        switch (this.a) {
            case 0:
                this.w0 = z;
                this.o = null;
                if (hasMessages(0)) {
                    this.Z = true;
                    removeMessages(0);
                    if (!z) {
                        sendEmptyMessage(1);
                    }
                } else {
                    synchronized (this) {
                        try {
                            this.Z = true;
                            ((fj7) this.x0).a();
                            Thread thread = this.Y;
                            if (thread != null) {
                                thread.interrupt();
                            }
                        } finally {
                        }
                    }
                }
                if (z) {
                    ((jj7) this.z0).b = null;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    cj7 cj7Var = (cj7) this.y0;
                    cj7Var.getClass();
                    cj7Var.g((fj7) this.x0, jElapsedRealtime, jElapsedRealtime - this.c, true);
                    this.y0 = null;
                    return;
                }
                return;
            default:
                this.w0 = z;
                this.o = null;
                if (hasMessages(1)) {
                    this.Z = true;
                    removeMessages(1);
                    if (!z) {
                        sendEmptyMessage(2);
                    }
                } else {
                    synchronized (this) {
                        try {
                            this.Z = true;
                            ((gj7) this.x0).a();
                            Thread thread2 = this.Y;
                            if (thread2 != null) {
                                thread2.interrupt();
                            }
                        } finally {
                        }
                    }
                }
                if (z) {
                    ((ul7) this.z0).b = null;
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    dj7 dj7Var = (dj7) this.y0;
                    dj7Var.getClass();
                    dj7Var.x((gj7) this.x0, jElapsedRealtime2, jElapsedRealtime2 - this.c, true);
                    this.y0 = null;
                    return;
                }
                return;
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        switch (this.a) {
            case 0:
                if (this.w0) {
                    return;
                }
                int i = message.what;
                if (i == 0) {
                    this.o = null;
                    jj7 jj7Var = (jj7) this.z0;
                    ExecutorService executorService = (ExecutorService) jj7Var.a;
                    ej7 ej7Var = (ej7) jj7Var.b;
                    ej7Var.getClass();
                    executorService.execute(ej7Var);
                    return;
                }
                if (i == 3) {
                    throw ((Error) message.obj);
                }
                ((jj7) this.z0).b = null;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j = jElapsedRealtime - this.c;
                cj7 cj7Var = (cj7) this.y0;
                cj7Var.getClass();
                if (this.Z) {
                    cj7Var.g((fj7) this.x0, jElapsedRealtime, j, false);
                    return;
                }
                int i2 = message.what;
                if (i2 == 1) {
                    try {
                        cj7Var.q((fj7) this.x0, jElapsedRealtime, j);
                        return;
                    } catch (RuntimeException e) {
                        oyb.b("Unexpected exception handling load completed", e);
                        ((jj7) this.z0).c = new Loader$UnexpectedLoaderException(e);
                        return;
                    }
                }
                if (i2 != 2) {
                    return;
                }
                IOException iOException = (IOException) message.obj;
                this.o = iOException;
                int i3 = this.X + 1;
                this.X = i3;
                sz0 sz0VarY = cj7Var.y((fj7) this.x0, jElapsedRealtime, j, iOException, i3);
                int i4 = sz0VarY.b;
                if (i4 == 3) {
                    ((jj7) this.z0).c = this.o;
                    return;
                }
                if (i4 != 2) {
                    if (i4 == 1) {
                        this.X = 1;
                    }
                    long jMin = sz0VarY.c;
                    if (jMin == -9223372036854775807L) {
                        jMin = Math.min((this.X - 1) * 1000, 5000);
                    }
                    jj7 jj7Var2 = (jj7) this.z0;
                    swb.h(((ej7) jj7Var2.b) == null);
                    jj7Var2.b = this;
                    if (jMin > 0) {
                        sendEmptyMessageDelayed(0, jMin);
                        return;
                    } else {
                        this.o = null;
                        ((ExecutorService) jj7Var2.a).execute(this);
                        return;
                    }
                }
                return;
            default:
                if (this.w0) {
                    return;
                }
                int i5 = message.what;
                if (i5 == 1) {
                    this.o = null;
                    ul7 ul7Var = (ul7) this.z0;
                    ExecutorService executorService2 = (ExecutorService) ul7Var.a;
                    ej7 ej7Var2 = (ej7) ul7Var.b;
                    ej7Var2.getClass();
                    executorService2.execute(ej7Var2);
                    return;
                }
                if (i5 == 4) {
                    throw ((Error) message.obj);
                }
                ((ul7) this.z0).b = null;
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                long j2 = jElapsedRealtime2 - this.c;
                dj7 dj7Var = (dj7) this.y0;
                dj7Var.getClass();
                if (this.Z) {
                    dj7Var.x((gj7) this.x0, jElapsedRealtime2, j2, false);
                    return;
                }
                int i6 = message.what;
                if (i6 == 2) {
                    try {
                        dj7Var.E((gj7) this.x0, jElapsedRealtime2, j2);
                        return;
                    } catch (RuntimeException e2) {
                        ez3.B("Unexpected exception handling load completed", e2);
                        ((ul7) this.z0).c = new androidx.media3.exoplayer.upstream.Loader$UnexpectedLoaderException(e2);
                        return;
                    }
                }
                if (i6 != 3) {
                    return;
                }
                IOException iOException2 = (IOException) message.obj;
                this.o = iOException2;
                int i7 = this.X + 1;
                this.X = i7;
                sz0 sz0VarU = dj7Var.U((gj7) this.x0, jElapsedRealtime2, j2, iOException2, i7);
                int i8 = sz0VarU.b;
                if (i8 == 3) {
                    ((ul7) this.z0).c = this.o;
                    return;
                }
                if (i8 != 2) {
                    if (i8 == 1) {
                        this.X = 1;
                    }
                    long jMin2 = sz0VarU.c;
                    if (jMin2 == -9223372036854775807L) {
                        jMin2 = Math.min((this.X - 1) * 1000, 5000);
                    }
                    ul7 ul7Var2 = (ul7) this.z0;
                    oyb.k(((ej7) ul7Var2.b) == null);
                    ul7Var2.b = this;
                    if (jMin2 > 0) {
                        sendEmptyMessageDelayed(1, jMin2);
                        return;
                    } else {
                        this.o = null;
                        ((ExecutorService) ul7Var2.a).execute(this);
                        return;
                    }
                }
                return;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                try {
                    synchronized (this) {
                        z = !this.Z;
                        this.Y = Thread.currentThread();
                    }
                    if (z) {
                        String simpleName = ((fj7) this.x0).getClass().getSimpleName();
                        xs7.e(simpleName.length() != 0 ? "load:".concat(simpleName) : new String("load:"));
                        try {
                            ((fj7) this.x0).load();
                            xs7.l();
                        } catch (Throwable th) {
                            xs7.l();
                            throw th;
                        }
                    }
                    synchronized (this) {
                        this.Y = null;
                        Thread.interrupted();
                    }
                    if (this.w0) {
                        return;
                    }
                    sendEmptyMessage(1);
                    return;
                } catch (IOException e) {
                    if (this.w0) {
                        return;
                    }
                    obtainMessage(2, e).sendToTarget();
                    return;
                } catch (Error e2) {
                    if (!this.w0) {
                        oyb.b("Unexpected error loading stream", e2);
                        obtainMessage(3, e2).sendToTarget();
                    }
                    throw e2;
                } catch (Exception e3) {
                    if (this.w0) {
                        return;
                    }
                    oyb.b("Unexpected exception loading stream", e3);
                    obtainMessage(2, new Loader$UnexpectedLoaderException(e3)).sendToTarget();
                    return;
                } catch (OutOfMemoryError e4) {
                    if (this.w0) {
                        return;
                    }
                    oyb.b("OutOfMemory error loading stream", e4);
                    obtainMessage(2, new Loader$UnexpectedLoaderException(e4)).sendToTarget();
                    return;
                }
            default:
                try {
                    synchronized (this) {
                        z2 = !this.Z;
                        this.Y = Thread.currentThread();
                    }
                    if (z2) {
                        Trace.beginSection("load:".concat(((gj7) this.x0).getClass().getSimpleName()));
                        try {
                            ((gj7) this.x0).load();
                            Trace.endSection();
                        } catch (Throwable th2) {
                            Trace.endSection();
                            throw th2;
                        }
                    }
                    synchronized (this) {
                        this.Y = null;
                        Thread.interrupted();
                    }
                    if (this.w0) {
                        return;
                    }
                    sendEmptyMessage(2);
                    return;
                } catch (IOException e5) {
                    if (this.w0) {
                        return;
                    }
                    obtainMessage(3, e5).sendToTarget();
                    return;
                } catch (Exception e6) {
                    if (this.w0) {
                        return;
                    }
                    ez3.B("Unexpected exception loading stream", e6);
                    obtainMessage(3, new androidx.media3.exoplayer.upstream.Loader$UnexpectedLoaderException(e6)).sendToTarget();
                    return;
                } catch (OutOfMemoryError e7) {
                    if (this.w0) {
                        return;
                    }
                    ez3.B("OutOfMemory error loading stream", e7);
                    obtainMessage(3, new androidx.media3.exoplayer.upstream.Loader$UnexpectedLoaderException(e7)).sendToTarget();
                    return;
                } catch (Error e8) {
                    if (!this.w0) {
                        ez3.B("Unexpected error loading stream", e8);
                        obtainMessage(4, e8).sendToTarget();
                    }
                    throw e8;
                }
        }
    }
}

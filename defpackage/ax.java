package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class ax extends xje {
    public static final long h;
    public static final long i;
    public static ax j;
    public boolean e;
    public ax f;
    public long g;

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        h = millis;
        i = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    public final void i() {
        ax axVar;
        if (!(!this.e)) {
            throw new IllegalStateException("Unbalanced enter/exit".toString());
        }
        long j2 = this.c;
        boolean z = this.a;
        if (j2 != 0 || z) {
            this.e = true;
            synchronized (ax.class) {
                try {
                    if (j == null) {
                        j = new ax();
                        xw xwVar = new xw("Okio Watchdog");
                        xwVar.setDaemon(true);
                        xwVar.start();
                    }
                    long jNanoTime = System.nanoTime();
                    if (j2 != 0 && z) {
                        this.g = Math.min(j2, c() - jNanoTime) + jNanoTime;
                    } else if (j2 != 0) {
                        this.g = j2 + jNanoTime;
                    } else {
                        if (!z) {
                            throw new AssertionError();
                        }
                        this.g = c();
                    }
                    long j3 = this.g - jNanoTime;
                    ax axVar2 = j;
                    while (true) {
                        axVar = axVar2.f;
                        if (axVar == null || j3 < axVar.g - jNanoTime) {
                            break;
                        } else {
                            axVar2 = axVar;
                        }
                    }
                    this.f = axVar;
                    axVar2.f = this;
                    if (axVar2 == j) {
                        ax.class.notify();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final boolean j() {
        if (!this.e) {
            return false;
        }
        this.e = false;
        synchronized (ax.class) {
            ax axVar = j;
            while (axVar != null) {
                ax axVar2 = axVar.f;
                if (axVar2 == this) {
                    axVar.f = this.f;
                    this.f = null;
                    return false;
                }
                axVar = axVar2;
            }
            return true;
        }
    }

    public IOException k(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public void l() {
    }
}

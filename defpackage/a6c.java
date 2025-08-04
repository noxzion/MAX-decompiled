package defpackage;

import android.os.Build;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class a6c implements AutoCloseable {
    public final u5g X;
    public final AtomicBoolean a;
    public final y5c b;
    public final long c;
    public final re5 o;

    public a6c(y5c y5cVar, long j, re5 re5Var, boolean z) {
        u5g u5gVar;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.a = atomicBoolean;
        if (Build.VERSION.SDK_INT >= 30) {
            u5gVar = new u5g(9, new x03());
        } else {
            u5gVar = new u5g(9, new hk9(8));
        }
        this.X = u5gVar;
        this.b = y5cVar;
        this.c = j;
        this.o = re5Var;
        if (z) {
            atomicBoolean.set(true);
        } else {
            ((y03) u5gVar.b).c("stop");
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        o(0, null);
    }

    public final void finalize() throws Throwable {
        try {
            ((y03) this.X.b).a();
            o(10, new RuntimeException("Recording stopped due to being garbage collected."));
        } finally {
            super.finalize();
        }
    }

    public final void m() {
        if (this.a.get()) {
            throw new IllegalStateException("The recording has been stopped.");
        }
        y5c y5cVar = this.b;
        synchronized (y5cVar.h) {
            try {
                if (!y5c.p(this, y5cVar.o) && !y5c.p(this, y5cVar.n)) {
                    Objects.toString(this.o);
                    return;
                }
                int iOrdinal = y5cVar.k.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        y5cVar.B(x5c.c);
                    } else if (iOrdinal != 3) {
                        if (iOrdinal == 4) {
                            y5cVar.B(x5c.Y);
                            y5cVar.e.execute(new p5c(y5cVar, y5cVar.n, 0));
                        }
                    }
                    return;
                }
                throw new IllegalStateException("Called pause() from invalid state: " + y5cVar.k);
            } finally {
            }
        }
    }

    public final void n() {
        if (this.a.get()) {
            throw new IllegalStateException("The recording has been stopped.");
        }
        y5c y5cVar = this.b;
        synchronized (y5cVar.h) {
            try {
                if (!y5c.p(this, y5cVar.o) && !y5c.p(this, y5cVar.n)) {
                    Objects.toString(this.o);
                    return;
                }
                int iOrdinal = y5cVar.k.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 5) {
                        y5cVar.B(x5c.X);
                        y5cVar.e.execute(new p5c(y5cVar, y5cVar.n, 1));
                    } else if (iOrdinal == 2) {
                        y5cVar.B(x5c.b);
                    } else if (iOrdinal != 3) {
                    }
                    return;
                }
                throw new IllegalStateException("Called resume() from invalid state: " + y5cVar.k);
            } finally {
            }
        }
    }

    public final void o(final int i, final RuntimeException runtimeException) {
        ((y03) this.X.b).close();
        if (this.a.getAndSet(true)) {
            return;
        }
        final y5c y5cVar = this.b;
        synchronized (y5cVar.h) {
            try {
                if (!y5c.p(this, y5cVar.o) && !y5c.p(this, y5cVar.n)) {
                    Objects.toString(this.o);
                    return;
                }
                na0 na0Var = null;
                switch (y5cVar.k.ordinal()) {
                    case 0:
                    case 3:
                        throw new IllegalStateException("Calling stop() while idling or initializing is invalid.");
                    case 1:
                    case 2:
                        e07.p(null, y5c.p(this, y5cVar.o));
                        na0 na0Var2 = y5cVar.o;
                        y5cVar.o = null;
                        y5cVar.y();
                        na0Var = na0Var2;
                        break;
                    case 4:
                    case 5:
                        y5cVar.B(x5c.Z);
                        final long micros = TimeUnit.NANOSECONDS.toMicros(System.nanoTime());
                        final na0 na0Var3 = y5cVar.n;
                        y5cVar.e.execute(new Runnable() { // from class: q5c
                            @Override // java.lang.Runnable
                            public final void run() throws Exception {
                                y5cVar.F(na0Var3, micros, i, (Exception) runtimeException);
                            }
                        });
                        break;
                    case 6:
                    case 7:
                        e07.p(null, y5c.p(this, y5cVar.n));
                        break;
                }
                if (na0Var != null) {
                    y5cVar.j(na0Var, 8, new RuntimeException("Recording was stopped before any data could be produced.", runtimeException));
                }
            } finally {
            }
        }
    }
}

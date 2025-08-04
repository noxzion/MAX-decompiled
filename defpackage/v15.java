package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class v15 extends AtomicInteger implements Runnable, xi4 {
    public final Runnable a;
    public final yi4 b;
    public volatile Thread c;

    public v15(Runnable runnable, yi4 yi4Var) {
        this.a = runnable;
        this.b = yi4Var;
    }

    @Override // defpackage.xi4
    public final void f() {
        while (true) {
            int i = get();
            if (i >= 2) {
                return;
            }
            if (i == 0) {
                if (compareAndSet(0, 4)) {
                    yi4 yi4Var = this.b;
                    if (yi4Var != null) {
                        yi4Var.c(this);
                        return;
                    }
                    return;
                }
            } else if (compareAndSet(1, 3)) {
                Thread thread = this.c;
                if (thread != null) {
                    thread.interrupt();
                    this.c = null;
                }
                set(4);
                yi4 yi4Var2 = this.b;
                if (yi4Var2 != null) {
                    yi4Var2.c(this);
                    return;
                }
                return;
            }
        }
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return get() >= 2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (get() == 0) {
            this.c = Thread.currentThread();
            if (!compareAndSet(0, 1)) {
                this.c = null;
                return;
            }
            try {
                this.a.run();
                this.c = null;
                if (!compareAndSet(1, 2)) {
                    while (get() == 3) {
                        Thread.yield();
                    }
                    Thread.interrupted();
                } else {
                    yi4 yi4Var = this.b;
                    if (yi4Var != null) {
                        yi4Var.c(this);
                    }
                }
            } catch (Throwable th) {
                try {
                    xs7.F(th);
                    throw th;
                } catch (Throwable th2) {
                    this.c = null;
                    if (compareAndSet(1, 2)) {
                        yi4 yi4Var2 = this.b;
                        if (yi4Var2 != null) {
                            yi4Var2.c(this);
                        }
                    } else {
                        while (get() == 3) {
                            Thread.yield();
                        }
                        Thread.interrupted();
                    }
                    throw th2;
                }
            }
        }
    }
}

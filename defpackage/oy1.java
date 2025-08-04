package defpackage;

import java.lang.reflect.UndeclaredThrowableException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
public final class oy1 extends j36 implements Runnable {
    public ch7 Y;
    public volatile ch7 Z;
    public au c;
    public final LinkedBlockingQueue o = new LinkedBlockingQueue(1);
    public final CountDownLatch X = new CountDownLatch(1);

    public oy1(au auVar, ch7 ch7Var) {
        this.c = auVar;
        ch7Var.getClass();
        this.Y = ch7Var;
    }

    public static Object b(LinkedBlockingQueue linkedBlockingQueue) {
        Object objTake;
        boolean z = false;
        while (true) {
            try {
                objTake = linkedBlockingQueue.take();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return objTake;
    }

    @Override // defpackage.j36, java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        boolean z2 = false;
        if (!this.a.cancel(z)) {
            return false;
        }
        while (true) {
            try {
                this.o.put(Boolean.valueOf(z));
                break;
            } catch (InterruptedException unused) {
                z2 = true;
            } catch (Throwable th) {
                if (z2) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        ch7 ch7Var = this.Y;
        if (ch7Var != null) {
            ch7Var.cancel(z);
        }
        ch7 ch7Var2 = this.Z;
        if (ch7Var2 != null) {
            ch7Var2.cancel(z);
        }
        return true;
    }

    @Override // defpackage.j36, java.util.concurrent.Future
    public final Object get() throws ExecutionException, InterruptedException {
        if (!this.a.isDone()) {
            ch7 ch7Var = this.Y;
            if (ch7Var != null) {
                ch7Var.get();
            }
            this.X.await();
            ch7 ch7Var2 = this.Z;
            if (ch7Var2 != null) {
                ch7Var2.get();
            }
        }
        return this.a.get();
    }

    @Override // java.lang.Runnable
    public final void run() {
        ch7 ch7VarApply;
        try {
        } catch (UndeclaredThrowableException e) {
            Throwable cause = e.getCause();
            sn1 sn1Var = this.b;
            if (sn1Var != null) {
                sn1Var.d(cause);
            }
        }
        try {
            try {
                try {
                    try {
                        ch7VarApply = this.c.apply(ct0.s(this.Y));
                        this.Z = ch7VarApply;
                    } catch (CancellationException unused) {
                        cancel(false);
                    } catch (ExecutionException e2) {
                        Throwable cause2 = e2.getCause();
                        sn1 sn1Var2 = this.b;
                        if (sn1Var2 != null) {
                            sn1Var2.d(cause2);
                        }
                    }
                } catch (Error e3) {
                    sn1 sn1Var3 = this.b;
                    if (sn1Var3 != null) {
                        sn1Var3.d(e3);
                    }
                }
            } catch (Exception e4) {
                sn1 sn1Var4 = this.b;
                if (sn1Var4 != null) {
                    sn1Var4.d(e4);
                }
            }
            if (this.a.isCancelled()) {
                ch7VarApply.cancel(((Boolean) b(this.o)).booleanValue());
                this.Z = null;
            } else {
                ch7VarApply.c(new p36((Object) this, (Object) ch7VarApply, false, 3), pa2.j());
            }
        } finally {
            this.c = null;
            this.Y = null;
            this.X.countDown();
        }
    }

    @Override // defpackage.j36, java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (!this.a.isDone()) {
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            if (timeUnit != timeUnit2) {
                j = timeUnit2.convert(j, timeUnit);
                timeUnit = timeUnit2;
            }
            ch7 ch7Var = this.Y;
            if (ch7Var != null) {
                long jNanoTime = System.nanoTime();
                ch7Var.get(j, timeUnit);
                j -= Math.max(0L, System.nanoTime() - jNanoTime);
            }
            long jNanoTime2 = System.nanoTime();
            if (this.X.await(j, timeUnit)) {
                j -= Math.max(0L, System.nanoTime() - jNanoTime2);
                ch7 ch7Var2 = this.Z;
                if (ch7Var2 != null) {
                    ch7Var2.get(j, timeUnit);
                }
            } else {
                throw new TimeoutException();
            }
        }
        return this.a.get(j, timeUnit);
    }
}

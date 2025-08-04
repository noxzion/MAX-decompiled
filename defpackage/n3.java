package defpackage;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class n3 implements ch7 {
    public static final gwf Y;
    public static final Object Z;
    public volatile Object a;
    public volatile j3 b;
    public volatile m3 c;
    public static final boolean o = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger X = Logger.getLogger(n3.class.getName());

    static {
        gwf l3Var;
        try {
            l3Var = new k3(AtomicReferenceFieldUpdater.newUpdater(m3.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(m3.class, m3.class, "b"), AtomicReferenceFieldUpdater.newUpdater(n3.class, m3.class, "c"), AtomicReferenceFieldUpdater.newUpdater(n3.class, j3.class, "b"), AtomicReferenceFieldUpdater.newUpdater(n3.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            l3Var = new l3();
        }
        Y = l3Var;
        if (th != null) {
            X.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        Z = new Object();
    }

    public static void d(n3 n3Var) {
        m3 m3Var;
        j3 j3Var;
        j3 j3Var2;
        j3 j3Var3;
        do {
            m3Var = n3Var.c;
        } while (!Y.f(n3Var, m3Var, m3.c));
        while (true) {
            j3Var = null;
            if (m3Var == null) {
                break;
            }
            Thread thread = m3Var.a;
            if (thread != null) {
                m3Var.a = null;
                LockSupport.unpark(thread);
            }
            m3Var = m3Var.b;
        }
        n3Var.b();
        do {
            j3Var2 = n3Var.b;
        } while (!Y.d(n3Var, j3Var2, j3.d));
        while (true) {
            j3Var3 = j3Var;
            j3Var = j3Var2;
            if (j3Var == null) {
                break;
            }
            j3Var2 = j3Var.c;
            j3Var.c = j3Var3;
        }
        while (j3Var3 != null) {
            j3 j3Var4 = j3Var3.c;
            e(j3Var3.a, j3Var3.b);
            j3Var3 = j3Var4;
        }
    }

    public static void e(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            X.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    public static Object f(Object obj) throws ExecutionException {
        if (obj instanceof h3) {
            Throwable th = ((h3) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof i3) {
            throw new ExecutionException(((i3) obj).a);
        }
        if (obj == Z) {
            return null;
        }
        return obj;
    }

    public final void a(StringBuilder sb) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (CancellationException unused) {
                    sb.append("CANCELLED");
                    return;
                } catch (RuntimeException e) {
                    sb.append("UNKNOWN, cause=[");
                    sb.append(e.getClass());
                    sb.append(" thrown from get()]");
                    return;
                } catch (ExecutionException e2) {
                    sb.append("FAILURE, cause=[");
                    sb.append(e2.getCause());
                    sb.append("]");
                    return;
                }
            } catch (InterruptedException unused2) {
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
        sb.append("SUCCESS, result=[");
        sb.append(obj == this ? "this future" : String.valueOf(obj));
        sb.append("]");
    }

    public void b() {
    }

    @Override // defpackage.ch7
    public final void c(Runnable runnable, Executor executor) {
        executor.getClass();
        j3 j3Var = this.b;
        j3 j3Var2 = j3.d;
        if (j3Var != j3Var2) {
            j3 j3Var3 = new j3(runnable, executor);
            do {
                j3Var3.c = j3Var;
                if (Y.d(this, j3Var, j3Var3)) {
                    return;
                } else {
                    j3Var = this.b;
                }
            } while (j3Var != j3Var2);
        }
        e(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Object obj = this.a;
        if (obj != null) {
            return false;
        }
        if (!Y.e(this, obj, o ? new h3(z, new CancellationException("Future.cancel() was called.")) : z ? h3.c : h3.d)) {
            return false;
        }
        d(this);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String g() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.a;
        if (obj != null) {
            return f(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            m3 m3Var = this.c;
            m3 m3Var2 = m3.c;
            if (m3Var != m3Var2) {
                m3 m3Var3 = new m3();
                do {
                    gwf gwfVar = Y;
                    gwfVar.G(m3Var3, m3Var);
                    if (gwfVar.f(this, m3Var, m3Var3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                h(m3Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return f(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        h(m3Var3);
                    } else {
                        m3Var = this.c;
                    }
                } while (m3Var != m3Var2);
            }
            return f(this.a);
        }
        while (nanos > 0) {
            Object obj3 = this.a;
            if (obj3 != null) {
                return f(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        StringBuilder sbK = hr1.k(j, "Waited ", " ");
        sbK.append(timeUnit.toString().toLowerCase(locale));
        String string3 = sbK.toString();
        if (nanos + 1000 < 0) {
            String strG = hr1.g(string3, " (plus ");
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strG2 = strG + jConvert + " " + lowerCase;
                if (z) {
                    strG2 = hr1.g(strG2, ",");
                }
                strG = hr1.g(strG2, " ");
            }
            if (z) {
                strG = strG + nanos2 + " nanoseconds ";
            }
            string3 = hr1.g(strG, "delay)");
        }
        if (isDone()) {
            throw new TimeoutException(hr1.g(string3, " but future completed as timeout expired"));
        }
        throw new TimeoutException(me4.i(string3, " for ", string));
    }

    public final void h(m3 m3Var) {
        m3Var.a = null;
        while (true) {
            m3 m3Var2 = this.c;
            if (m3Var2 == m3.c) {
                return;
            }
            m3 m3Var3 = null;
            while (m3Var2 != null) {
                m3 m3Var4 = m3Var2.b;
                if (m3Var2.a != null) {
                    m3Var3 = m3Var2;
                } else if (m3Var3 != null) {
                    m3Var3.b = m3Var4;
                    if (m3Var3.a == null) {
                        break;
                    }
                } else if (!Y.f(this, m3Var2, m3Var4)) {
                    break;
                }
                m3Var2 = m3Var4;
            }
            return;
        }
    }

    public boolean i(Object obj) {
        if (obj == null) {
            obj = Z;
        }
        if (!Y.e(this, null, obj)) {
            return false;
        }
        d(this);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof h3;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.a != null;
    }

    public boolean j(Throwable th) {
        th.getClass();
        if (!Y.e(this, null, new i3(th))) {
            return false;
        }
        d(this);
        return true;
    }

    public final String toString() {
        String strG;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.a instanceof h3) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            a(sb);
        } else {
            try {
                strG = g();
            } catch (RuntimeException e) {
                strG = "Exception thrown from implementation: " + e.getClass();
            }
            if (strG != null && !strG.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strG);
                sb.append("]");
            } else if (isDone()) {
                a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return f(obj2);
            }
            m3 m3Var = this.c;
            m3 m3Var2 = m3.c;
            if (m3Var != m3Var2) {
                m3 m3Var3 = new m3();
                do {
                    gwf gwfVar = Y;
                    gwfVar.G(m3Var3, m3Var);
                    if (gwfVar.f(this, m3Var, m3Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                h(m3Var3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return f(obj);
                    }
                    m3Var = this.c;
                } while (m3Var != m3Var2);
            }
            return f(this.a);
        }
        throw new InterruptedException();
    }
}

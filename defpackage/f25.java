package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes2.dex */
public class f25 implements ExecutorService {
    public static final AtomicInteger z0 = new AtomicInteger(0);
    public volatile boolean X;
    public final AtomicLong Y;
    public final oq7 Z;
    public final ExecutorService a;
    public final w4a b;
    public final boolean c;
    public final c25 o;
    public final ReentrantReadWriteLock w0;
    public final Condition x0;
    public volatile Thread y0;

    public f25(ExecutorService executorService, w4a w4aVar, u16 u16Var) {
        c25.t.getClass();
        bqc bqcVar = bqc.o;
        this.a = executorService;
        this.b = w4aVar;
        this.c = false;
        this.o = bqcVar;
        this.Y = new AtomicLong(0L);
        oq7 oq7Var = new oq7();
        oq7Var.b = a06.d;
        oq7Var.c = a06.e;
        oq7Var.d = a06.f;
        oq7Var.c(6);
        this.Z = oq7Var;
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.w0 = reentrantReadWriteLock;
        this.x0 = reentrantReadWriteLock.writeLock().newCondition();
        u16Var.invoke(new oc4(14, this));
    }

    public static long c(long j, long j2) {
        long jE = zp4.e(j);
        long jE2 = zp4.e(j2);
        long j3 = jE + jE2;
        return ((jE ^ j3) & (jE2 ^ j3)) < 0 ? mt0.Q(Long.MAX_VALUE, eq4.MILLISECONDS) : mt0.Q(j3, eq4.MILLISECONDS);
    }

    public final void a(long j) {
        oq7 oq7Var = this.Z;
        ReentrantReadWriteLock reentrantReadWriteLock = this.w0;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            oq7Var.d(j);
            int i3 = oq7Var.f;
            int i4 = oq7Var.e;
            if (i3 / i4 < 0.25f && i4 >= 4192) {
                int i5 = i3 == 7 ? 8 : i3 + ((i3 - 1) / 7);
                int iNumberOfLeadingZeros = i5 > 0 ? (-1) >>> Integer.numberOfLeadingZeros(i5) : 0;
                if (iNumberOfLeadingZeros < i4) {
                    oq7Var.e(iNumberOfLeadingZeros);
                }
            }
            this.x0.signal();
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        } catch (Throwable th) {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long j, TimeUnit timeUnit) {
        return this.a.awaitTermination(j, timeUnit);
    }

    public final pef b() {
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        long jG = g();
        return new pef(name, jG, jG, null, this.c ? myc.U(myc.L(myc.K(cs.K(threadCurrentThread.getStackTrace()), 2), new gw2(9, this))) : hw4.a);
    }

    public final void d() {
        this.X = true;
        ReentrantReadWriteLock reentrantReadWriteLock = this.w0;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            this.x0.signal();
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    public final long e(pef pefVar) {
        long andIncrement = this.Y.getAndIncrement();
        ReentrantReadWriteLock reentrantReadWriteLock = this.w0;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            this.Z.f(andIncrement, pef.a(pefVar, 0L, this.y0, 23));
            return andIncrement;
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.execute(i(runnable, b()));
    }

    public final void f(long j) {
        oq7 oq7Var = this.Z;
        ReentrantReadWriteLock reentrantReadWriteLock = this.w0;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            pef pefVar = (pef) oq7Var.b(j);
            pef pefVarA = pefVar != null ? pef.a(pefVar, g(), Thread.currentThread(), 19) : null;
            if (pefVarA != null) {
                oq7Var.f(j, pefVarA);
            }
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    public final long g() {
        ((bqc) this.o).getClass();
        int i = zp4.o;
        return mt0.Q(System.nanoTime(), eq4.NANOSECONDS);
    }

    public final d25 h(Callable callable, pef pefVar) {
        return new d25(callable, new z15(this, e(pefVar), 0), new a25(this, 0));
    }

    public final e25 i(Runnable runnable, pef pefVar) {
        return new e25(runnable, new z15(this, e(pefVar), 1), new a25(this, 1));
    }

    @Override // java.util.concurrent.ExecutorService
    public final List invokeAll(Collection collection) {
        ArrayList arrayList = new ArrayList(q23.H(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(h((Callable) it.next(), b()));
        }
        return this.a.invokeAll(arrayList);
    }

    @Override // java.util.concurrent.ExecutorService
    public final Object invokeAny(Collection collection) {
        ArrayList arrayList = new ArrayList(q23.H(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(h((Callable) it.next(), b()));
        }
        return this.a.invokeAny(arrayList);
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return this.a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return this.a.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        this.a.shutdown();
        d();
    }

    @Override // java.util.concurrent.ExecutorService
    public final List shutdownNow() {
        List<Runnable> listShutdownNow = this.a.shutdownNow();
        ArrayList arrayList = new ArrayList();
        for (Runnable runnable : listShutdownNow) {
            if (runnable instanceof e25) {
                runnable = ((e25) runnable).a;
            }
            arrayList.add(runnable);
        }
        d();
        return arrayList;
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future submit(Callable callable) {
        return this.a.submit(h(callable, b()));
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future submit(Runnable runnable, Object obj) {
        return this.a.submit(i(runnable, b()), obj);
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future submit(Runnable runnable) {
        return this.a.submit(i(runnable, b()));
    }

    @Override // java.util.concurrent.ExecutorService
    public final List invokeAll(Collection collection, long j, TimeUnit timeUnit) {
        ArrayList arrayList = new ArrayList(q23.H(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(h((Callable) it.next(), b()));
        }
        return this.a.invokeAll(arrayList, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public final Object invokeAny(Collection collection, long j, TimeUnit timeUnit) {
        ArrayList arrayList = new ArrayList(q23.H(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(h((Callable) it.next(), b()));
        }
        return this.a.invokeAny(arrayList, j, timeUnit);
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes2.dex */
public final class u00 {
    public long a;
    public long b;
    public Object c;
    public Object d;
    public Object e;

    public v00 a() {
        return new v00(this);
    }

    public void b() {
        Collection collection;
        f25 f25Var = (f25) this.e;
        if (f25Var.a.isTerminated() || f25Var.a.isShutdown()) {
            return;
        }
        boolean z = true;
        if (((AtomicBoolean) this.c).compareAndSet(true, false)) {
            this.b = f25.c(f25Var.g(), this.a);
            try {
                f25Var.execute((oc4) this.d);
                return;
            } catch (RejectedExecutionException unused) {
                return;
            }
        }
        if (zp4.c(f25Var.g(), this.b) > 0) {
            this.b = zp4.b;
            oq7 oq7Var = f25Var.Z;
            ReentrantReadWriteLock.ReadLock lock = f25Var.w0.readLock();
            lock.lock();
            try {
                if (oq7Var.f != 0) {
                    z = false;
                }
                if (z) {
                    collection = hw4.a;
                } else {
                    Object[] objArr = oq7Var.d;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : objArr) {
                        pef pefVar = obj instanceof pef ? (pef) obj : null;
                        if (pefVar != null) {
                            arrayList.add(pefVar);
                        }
                    }
                    collection = arrayList;
                }
                lock.unlock();
                f25Var.b.d(collection);
            } catch (Throwable th) {
                lock.unlock();
                throw th;
            }
        }
    }

    public qpf c(boolean z) {
        return z ? (kpf) ((r7e) this.e).getValue() : (jpf) ((r7e) this.d).getValue();
    }
}

package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.internal.ThreadSafeHeap;
import kotlinx.coroutines.internal.ThreadSafeHeapNode;

/* loaded from: classes.dex */
public abstract class q05 implements Runnable, Comparable, aj4, ThreadSafeHeapNode {
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public q05(long j) {
        this.a = j;
    }

    public final int b(long j, r05 r05Var, s05 s05Var) {
        synchronized (this) {
            if (this._heap == u05.a) {
                return 2;
            }
            synchronized (r05Var) {
                try {
                    q05 q05Var = (q05) r05Var.firstImpl();
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = s05.X;
                    s05Var.getClass();
                    if (s05.Z.get(s05Var) != 0) {
                        return 1;
                    }
                    if (q05Var == null) {
                        r05Var.b = j;
                    } else {
                        long j2 = q05Var.a;
                        if (j2 - j < 0) {
                            j = j2;
                        }
                        if (j - r05Var.b > 0) {
                            r05Var.b = j;
                        }
                    }
                    long j3 = this.a;
                    long j4 = r05Var.b;
                    if (j3 - j4 < 0) {
                        this.a = j4;
                    }
                    r05Var.addImpl(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.a - ((q05) obj).a;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    @Override // defpackage.aj4
    public final void dispose() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                Symbol symbol = u05.a;
                if (obj == symbol) {
                    return;
                }
                r05 r05Var = obj instanceof r05 ? (r05) obj : null;
                if (r05Var != null) {
                    r05Var.remove(this);
                }
                this._heap = symbol;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // kotlinx.coroutines.internal.ThreadSafeHeapNode
    public final ThreadSafeHeap getHeap() {
        Object obj = this._heap;
        if (obj instanceof ThreadSafeHeap) {
            return (ThreadSafeHeap) obj;
        }
        return null;
    }

    @Override // kotlinx.coroutines.internal.ThreadSafeHeapNode
    public final int getIndex() {
        return this.b;
    }

    @Override // kotlinx.coroutines.internal.ThreadSafeHeapNode
    public final void setHeap(ThreadSafeHeap threadSafeHeap) {
        if (this._heap == u05.a) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        this._heap = threadSafeHeap;
    }

    @Override // kotlinx.coroutines.internal.ThreadSafeHeapNode
    public final void setIndex(int i) {
        this.b = i;
    }

    public String toString() {
        return m4b.i(new StringBuilder("Delayed[nanos="), this.a, ']');
    }
}

package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.internal.ThreadSafeHeapNode;

/* loaded from: classes.dex */
public abstract class s05 extends t05 implements hd4 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater X = AtomicReferenceFieldUpdater.newUpdater(s05.class, Object.class, "_queue$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater Y = AtomicReferenceFieldUpdater.newUpdater(s05.class, Object.class, "_delayed$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater Z = AtomicIntegerFieldUpdater.newUpdater(s05.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    @Override // defpackage.hd4
    public final Object delay(long j, Continuation continuation) {
        return iu7.q(this, j, continuation);
    }

    @Override // defpackage.ju3
    /* renamed from: dispatch */
    public final void mo16dispatch(hu3 hu3Var, Runnable runnable) {
        o0(runnable);
    }

    @Override // defpackage.t05
    public final long e0() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Runnable runnable;
        r05 r05Var;
        q05 q05Var;
        if (m0()) {
            return 0L;
        }
        p0();
        loop0: while (true) {
            atomicReferenceFieldUpdater = X;
            Object obj = atomicReferenceFieldUpdater.get(this);
            runnable = null;
            if (obj == null) {
                break;
            }
            if (!(obj instanceof LockFreeTaskQueueCore)) {
                if (obj != u05.b) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    runnable = (Runnable) obj;
                    break loop0;
                }
                break;
            }
            LockFreeTaskQueueCore lockFreeTaskQueueCore = (LockFreeTaskQueueCore) obj;
            Object objRemoveFirstOrNull = lockFreeTaskQueueCore.removeFirstOrNull();
            if (objRemoveFirstOrNull != LockFreeTaskQueueCore.REMOVE_FROZEN) {
                runnable = (Runnable) objRemoveFirstOrNull;
                break;
            }
            LockFreeTaskQueueCore next = lockFreeTaskQueueCore.next();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, next) && atomicReferenceFieldUpdater.get(this) == obj) {
            }
        }
        if (runnable != null) {
            runnable.run();
            return 0L;
        }
        lr lrVar = this.c;
        if (((lrVar == null || lrVar.isEmpty()) ? Long.MAX_VALUE : 0L) == 0) {
            return 0L;
        }
        Object obj2 = atomicReferenceFieldUpdater.get(this);
        if (obj2 == null) {
            r05Var = (r05) Y.get(this);
            if (r05Var != null && (q05Var = (q05) r05Var.peek()) != null) {
                return gwf.h(q05Var.a - System.nanoTime(), 0L);
            }
        } else if (obj2 instanceof LockFreeTaskQueueCore) {
            if (!((LockFreeTaskQueueCore) obj2).isEmpty()) {
                return 0L;
            }
            r05Var = (r05) Y.get(this);
            if (r05Var != null) {
                return gwf.h(q05Var.a - System.nanoTime(), 0L);
            }
        } else if (obj2 != u05.b) {
            return 0L;
        }
        return Long.MAX_VALUE;
    }

    public aj4 invokeOnTimeout(long j, Runnable runnable, hu3 hu3Var) {
        return iu7.E(j, runnable, hu3Var);
    }

    public void o0(Runnable runnable) {
        p0();
        if (!q0(runnable)) {
            o74.w0.o0(runnable);
            return;
        }
        Thread threadO = o();
        if (Thread.currentThread() != threadO) {
            LockSupport.unpark(threadO);
        }
    }

    public final void p0() {
        ThreadSafeHeapNode threadSafeHeapNodeRemoveAtImpl;
        r05 r05Var = (r05) Y.get(this);
        if (r05Var == null || r05Var.isEmpty()) {
            return;
        }
        long jNanoTime = System.nanoTime();
        do {
            synchronized (r05Var) {
                try {
                    ThreadSafeHeapNode threadSafeHeapNodeFirstImpl = r05Var.firstImpl();
                    if (threadSafeHeapNodeFirstImpl != null) {
                        q05 q05Var = (q05) threadSafeHeapNodeFirstImpl;
                        threadSafeHeapNodeRemoveAtImpl = ((jNanoTime - q05Var.a) > 0L ? 1 : ((jNanoTime - q05Var.a) == 0L ? 0 : -1)) >= 0 ? q0(q05Var) : false ? r05Var.removeAtImpl(0) : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (((q05) threadSafeHeapNodeRemoveAtImpl) != null);
    }

    public final boolean q0(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = X;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (Z.get(this) != 0) {
                return false;
            }
            if (obj == null) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                        break;
                    }
                }
                return true;
            }
            if (!(obj instanceof LockFreeTaskQueueCore)) {
                if (obj == u05.b) {
                    return false;
                }
                LockFreeTaskQueueCore lockFreeTaskQueueCore = new LockFreeTaskQueueCore(8, true);
                lockFreeTaskQueueCore.addLast((Runnable) obj);
                lockFreeTaskQueueCore.addLast(runnable);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, lockFreeTaskQueueCore)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return true;
            }
            LockFreeTaskQueueCore lockFreeTaskQueueCore2 = (LockFreeTaskQueueCore) obj;
            int iAddLast = lockFreeTaskQueueCore2.addLast(runnable);
            if (iAddLast == 0) {
                return true;
            }
            if (iAddLast == 1) {
                LockFreeTaskQueueCore next = lockFreeTaskQueueCore2.next();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, next) && atomicReferenceFieldUpdater.get(this) == obj) {
                }
            } else if (iAddLast == 2) {
                return false;
            }
        }
    }

    public final boolean r0() {
        lr lrVar = this.c;
        if (!(lrVar != null ? lrVar.isEmpty() : true)) {
            return false;
        }
        r05 r05Var = (r05) Y.get(this);
        if (r05Var != null && !r05Var.isEmpty()) {
            return false;
        }
        Object obj = X.get(this);
        if (obj == null) {
            return true;
        }
        return obj instanceof LockFreeTaskQueueCore ? ((LockFreeTaskQueueCore) obj).isEmpty() : obj == u05.b;
    }

    public final void s0(long j, q05 q05Var) {
        int iB;
        Thread threadO;
        boolean z = Z.get(this) != 0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Y;
        if (z) {
            iB = 1;
        } else {
            r05 r05Var = (r05) atomicReferenceFieldUpdater.get(this);
            if (r05Var == null) {
                r05 r05Var2 = new r05();
                r05Var2.b = j;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, r05Var2) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                r05Var = (r05) atomicReferenceFieldUpdater.get(this);
            }
            iB = q05Var.b(j, r05Var, this);
        }
        if (iB != 0) {
            if (iB == 1) {
                n0(j, q05Var);
                return;
            } else {
                if (iB != 2) {
                    throw new IllegalStateException("unexpected result".toString());
                }
                return;
            }
        }
        r05 r05Var3 = (r05) atomicReferenceFieldUpdater.get(this);
        if ((r05Var3 != null ? (q05) r05Var3.peek() : null) != q05Var || Thread.currentThread() == (threadO = o())) {
            return;
        }
        LockSupport.unpark(threadO);
    }

    @Override // defpackage.hd4
    /* renamed from: scheduleResumeAfterDelay */
    public final void mo17scheduleResumeAfterDelay(long j, yv1 yv1Var) {
        Symbol symbol = u05.a;
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            o05 o05Var = new o05(this, j2 + jNanoTime, yv1Var);
            s0(jNanoTime, o05Var);
            bm3.s(yv1Var, new ov1(2, o05Var));
        }
    }

    @Override // defpackage.t05
    public void shutdown() {
        q05 q05Var;
        ThreadLocal threadLocal = die.a;
        die.a.set(null);
        Z.set(this, 1);
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = X;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != null) {
                if (!(obj instanceof LockFreeTaskQueueCore)) {
                    if (obj != u05.b) {
                        LockFreeTaskQueueCore lockFreeTaskQueueCore = new LockFreeTaskQueueCore(8, true);
                        lockFreeTaskQueueCore.addLast((Runnable) obj);
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, lockFreeTaskQueueCore)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj) {
                                break;
                            }
                        }
                        break loop0;
                    }
                    break;
                }
                ((LockFreeTaskQueueCore) obj).close();
                break;
            }
            Symbol symbol = u05.b;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, symbol)) {
                if (atomicReferenceFieldUpdater.get(this) != null) {
                    break;
                }
            }
            break loop0;
        }
        while (e0() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            r05 r05Var = (r05) Y.get(this);
            if (r05Var == null || (q05Var = (q05) r05Var.removeFirstOrNull()) == null) {
                return;
            } else {
                n0(jNanoTime, q05Var);
            }
        }
    }
}

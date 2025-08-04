package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.coroutines.internal.ResizableAtomicArray;
import kotlinx.coroutines.internal.Symbol;

/* loaded from: classes.dex */
public final class nu3 implements Executor, Closeable {
    public static final /* synthetic */ AtomicLongFieldUpdater w0 = AtomicLongFieldUpdater.newUpdater(nu3.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater x0 = AtomicLongFieldUpdater.newUpdater(nu3.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater y0 = AtomicIntegerFieldUpdater.newUpdater(nu3.class, "_isTerminated$volatile");
    public static final Symbol z0 = new Symbol("NOT_IN_STACK");
    public final ga6 X;
    public final ga6 Y;
    public final ResizableAtomicArray Z;
    private volatile /* synthetic */ int _isTerminated$volatile;
    public final int a;
    public final int b;
    public final long c;
    private volatile /* synthetic */ long controlState$volatile;
    public final String o;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public nu3(int i, int i2, long j) {
        String str = oee.a;
        this.a = i;
        this.b = i2;
        this.c = j;
        this.o = str;
        if (i < 1) {
            throw new IllegalArgumentException(rf0.f(i, "Core pool size ", " should be at least 1").toString());
        }
        if (i2 < i) {
            throw new IllegalArgumentException(me4.g("Max pool size ", i2, i, " should be greater than or equals to core pool size ").toString());
        }
        if (i2 > 2097150) {
            throw new IllegalArgumentException(rf0.f(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j <= 0) {
            throw new IllegalArgumentException(us8.j(j, "Idle worker keep alive time ", " must be positive").toString());
        }
        this.X = new ga6(false);
        this.Y = new ga6(false);
        this.Z = new ResizableAtomicArray((i + 1) * 2);
        this.controlState$volatile = i << 42;
        this._isTerminated$volatile = 0;
    }

    public static /* synthetic */ void o(nu3 nu3Var, Runnable runnable, boolean z, int i) {
        ii5 ii5Var = oee.g;
        if ((i & 4) != 0) {
            z = false;
        }
        nu3Var.n(runnable, ii5Var, z);
    }

    public final void S(mu3 mu3Var, int i, int i2) {
        while (true) {
            long j = w0.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object objC = mu3Var.c();
                    while (true) {
                        if (objC == z0) {
                            i3 = -1;
                            break;
                        }
                        if (objC == null) {
                            i3 = 0;
                            break;
                        }
                        mu3 mu3Var2 = (mu3) objC;
                        int iB = mu3Var2.b();
                        if (iB != 0) {
                            i3 = iB;
                            break;
                        }
                        objC = mu3Var2.c();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                if (w0.compareAndSet(this, j, i3 | j2)) {
                    return;
                }
            }
        }
    }

    public final boolean U(long j) {
        int i = ((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21));
        if (i < 0) {
            i = 0;
        }
        int i2 = this.a;
        if (i < i2) {
            int iM = m();
            if (iM == 1 && i2 > 1) {
                m();
            }
            if (iM > 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0088  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void close() throws java.lang.InterruptedException {
        /*
            r8 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = defpackage.nu3.y0
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r8, r1, r2)
            if (r0 != 0) goto Lc
            goto Lae
        Lc:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            boolean r1 = r0 instanceof defpackage.mu3
            r3 = 0
            if (r1 == 0) goto L18
            mu3 r0 = (defpackage.mu3) r0
            goto L19
        L18:
            r0 = r3
        L19:
            if (r0 == 0) goto L24
            nu3 r1 = r0.w0
            boolean r1 = defpackage.hhd.f(r1, r8)
            if (r1 == 0) goto L24
            goto L25
        L24:
            r0 = r3
        L25:
            kotlinx.coroutines.internal.ResizableAtomicArray r1 = r8.Z
            monitor-enter(r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r4 = defpackage.nu3.x0     // Catch: java.lang.Throwable -> Lc0
            long r4 = r4.get(r8)     // Catch: java.lang.Throwable -> Lc0
            r6 = 2097151(0x1fffff, double:1.0361303E-317)
            long r4 = r4 & r6
            int r4 = (int) r4
            monitor-exit(r1)
            if (r2 > r4) goto L76
            r1 = r2
        L37:
            kotlinx.coroutines.internal.ResizableAtomicArray r5 = r8.Z
            java.lang.Object r5 = r5.get(r1)
            mu3 r5 = (defpackage.mu3) r5
            if (r5 == r0) goto L71
        L41:
            java.lang.Thread$State r6 = r5.getState()
            java.lang.Thread$State r7 = java.lang.Thread.State.TERMINATED
            if (r6 == r7) goto L52
            java.util.concurrent.locks.LockSupport.unpark(r5)
            r6 = 10000(0x2710, double:4.9407E-320)
            r5.join(r6)
            goto L41
        L52:
            utf r5 = r5.a
            ga6 r6 = r8.Y
            r5.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = defpackage.utf.b
            java.lang.Object r7 = r7.getAndSet(r5, r3)
            sde r7 = (defpackage.sde) r7
            if (r7 == 0) goto L66
            r6.addLast(r7)
        L66:
            sde r7 = r5.b()
            if (r7 != 0) goto L6d
            goto L71
        L6d:
            r6.addLast(r7)
            goto L66
        L71:
            if (r1 == r4) goto L76
            int r1 = r1 + 1
            goto L37
        L76:
            ga6 r1 = r8.Y
            r1.close()
            ga6 r1 = r8.X
            r1.close()
        L80:
            if (r0 == 0) goto L88
            sde r1 = r0.a(r2)
            if (r1 != 0) goto Laf
        L88:
            ga6 r1 = r8.X
            java.lang.Object r1 = r1.removeFirstOrNull()
            sde r1 = (defpackage.sde) r1
            if (r1 != 0) goto Laf
            ga6 r1 = r8.Y
            java.lang.Object r1 = r1.removeFirstOrNull()
            sde r1 = (defpackage.sde) r1
            if (r1 != 0) goto Laf
            if (r0 == 0) goto La2
            r1 = 5
            r0.h(r1)
        La2:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = defpackage.nu3.w0
            r1 = 0
            r0.set(r8, r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = defpackage.nu3.x0
            r0.set(r8, r1)
        Lae:
            return
        Laf:
            r1.run()     // Catch: java.lang.Throwable -> Lb3
            goto L80
        Lb3:
            r1 = move-exception
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            java.lang.Thread$UncaughtExceptionHandler r4 = r3.getUncaughtExceptionHandler()
            r4.uncaughtException(r3, r1)
            goto L80
        Lc0:
            r8 = move-exception
            monitor-exit(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nu3.close():void");
    }

    public final boolean e0() {
        Symbol symbol;
        int iB;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = w0;
            long j = atomicLongFieldUpdater.get(this);
            mu3 mu3Var = (mu3) this.Z.get((int) (2097151 & j));
            if (mu3Var == null) {
                mu3Var = null;
            } else {
                long j2 = (PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE + j) & (-2097152);
                Object objC = mu3Var.c();
                while (true) {
                    symbol = z0;
                    if (objC == symbol) {
                        iB = -1;
                        break;
                    }
                    if (objC == null) {
                        iB = 0;
                        break;
                    }
                    mu3 mu3Var2 = (mu3) objC;
                    iB = mu3Var2.b();
                    if (iB != 0) {
                        break;
                    }
                    objC = mu3Var2.c();
                }
                if (iB >= 0 && atomicLongFieldUpdater.compareAndSet(this, j, j2 | iB)) {
                    mu3Var.g(symbol);
                }
            }
            if (mu3Var == null) {
                return false;
            }
            if (mu3.x0.compareAndSet(mu3Var, -1, 0)) {
                LockSupport.unpark(mu3Var);
                return true;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        o(this, runnable, false, 6);
    }

    public final int m() {
        synchronized (this.Z) {
            try {
                if (y0.get(this) != 0) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = x0;
                long j = atomicLongFieldUpdater.get(this);
                int i = (int) (j & 2097151);
                int i2 = i - ((int) ((j & 4398044413952L) >> 21));
                if (i2 < 0) {
                    i2 = 0;
                }
                if (i2 >= this.a) {
                    return 0;
                }
                if (i >= this.b) {
                    return 0;
                }
                int i3 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i3 <= 0 || this.Z.get(i3) != null) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                mu3 mu3Var = new mu3(this, i3);
                this.Z.setSynchronized(i3, mu3Var);
                if (i3 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                int i4 = i2 + 1;
                mu3Var.start();
                return i4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void n(Runnable runnable, xde xdeVar, boolean z) {
        sde eeeVar;
        int i;
        oee.f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof sde) {
            eeeVar = (sde) runnable;
            eeeVar.submissionTime = jNanoTime;
            eeeVar.taskContext = xdeVar;
        } else {
            eeeVar = new eee(runnable, jNanoTime, xdeVar);
        }
        boolean z2 = false;
        boolean z3 = ((ii5) eeeVar.taskContext).b == 1;
        AtomicLongFieldUpdater atomicLongFieldUpdater = x0;
        long jAddAndGet = z3 ? atomicLongFieldUpdater.addAndGet(this, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        mu3 mu3Var = threadCurrentThread instanceof mu3 ? (mu3) threadCurrentThread : null;
        if (mu3Var == null || !hhd.f(mu3Var.w0, this)) {
            mu3Var = null;
        }
        if (mu3Var != null && (i = mu3Var.c) != 5 && (((ii5) eeeVar.taskContext).b != 0 || i != 2)) {
            mu3Var.Z = true;
            utf utfVar = mu3Var.a;
            if (z) {
                eeeVar = utfVar.a(eeeVar);
            } else {
                utfVar.getClass();
                sde sdeVar = (sde) utf.b.getAndSet(utfVar, eeeVar);
                eeeVar = sdeVar == null ? null : utfVar.a(sdeVar);
            }
        }
        if (eeeVar != null) {
            if (!(((ii5) eeeVar.taskContext).b == 1 ? this.Y.addLast(eeeVar) : this.X.addLast(eeeVar))) {
                throw new RejectedExecutionException(wn6.l(new StringBuilder(), this.o, " was terminated"));
            }
        }
        if (z && mu3Var != null) {
            z2 = true;
        }
        if (z3) {
            if (z2 || e0() || U(jAddAndGet)) {
                return;
            }
            e0();
            return;
        }
        if (z2 || e0() || U(atomicLongFieldUpdater.get(this))) {
            return;
        }
        e0();
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        ResizableAtomicArray resizableAtomicArray = this.Z;
        int iCurrentLength = resizableAtomicArray.currentLength();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < iCurrentLength; i6++) {
            mu3 mu3Var = (mu3) resizableAtomicArray.get(i6);
            if (mu3Var != null) {
                utf utfVar = mu3Var.a;
                utfVar.getClass();
                int i7 = utf.b.get(utfVar) != null ? (utf.c.get(utfVar) - utf.d.get(utfVar)) + 1 : utf.c.get(utfVar) - utf.d.get(utfVar);
                int iT = hr1.t(mu3Var.c);
                if (iT == 0) {
                    i++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i7);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (iT == 1) {
                    i2++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i7);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (iT == 2) {
                    i3++;
                } else if (iT == 3) {
                    i4++;
                    if (i7 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i7);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (iT != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i5++;
                }
            }
        }
        long j = x0.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.o);
        sb4.append('@');
        sb4.append(a24.F(this));
        sb4.append("[Pool Size {core = ");
        int i8 = this.a;
        sb4.append(i8);
        sb4.append(", max = ");
        th2.l(sb4, this.b, "}, Worker States {CPU = ", i, ", blocking = ");
        th2.l(sb4, i2, ", parked = ", i3, ", dormant = ");
        th2.l(sb4, i4, ", terminated = ", i5, "}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.X.getSize());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.Y.getSize());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i8 - ((int) ((j & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}

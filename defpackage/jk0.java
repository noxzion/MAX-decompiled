package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes.dex */
public final class jk0 extends tc3 {
    public static final ik0[] Z = new ik0[0];
    public static final ik0[] w0 = new ik0[0];
    public final AtomicReference X;
    public long Y;
    public final AtomicReference a;
    public final AtomicReference b;
    public final Lock c;
    public final Lock o;

    public jk0(Object obj) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.c = reentrantReadWriteLock.readLock();
        this.o = reentrantReadWriteLock.writeLock();
        this.b = new AtomicReference(Z);
        this.a = new AtomicReference(obj);
        this.X = new AtomicReference();
    }

    public static jk0 z(Object obj) {
        Objects.requireNonNull(obj, "defaultValue is null");
        return new jk0(obj);
    }

    public final Object A() {
        Object obj = this.a.get();
        if (obj == ap9.a || (obj instanceof yo9)) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B(ik0 ik0Var) {
        ik0[] ik0VarArr;
        while (true) {
            AtomicReference atomicReference = this.b;
            ik0[] ik0VarArr2 = (ik0[]) atomicReference.get();
            int length = ik0VarArr2.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (ik0VarArr2[i] == ik0Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                ik0VarArr = Z;
            } else {
                ik0[] ik0VarArr3 = new ik0[length - 1];
                System.arraycopy(ik0VarArr2, 0, ik0VarArr3, 0, i);
                System.arraycopy(ik0VarArr2, i + 1, ik0VarArr3, i, (length - i) - 1);
                ik0VarArr = ik0VarArr3;
            }
            while (!atomicReference.compareAndSet(ik0VarArr2, ik0VarArr)) {
                if (atomicReference.get() != ik0VarArr2) {
                    break;
                }
            }
            return;
        }
    }

    @Override // defpackage.bw9
    public final void b() {
        AtomicReference atomicReference = this.X;
        h15 h15Var = i15.a;
        while (!atomicReference.compareAndSet(null, h15Var)) {
            if (atomicReference.get() != null) {
                return;
            }
        }
        ap9 ap9Var = ap9.a;
        Lock lock = this.o;
        lock.lock();
        this.Y++;
        this.a.lazySet(ap9Var);
        lock.unlock();
        for (ik0 ik0Var : (ik0[]) this.b.getAndSet(w0)) {
            ik0Var.a(this.Y, ap9Var);
        }
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        i15.c(obj, "onNext called with a null value.");
        if (this.X.get() != null) {
            return;
        }
        Lock lock = this.o;
        lock.lock();
        this.Y++;
        this.a.lazySet(obj);
        lock.unlock();
        for (ik0 ik0Var : (ik0[]) this.b.get()) {
            ik0Var.a(this.Y, obj);
        }
    }

    @Override // defpackage.bw9
    public final void d(xi4 xi4Var) {
        if (this.X.get() != null) {
            xi4Var.f();
        }
    }

    @Override // defpackage.bw9
    public final void onError(Throwable th) {
        i15.c(th, "onError called with a null Throwable.");
        AtomicReference atomicReference = this.X;
        while (!atomicReference.compareAndSet(null, th)) {
            if (atomicReference.get() != null) {
                xs7.F(th);
                return;
            }
        }
        yo9 yo9Var = new yo9(th);
        Lock lock = this.o;
        lock.lock();
        this.Y++;
        this.a.lazySet(yo9Var);
        lock.unlock();
        for (ik0 ik0Var : (ik0[]) this.b.getAndSet(w0)) {
            ik0Var.a(this.Y, yo9Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0089, code lost:
    
        r0.o = false;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ms9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void q(defpackage.bw9 r7) {
        /*
            r6 = this;
            ik0 r0 = new ik0
            r0.<init>(r7, r6)
            r7.d(r0)
        L8:
            java.util.concurrent.atomic.AtomicReference r1 = r6.b
            java.lang.Object r2 = r1.get()
            ik0[] r2 = (defpackage.ik0[]) r2
            ik0[] r3 = defpackage.jk0.w0
            if (r2 != r3) goto L2a
            java.util.concurrent.atomic.AtomicReference r6 = r6.X
            java.lang.Object r6 = r6.get()
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            h15 r0 = defpackage.i15.a
            if (r6 != r0) goto L25
            r7.b()
            goto L99
        L25:
            r7.onError(r6)
            goto L99
        L2a:
            int r3 = r2.length
            int r4 = r3 + 1
            ik0[] r4 = new defpackage.ik0[r4]
            r5 = 0
            java.lang.System.arraycopy(r2, r5, r4, r5, r3)
            r4[r3] = r0
        L35:
            boolean r3 = r1.compareAndSet(r2, r4)
            if (r3 == 0) goto L9c
            boolean r7 = r0.Z
            if (r7 == 0) goto L43
            r6.B(r0)
            goto L99
        L43:
            boolean r6 = r0.Z
            if (r6 == 0) goto L48
            goto L99
        L48:
            monitor-enter(r0)
            boolean r6 = r0.Z     // Catch: java.lang.Throwable -> L4f
            if (r6 == 0) goto L51
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4f
            goto L99
        L4f:
            r6 = move-exception
            goto L9a
        L51:
            boolean r6 = r0.c     // Catch: java.lang.Throwable -> L4f
            if (r6 == 0) goto L57
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4f
            goto L99
        L57:
            jk0 r6 = r0.b     // Catch: java.lang.Throwable -> L4f
            java.util.concurrent.locks.Lock r7 = r6.c     // Catch: java.lang.Throwable -> L4f
            r7.lock()     // Catch: java.lang.Throwable -> L4f
            long r1 = r6.Y     // Catch: java.lang.Throwable -> L4f
            r0.w0 = r1     // Catch: java.lang.Throwable -> L4f
            java.util.concurrent.atomic.AtomicReference r6 = r6.a     // Catch: java.lang.Throwable -> L4f
            java.lang.Object r6 = r6.get()     // Catch: java.lang.Throwable -> L4f
            r7.unlock()     // Catch: java.lang.Throwable -> L4f
            r7 = 1
            if (r6 == 0) goto L70
            r1 = r7
            goto L71
        L70:
            r1 = r5
        L71:
            r0.o = r1     // Catch: java.lang.Throwable -> L4f
            r0.c = r7     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4f
            if (r6 == 0) goto L99
            boolean r6 = r0.test(r6)
            if (r6 == 0) goto L7f
            goto L99
        L7f:
            boolean r6 = r0.Z
            if (r6 == 0) goto L84
            goto L99
        L84:
            monitor-enter(r0)
            jn r6 = r0.X     // Catch: java.lang.Throwable -> L8d
            if (r6 != 0) goto L8f
            r0.o = r5     // Catch: java.lang.Throwable -> L8d
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8d
            goto L99
        L8d:
            r6 = move-exception
            goto L97
        L8f:
            r7 = 0
            r0.X = r7     // Catch: java.lang.Throwable -> L8d
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8d
            r6.q(r0)
            goto L7f
        L97:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8d
            throw r6
        L99:
            return
        L9a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4f
            throw r6
        L9c:
            java.lang.Object r3 = r1.get()
            if (r3 == r2) goto L35
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jk0.q(bw9):void");
    }
}

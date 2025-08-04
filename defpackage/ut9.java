package defpackage;

import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class ut9 extends AtomicInteger implements xi4, bw9 {
    public static final tt9[] E0 = new tt9[0];
    public static final tt9[] F0 = new tt9[0];
    public long A0;
    public int B0;
    public final ArrayDeque C0;
    public int D0;
    public final int X;
    public volatile vgd Y;
    public volatile boolean Z;
    public final bw9 a;
    public final j26 b;
    public final int o;
    public volatile boolean x0;
    public final AtomicReference y0;
    public xi4 z0;
    public final ey w0 = new ey();
    public final boolean c = false;

    public ut9(bw9 bw9Var, j26 j26Var, int i, int i2) {
        this.a = bw9Var;
        this.b = j26Var;
        this.o = i;
        this.X = i2;
        if (i != Integer.MAX_VALUE) {
            this.C0 = new ArrayDeque(i);
        }
        this.y0 = new AtomicReference(E0);
    }

    public final boolean a() {
        if (this.x0) {
            return true;
        }
        Throwable th = (Throwable) this.w0.get();
        if (this.c || th == null) {
            return false;
        }
        e();
        this.w0.d(this.a);
        return true;
    }

    @Override // defpackage.bw9
    public final void b() {
        if (this.Z) {
            return;
        }
        this.Z = true;
        g();
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        if (this.Z) {
            return;
        }
        try {
            Object objMo45apply = this.b.mo45apply(obj);
            Objects.requireNonNull(objMo45apply, "The mapper returned a null ObservableSource");
            nv9 nv9Var = (nv9) objMo45apply;
            if (this.o != Integer.MAX_VALUE) {
                synchronized (this) {
                    try {
                        int i = this.D0;
                        if (i == this.o) {
                            this.C0.offer(nv9Var);
                            return;
                        }
                        this.D0 = i + 1;
                    } finally {
                    }
                }
            }
            k(nv9Var);
        } catch (Throwable th) {
            ek8.a0(th);
            this.z0.f();
            onError(th);
        }
    }

    @Override // defpackage.bw9
    public final void d(xi4 xi4Var) {
        if (bj4.g(this.z0, xi4Var)) {
            this.z0 = xi4Var;
            this.a.d(this);
        }
    }

    public final boolean e() {
        this.z0.f();
        AtomicReference atomicReference = this.y0;
        tt9[] tt9VarArr = F0;
        tt9[] tt9VarArr2 = (tt9[]) atomicReference.getAndSet(tt9VarArr);
        if (tt9VarArr2 == tt9VarArr) {
            return false;
        }
        for (tt9 tt9Var : tt9VarArr2) {
            tt9Var.getClass();
            bj4.a(tt9Var);
        }
        return true;
    }

    @Override // defpackage.xi4
    public final void f() {
        this.x0 = true;
        if (e()) {
            this.w0.b();
        }
    }

    public final void g() {
        if (getAndIncrement() == 0) {
            i();
        }
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.x0;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x00c5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c4 A[PHI: r4
  0x00c4: PHI (r4v6 int) = (r4v4 int), (r4v7 int) binds: [B:57:0x00aa, B:66:0x00c2] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i() {
        /*
            Method dump skipped, instructions count: 221
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ut9.i():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(tt9 tt9Var) {
        tt9[] tt9VarArr;
        while (true) {
            AtomicReference atomicReference = this.y0;
            tt9[] tt9VarArr2 = (tt9[]) atomicReference.get();
            int length = tt9VarArr2.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (tt9VarArr2[i] == tt9Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                tt9VarArr = E0;
            } else {
                tt9[] tt9VarArr3 = new tt9[length - 1];
                System.arraycopy(tt9VarArr2, 0, tt9VarArr3, 0, i);
                System.arraycopy(tt9VarArr2, i + 1, tt9VarArr3, i, (length - i) - 1);
                tt9VarArr = tt9VarArr3;
            }
            while (!atomicReference.compareAndSet(tt9VarArr2, tt9VarArr)) {
                if (atomicReference.get() != tt9VarArr2) {
                    break;
                }
            }
            return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(nv9 nv9Var) {
        boolean z;
        do {
            z = false;
            if (!(nv9Var instanceof q3e)) {
                this.A0++;
                tt9 tt9Var = new tt9(this);
                while (true) {
                    AtomicReference atomicReference = this.y0;
                    tt9[] tt9VarArr = (tt9[]) atomicReference.get();
                    if (tt9VarArr == F0) {
                        bj4.a(tt9Var);
                        return;
                    }
                    int length = tt9VarArr.length;
                    tt9[] tt9VarArr2 = new tt9[length + 1];
                    System.arraycopy(tt9VarArr, 0, tt9VarArr2, 0, length);
                    tt9VarArr2[length] = tt9Var;
                    while (!atomicReference.compareAndSet(tt9VarArr, tt9VarArr2)) {
                        if (atomicReference.get() != tt9VarArr) {
                            break;
                        }
                    }
                    nv9Var.a(tt9Var);
                    return;
                }
            }
            try {
                Object obj = ((q3e) nv9Var).get();
                if (obj != null) {
                    if (get() == 0 && compareAndSet(0, 1)) {
                        this.a.c(obj);
                        if (decrementAndGet() != 0) {
                        }
                    } else {
                        vgd kndVar = this.Y;
                        if (kndVar == null) {
                            kndVar = this.o == Integer.MAX_VALUE ? new knd(this.X) : new jnd(this.o);
                            this.Y = kndVar;
                        }
                        kndVar.offer(obj);
                        if (getAndIncrement() != 0) {
                            return;
                        }
                    }
                    i();
                }
            } catch (Throwable th) {
                ek8.a0(th);
                this.w0.a(th);
                g();
            }
            if (this.o == Integer.MAX_VALUE) {
                return;
            }
            synchronized (this) {
                try {
                    nv9Var = (nv9) this.C0.poll();
                    if (nv9Var == null) {
                        this.D0--;
                        z = true;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } while (!z);
        g();
    }

    public final void l(int i) {
        while (true) {
            int i2 = i - 1;
            if (i == 0) {
                return;
            }
            synchronized (this) {
                try {
                    nv9 nv9Var = (nv9) this.C0.poll();
                    if (nv9Var == null) {
                        this.D0--;
                    } else {
                        k(nv9Var);
                    }
                } finally {
                }
            }
            i = i2;
        }
    }

    @Override // defpackage.bw9
    public final void onError(Throwable th) {
        if (this.Z) {
            xs7.F(th);
        } else if (this.w0.a(th)) {
            this.Z = true;
            g();
        }
    }
}

package defpackage;

import io.reactivex.rxjava3.exceptions.QueueOverflowException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class mn5 extends AtomicInteger implements ko5, d1e {
    public static final ln5[] G0 = new ln5[0];
    public static final ln5[] H0 = new ln5[0];
    public d1e A0;
    public long B0;
    public long C0;
    public int D0;
    public int E0;
    public final int F0;
    public final int X;
    public volatile vgd Y;
    public volatile boolean Z;
    public final b1e a;
    public final j26 b;
    public final boolean c;
    public final int o;
    public final ey w0 = new ey();
    public volatile boolean x0;
    public final AtomicReference y0;
    public final AtomicLong z0;

    public mn5(b1e b1eVar, j26 j26Var, boolean z, int i, int i2) {
        AtomicReference atomicReference = new AtomicReference();
        this.y0 = atomicReference;
        this.z0 = new AtomicLong();
        this.a = b1eVar;
        this.b = j26Var;
        this.c = z;
        this.o = i;
        this.X = i2;
        this.F0 = Math.max(1, i >> 1);
        atomicReference.lazySet(G0);
    }

    public final boolean a() {
        if (this.x0) {
            vgd vgdVar = this.Y;
            if (vgdVar != null) {
                vgdVar.clear();
            }
            return true;
        }
        if (this.c || this.w0.get() == null) {
            return false;
        }
        vgd vgdVar2 = this.Y;
        if (vgdVar2 != null) {
            vgdVar2.clear();
        }
        this.w0.e(this.a);
        return true;
    }

    @Override // defpackage.b1e
    public final void b() {
        if (this.Z) {
            return;
        }
        this.Z = true;
        d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.b1e
    public final void c(Object obj) {
        if (this.Z) {
            return;
        }
        try {
            Object objMo45apply = this.b.mo45apply(obj);
            Objects.requireNonNull(objMo45apply, "The mapper returned a null Publisher");
            bjb bjbVar = (bjb) objMo45apply;
            if (!(bjbVar instanceof q3e)) {
                int i = this.X;
                long j = this.B0;
                this.B0 = 1 + j;
                ln5 ln5Var = new ln5(this, i, j);
                while (true) {
                    AtomicReference atomicReference = this.y0;
                    ln5[] ln5VarArr = (ln5[]) atomicReference.get();
                    if (ln5VarArr == H0) {
                        f1e.a(ln5Var);
                        return;
                    }
                    int length = ln5VarArr.length;
                    ln5[] ln5VarArr2 = new ln5[length + 1];
                    System.arraycopy(ln5VarArr, 0, ln5VarArr2, 0, length);
                    ln5VarArr2[length] = ln5Var;
                    while (!atomicReference.compareAndSet(ln5VarArr, ln5VarArr2)) {
                        if (atomicReference.get() != ln5VarArr) {
                            break;
                        }
                    }
                    ((an5) bjbVar).f(ln5Var);
                    return;
                }
            }
            try {
                Object obj2 = ((q3e) bjbVar).get();
                if (obj2 == null) {
                    if (this.o == Integer.MAX_VALUE || this.x0) {
                        return;
                    }
                    int i2 = this.E0 + 1;
                    this.E0 = i2;
                    int i3 = this.F0;
                    if (i2 == i3) {
                        this.E0 = 0;
                        this.A0.i(i3);
                        return;
                    }
                    return;
                }
                if (get() == 0 && compareAndSet(0, 1)) {
                    long j2 = this.z0.get();
                    vgd vgdVarG = this.Y;
                    if (j2 == 0 || !(vgdVarG == null || vgdVarG.isEmpty())) {
                        if (vgdVarG == null) {
                            vgdVarG = g();
                        }
                        if (!vgdVarG.offer(obj2)) {
                            onError(new QueueOverflowException());
                        }
                    } else {
                        this.a.c(obj2);
                        if (j2 != Long.MAX_VALUE) {
                            this.z0.decrementAndGet();
                        }
                        if (this.o != Integer.MAX_VALUE && !this.x0) {
                            int i4 = this.E0 + 1;
                            this.E0 = i4;
                            int i5 = this.F0;
                            if (i4 == i5) {
                                this.E0 = 0;
                                this.A0.i(i5);
                            }
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                } else if (!g().offer(obj2)) {
                    onError(new QueueOverflowException());
                    return;
                } else if (getAndIncrement() != 0) {
                    return;
                }
                f();
            } catch (Throwable th) {
                ek8.a0(th);
                this.w0.a(th);
                d();
            }
        } catch (Throwable th2) {
            ek8.a0(th2);
            this.A0.cancel();
            onError(th2);
        }
    }

    @Override // defpackage.d1e
    public final void cancel() {
        vgd vgdVar;
        if (this.x0) {
            return;
        }
        this.x0 = true;
        this.A0.cancel();
        AtomicReference atomicReference = this.y0;
        ln5[] ln5VarArr = H0;
        ln5[] ln5VarArr2 = (ln5[]) atomicReference.getAndSet(ln5VarArr);
        if (ln5VarArr2 != ln5VarArr) {
            for (ln5 ln5Var : ln5VarArr2) {
                ln5Var.getClass();
                f1e.a(ln5Var);
            }
            this.w0.b();
        }
        if (getAndIncrement() != 0 || (vgdVar = this.Y) == null) {
            return;
        }
        vgdVar.clear();
    }

    public final void d() {
        if (getAndIncrement() == 0) {
            f();
        }
    }

    @Override // defpackage.b1e
    public final void e(d1e d1eVar) {
        if (f1e.e(this.A0, d1eVar)) {
            this.A0 = d1eVar;
            this.a.e(this);
            if (this.x0) {
                return;
            }
            int i = this.o;
            if (i == Integer.MAX_VALUE) {
                d1eVar.i(Long.MAX_VALUE);
            } else {
                d1eVar.i(i);
            }
        }
    }

    public final void f() {
        long j;
        long j2;
        long j3;
        boolean z;
        int i;
        int i2;
        long j4;
        long j5;
        b1e b1eVar = this.a;
        int iAddAndGet = 1;
        while (!a()) {
            vgd vgdVar = this.Y;
            long jAddAndGet = this.z0.get();
            boolean z2 = jAddAndGet == Long.MAX_VALUE;
            long j6 = 0;
            if (vgdVar != null) {
                long j7 = 0;
                j = 0;
                while (jAddAndGet != 0) {
                    Object objPoll = vgdVar.poll();
                    if (a()) {
                        return;
                    }
                    if (objPoll == null) {
                        break;
                    }
                    b1eVar.c(objPoll);
                    j++;
                    j7++;
                    jAddAndGet--;
                }
                if (j7 != 0) {
                    jAddAndGet = z2 ? Long.MAX_VALUE : this.z0.addAndGet(-j7);
                }
            } else {
                j = 0;
            }
            boolean z3 = this.Z;
            vgd vgdVar2 = this.Y;
            ln5[] ln5VarArr = (ln5[]) this.y0.get();
            int length = ln5VarArr.length;
            if (z3 && ((vgdVar2 == null || vgdVar2.isEmpty()) && length == 0)) {
                this.w0.e(this.a);
                return;
            }
            int i3 = iAddAndGet;
            if (length != 0) {
                long j8 = this.C0;
                int i4 = this.D0;
                if (length <= i4 || ln5VarArr[i4].a != j8) {
                    if (length <= i4) {
                        i4 = 0;
                    }
                    for (int i5 = 0; i5 < length && ln5VarArr[i4].a != j8; i5++) {
                        i4++;
                        if (i4 == length) {
                            i4 = 0;
                        }
                    }
                    this.D0 = i4;
                    this.C0 = ln5VarArr[i4].a;
                }
                int i6 = i4;
                boolean z4 = false;
                int i7 = 0;
                while (true) {
                    if (i7 >= length) {
                        z = z4;
                        break;
                    }
                    if (a()) {
                        return;
                    }
                    ln5 ln5Var = ln5VarArr[i6];
                    Object obj = null;
                    while (true) {
                        xgd xgdVar = ln5Var.Y;
                        if (xgdVar == null) {
                            i = length;
                            break;
                        }
                        i = length;
                        Object obj2 = obj;
                        long j9 = j6;
                        while (true) {
                            if (jAddAndGet == j6) {
                                j4 = j6;
                                break;
                            }
                            if (a()) {
                                return;
                            }
                            try {
                                Object objPoll2 = xgdVar.poll();
                                if (objPoll2 == null) {
                                    obj2 = objPoll2;
                                    j4 = 0;
                                    break;
                                } else {
                                    b1eVar.c(objPoll2);
                                    jAddAndGet--;
                                    j9++;
                                    obj2 = objPoll2;
                                    j6 = 0;
                                }
                            } catch (Throwable th) {
                                ek8.a0(th);
                                f1e.a(ln5Var);
                                this.w0.a(th);
                                if (!this.c) {
                                    this.A0.cancel();
                                }
                                if (a()) {
                                    return;
                                }
                                h(ln5Var);
                                i7++;
                                i2 = i;
                                z4 = true;
                            }
                        }
                        if (j9 != j4) {
                            jAddAndGet = !z2 ? this.z0.addAndGet(-j9) : Long.MAX_VALUE;
                            ln5Var.a(j9);
                            j5 = 0;
                        } else {
                            j5 = j4;
                        }
                        if (jAddAndGet == j5 || obj2 == null) {
                            break;
                        }
                        length = i;
                        obj = obj2;
                        j6 = 0;
                    }
                    boolean z5 = ln5Var.X;
                    xgd xgdVar2 = ln5Var.Y;
                    if (z5 && (xgdVar2 == null || xgdVar2.isEmpty())) {
                        h(ln5Var);
                        if (a()) {
                            return;
                        }
                        j++;
                        z4 = true;
                    }
                    if (jAddAndGet == 0) {
                        z = z4;
                        break;
                    }
                    i6++;
                    i2 = i;
                    if (i6 == i2) {
                        i6 = 0;
                    }
                    i7++;
                    length = i2;
                    j6 = 0;
                }
                this.D0 = i6;
                this.C0 = ln5VarArr[i6].a;
                j3 = j;
                j2 = 0;
            } else {
                j2 = 0;
                j3 = j;
                z = false;
            }
            if (j3 != j2 && !this.x0) {
                this.A0.i(j3);
            }
            if (z) {
                iAddAndGet = i3;
            } else {
                iAddAndGet = addAndGet(-i3);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
    }

    public final vgd g() {
        vgd kndVar = this.Y;
        if (kndVar == null) {
            kndVar = this.o == Integer.MAX_VALUE ? new knd(this.X) : new jnd(this.o);
            this.Y = kndVar;
        }
        return kndVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h(ln5 ln5Var) {
        ln5[] ln5VarArr;
        while (true) {
            AtomicReference atomicReference = this.y0;
            ln5[] ln5VarArr2 = (ln5[]) atomicReference.get();
            int length = ln5VarArr2.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (ln5VarArr2[i] == ln5Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                ln5VarArr = G0;
            } else {
                ln5[] ln5VarArr3 = new ln5[length - 1];
                System.arraycopy(ln5VarArr2, 0, ln5VarArr3, 0, i);
                System.arraycopy(ln5VarArr2, i + 1, ln5VarArr3, i, (length - i) - 1);
                ln5VarArr = ln5VarArr3;
            }
            while (!atomicReference.compareAndSet(ln5VarArr2, ln5VarArr)) {
                if (atomicReference.get() != ln5VarArr2) {
                    break;
                }
            }
            return;
        }
    }

    @Override // defpackage.d1e
    public final void i(long j) {
        if (f1e.d(j)) {
            z3d.b(this.z0, j);
            d();
        }
    }

    @Override // defpackage.b1e
    public final void onError(Throwable th) {
        if (this.Z) {
            xs7.F(th);
            return;
        }
        if (this.w0.a(th)) {
            this.Z = true;
            if (!this.c) {
                for (ln5 ln5Var : (ln5[]) this.y0.getAndSet(H0)) {
                    ln5Var.getClass();
                    f1e.a(ln5Var);
                }
            }
            d();
        }
    }
}

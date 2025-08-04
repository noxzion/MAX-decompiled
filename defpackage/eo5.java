package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class eo5 extends AtomicInteger implements ko5, d1e {
    public int A0;
    public final int X;
    public final int Y;
    public volatile boolean Z;
    public final b1e a;
    public final mk0 b;
    public final jnd c;
    public final AtomicLong o;
    public volatile boolean w0;
    public Throwable x0;
    public d1e y0;
    public Object z0;

    public eo5(b1e b1eVar, mk0 mk0Var, Object obj, int i) {
        this.a = b1eVar;
        this.b = mk0Var;
        this.z0 = obj;
        this.X = i;
        this.Y = i - (i >> 2);
        jnd jndVar = new jnd(i);
        this.c = jndVar;
        jndVar.offer(obj);
        this.o = new AtomicLong();
    }

    public final void a() {
        int i;
        Throwable th;
        if (getAndIncrement() != 0) {
            return;
        }
        b1e b1eVar = this.a;
        jnd jndVar = this.c;
        int i2 = this.Y;
        int i3 = this.A0;
        int iAddAndGet = 1;
        do {
            long j = this.o.get();
            long j2 = 0;
            while (true) {
                if (j2 == j) {
                    i = iAddAndGet;
                    break;
                }
                if (this.Z) {
                    jndVar.clear();
                    return;
                }
                boolean z = this.w0;
                if (z && (th = this.x0) != null) {
                    jndVar.clear();
                    b1eVar.onError(th);
                    return;
                }
                AtomicLong atomicLong = jndVar.o;
                i = iAddAndGet;
                long j3 = atomicLong.get();
                int i4 = ((int) j3) & jndVar.a;
                Object obj = jndVar.get(i4);
                long j4 = j;
                if (obj == null) {
                    obj = null;
                } else {
                    atomicLong.lazySet(j3 + 1);
                    jndVar.lazySet(i4, null);
                }
                boolean z2 = obj == null;
                if (z && z2) {
                    b1eVar.b();
                    return;
                }
                if (z2) {
                    break;
                }
                b1eVar.c(obj);
                j2++;
                i3++;
                if (i3 == i2) {
                    this.y0.i(i2);
                    i3 = 0;
                }
                iAddAndGet = i;
                j = j4;
            }
            if (j2 == j && this.w0) {
                Throwable th2 = this.x0;
                if (th2 != null) {
                    jndVar.clear();
                    b1eVar.onError(th2);
                    return;
                } else if (jndVar.isEmpty()) {
                    b1eVar.b();
                    return;
                }
            }
            if (j2 != 0) {
                z3d.J(this.o, j2);
            }
            this.A0 = i3;
            iAddAndGet = addAndGet(-i);
        } while (iAddAndGet != 0);
    }

    @Override // defpackage.b1e
    public final void b() {
        if (this.w0) {
            return;
        }
        this.w0 = true;
        a();
    }

    @Override // defpackage.b1e
    public final void c(Object obj) {
        if (this.w0) {
            return;
        }
        try {
            Object objApply = this.b.apply(this.z0, obj);
            this.z0 = objApply;
            this.c.offer(objApply);
            a();
        } catch (Throwable th) {
            ek8.a0(th);
            this.y0.cancel();
            onError(th);
        }
    }

    @Override // defpackage.d1e
    public final void cancel() {
        this.Z = true;
        this.y0.cancel();
        if (getAndIncrement() == 0) {
            this.c.clear();
        }
    }

    @Override // defpackage.b1e
    public final void e(d1e d1eVar) {
        if (f1e.e(this.y0, d1eVar)) {
            this.y0 = d1eVar;
            this.a.e(this);
            d1eVar.i(this.X - 1);
        }
    }

    @Override // defpackage.d1e
    public final void i(long j) {
        if (f1e.d(j)) {
            z3d.b(this.o, j);
            a();
        }
    }

    @Override // defpackage.b1e
    public final void onError(Throwable th) {
        if (this.w0) {
            xs7.F(th);
            return;
        }
        this.x0 = th;
        this.w0 = true;
        a();
    }
}

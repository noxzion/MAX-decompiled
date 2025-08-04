package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class uv9 extends AtomicReference implements bw9, xi4, wv9 {
    public final bw9 a;
    public final long b;
    public final TimeUnit c;
    public final omc o;
    public nv9 w0 = null;
    public final bw1 X = new bw1(2);
    public final AtomicLong Y = new AtomicLong();
    public final AtomicReference Z = new AtomicReference();

    public uv9(bw9 bw9Var, long j, TimeUnit timeUnit, omc omcVar) {
        this.a = bw9Var;
        this.b = j;
        this.c = timeUnit;
        this.o = omcVar;
    }

    @Override // defpackage.wv9
    public final void a(long j) {
        if (this.Y.compareAndSet(j, Long.MAX_VALUE)) {
            bj4.a(this.Z);
            nv9 nv9Var = this.w0;
            this.w0 = null;
            nv9Var.a(new b2b(this.a, this, false, 27));
            this.o.f();
        }
    }

    @Override // defpackage.bw9
    public final void b() {
        if (this.Y.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
            bw1 bw1Var = this.X;
            bw1Var.getClass();
            bj4.a(bw1Var);
            this.a.b();
            this.o.f();
        }
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        AtomicLong atomicLong = this.Y;
        long j = atomicLong.get();
        if (j != Long.MAX_VALUE) {
            long j2 = 1 + j;
            if (atomicLong.compareAndSet(j, j2)) {
                bw1 bw1Var = this.X;
                ((xi4) bw1Var.get()).f();
                this.a.c(obj);
                xi4 xi4VarC = this.o.c(new io5(j2, this), this.b, this.c);
                bw1Var.getClass();
                bj4.c(bw1Var, xi4VarC);
            }
        }
    }

    @Override // defpackage.bw9
    public final void d(xi4 xi4Var) {
        bj4.e(this.Z, xi4Var);
    }

    @Override // defpackage.xi4
    public final void f() {
        bj4.a(this.Z);
        bj4.a(this);
        this.o.f();
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return bj4.b((xi4) get());
    }

    @Override // defpackage.bw9
    public final void onError(Throwable th) {
        if (this.Y.getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
            xs7.F(th);
            return;
        }
        bw1 bw1Var = this.X;
        bw1Var.getClass();
        bj4.a(bw1Var);
        this.a.onError(th);
        this.o.f();
    }
}

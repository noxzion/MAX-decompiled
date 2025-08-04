package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public abstract class jv9 extends AtomicReference implements bw9, xi4, Runnable {
    public xi4 Z;
    public final bw9 a;
    public final long b;
    public final TimeUnit c;
    public final qmc o;
    public final AtomicReference Y = new AtomicReference();
    public final of3 X = null;

    public jv9(zyc zycVar, long j, TimeUnit timeUnit, qmc qmcVar) {
        this.a = zycVar;
        this.b = j;
        this.c = timeUnit;
        this.o = qmcVar;
    }

    public abstract void a();

    @Override // defpackage.bw9
    public final void b() {
        bj4.a(this.Y);
        a();
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        of3 of3Var;
        Object andSet = getAndSet(obj);
        if (andSet == null || (of3Var = this.X) == null) {
            return;
        }
        try {
            of3Var.accept(andSet);
        } catch (Throwable th) {
            ek8.a0(th);
            bj4.a(this.Y);
            this.Z.f();
            this.a.onError(th);
        }
    }

    @Override // defpackage.bw9
    public final void d(xi4 xi4Var) {
        if (bj4.g(this.Z, xi4Var)) {
            this.Z = xi4Var;
            this.a.d(this);
            long j = this.b;
            bj4.c(this.Y, this.o.d(this, j, j, this.c));
        }
    }

    public final void e() {
        Object andSet = getAndSet(null);
        if (andSet != null) {
            this.a.c(andSet);
        }
    }

    @Override // defpackage.xi4
    public final void f() {
        bj4.a(this.Y);
        this.Z.f();
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.Z.h();
    }

    @Override // defpackage.bw9
    public final void onError(Throwable th) {
        bj4.a(this.Y);
        this.a.onError(th);
    }

    public void run() {
        e();
    }
}

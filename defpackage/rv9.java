package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class rv9 extends AtomicReference implements bw9, xi4, Runnable {
    public final of3 X = null;
    public xi4 Y;
    public volatile boolean Z;
    public final bw9 a;
    public final long b;
    public final TimeUnit c;
    public final omc o;

    public rv9(zyc zycVar, long j, TimeUnit timeUnit, omc omcVar) {
        this.a = zycVar;
        this.b = j;
        this.c = timeUnit;
        this.o = omcVar;
    }

    @Override // defpackage.bw9
    public final void b() {
        this.a.b();
        this.o.f();
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        if (!this.Z) {
            this.Z = true;
            this.a.c(obj);
            xi4 xi4Var = (xi4) get();
            if (xi4Var != null) {
                xi4Var.f();
            }
            bj4.c(this, this.o.c(this, this.b, this.c));
            return;
        }
        of3 of3Var = this.X;
        if (of3Var != null) {
            try {
                of3Var.accept(obj);
            } catch (Throwable th) {
                ek8.a0(th);
                this.Y.f();
                this.a.onError(th);
                this.o.f();
            }
        }
    }

    @Override // defpackage.bw9
    public final void d(xi4 xi4Var) {
        if (bj4.g(this.Y, xi4Var)) {
            this.Y = xi4Var;
            this.a.d(this);
        }
    }

    @Override // defpackage.xi4
    public final void f() {
        this.Y.f();
        this.o.f();
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.o.h();
    }

    @Override // defpackage.bw9
    public final void onError(Throwable th) {
        this.a.onError(th);
        this.o.f();
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.Z = false;
    }
}

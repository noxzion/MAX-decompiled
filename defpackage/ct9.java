package defpackage;

import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class ct9 implements bw9, xi4 {
    public xi4 X;
    public bt9 Y;
    public volatile long Z;
    public final bw9 a;
    public final long b = 1000;
    public final TimeUnit c;
    public final omc o;
    public boolean w0;

    public ct9(zyc zycVar, TimeUnit timeUnit, omc omcVar) {
        this.a = zycVar;
        this.c = timeUnit;
        this.o = omcVar;
    }

    @Override // defpackage.bw9
    public final void b() {
        if (this.w0) {
            return;
        }
        this.w0 = true;
        bt9 bt9Var = this.Y;
        if (bt9Var != null) {
            bj4.a(bt9Var);
        }
        if (bt9Var != null) {
            bt9Var.run();
        }
        this.a.b();
        this.o.f();
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        if (this.w0) {
            return;
        }
        long j = this.Z + 1;
        this.Z = j;
        bt9 bt9Var = this.Y;
        if (bt9Var != null) {
            bj4.a(bt9Var);
        }
        bt9 bt9Var2 = new bt9(obj, j, this);
        this.Y = bt9Var2;
        bj4.c(bt9Var2, this.o.c(bt9Var2, this.b, this.c));
    }

    @Override // defpackage.bw9
    public final void d(xi4 xi4Var) {
        if (bj4.g(this.X, xi4Var)) {
            this.X = xi4Var;
            this.a.d(this);
        }
    }

    @Override // defpackage.xi4
    public final void f() {
        this.X.f();
        this.o.f();
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.o.h();
    }

    @Override // defpackage.bw9
    public final void onError(Throwable th) {
        if (this.w0) {
            xs7.F(th);
            return;
        }
        bt9 bt9Var = this.Y;
        if (bt9Var != null) {
            bj4.a(bt9Var);
        }
        this.w0 = true;
        this.a.onError(th);
        this.o.f();
    }
}

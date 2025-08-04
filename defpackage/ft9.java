package defpackage;

import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class ft9 implements bw9, xi4 {
    public final boolean X = false;
    public xi4 Y;
    public final bw9 a;
    public final long b;
    public final TimeUnit c;
    public final omc o;

    public ft9(bw9 bw9Var, long j, TimeUnit timeUnit, omc omcVar) {
        this.a = bw9Var;
        this.b = j;
        this.c = timeUnit;
        this.o = omcVar;
    }

    @Override // defpackage.bw9
    public final void b() {
        this.o.c(new vp6(16, this), this.b, this.c);
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        this.o.c(new p36((Object) this, obj, false, 13), this.b, this.c);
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
        this.o.c(new q36((Object) this, (Object) th, false, 10), this.X ? this.b : 0L, this.c);
    }
}

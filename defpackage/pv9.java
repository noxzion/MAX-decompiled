package defpackage;

/* loaded from: classes.dex */
public final class pv9 implements bw9, xi4 {
    public final bw9 a;
    public boolean b;
    public xi4 c;
    public long o;

    public pv9(bw9 bw9Var, long j) {
        this.a = bw9Var;
        this.o = j;
    }

    @Override // defpackage.bw9
    public final void b() {
        if (this.b) {
            return;
        }
        this.b = true;
        this.c.f();
        this.a.b();
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        if (this.b) {
            return;
        }
        long j = this.o;
        long j2 = j - 1;
        this.o = j2;
        if (j > 0) {
            boolean z = j2 == 0;
            this.a.c(obj);
            if (z) {
                b();
            }
        }
    }

    @Override // defpackage.bw9
    public final void d(xi4 xi4Var) {
        if (bj4.g(this.c, xi4Var)) {
            this.c = xi4Var;
            long j = this.o;
            bw9 bw9Var = this.a;
            if (j != 0) {
                bw9Var.d(this);
                return;
            }
            this.b = true;
            xi4Var.f();
            cw4.a(bw9Var);
        }
    }

    @Override // defpackage.xi4
    public final void f() {
        this.c.f();
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.c.h();
    }

    @Override // defpackage.bw9
    public final void onError(Throwable th) {
        if (this.b) {
            xs7.F(th);
            return;
        }
        this.b = true;
        this.c.f();
        this.a.onError(th);
    }
}

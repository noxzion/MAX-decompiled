package defpackage;

/* loaded from: classes.dex */
public final class cj4 implements bw9, xi4 {
    public final bw9 a;
    public final of3 b;
    public final j6 c;
    public xi4 o;

    public cj4(bw9 bw9Var, of3 of3Var, j6 j6Var) {
        this.a = bw9Var;
        this.b = of3Var;
        this.c = j6Var;
    }

    @Override // defpackage.bw9
    public final void b() {
        xi4 xi4Var = this.o;
        bj4 bj4Var = bj4.a;
        if (xi4Var != bj4Var) {
            this.o = bj4Var;
            this.a.b();
        }
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        this.a.c(obj);
    }

    @Override // defpackage.bw9
    public final void d(xi4 xi4Var) {
        bw9 bw9Var = this.a;
        try {
            this.b.accept(xi4Var);
            if (bj4.g(this.o, xi4Var)) {
                this.o = xi4Var;
                bw9Var.d(this);
            }
        } catch (Throwable th) {
            ek8.a0(th);
            xi4Var.f();
            this.o = bj4.a;
            cw4.b(th, bw9Var);
        }
    }

    @Override // defpackage.xi4
    public final void f() {
        xi4 xi4Var = this.o;
        bj4 bj4Var = bj4.a;
        if (xi4Var != bj4Var) {
            this.o = bj4Var;
            try {
                this.c.run();
            } catch (Throwable th) {
                ek8.a0(th);
                xs7.F(th);
            }
            xi4Var.f();
        }
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.o.h();
    }

    @Override // defpackage.bw9
    public final void onError(Throwable th) {
        xi4 xi4Var = this.o;
        bj4 bj4Var = bj4.a;
        if (xi4Var == bj4Var) {
            xs7.F(th);
        } else {
            this.o = bj4Var;
            this.a.onError(th);
        }
    }
}

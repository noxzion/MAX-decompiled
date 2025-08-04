package defpackage;

/* loaded from: classes.dex */
public final class os9 implements bw9, xi4 {
    public boolean X;
    public final /* synthetic */ int a;
    public final bw9 b;
    public final v1b c;
    public xi4 o;

    public /* synthetic */ os9(bw9 bw9Var, v1b v1bVar, int i) {
        this.a = i;
        this.b = bw9Var;
        this.c = v1bVar;
    }

    @Override // defpackage.bw9
    public final void b() {
        switch (this.a) {
            case 0:
                if (!this.X) {
                    this.X = true;
                    Boolean bool = Boolean.FALSE;
                    bw9 bw9Var = this.b;
                    bw9Var.c(bool);
                    bw9Var.b();
                    break;
                }
                break;
            case 1:
                this.b.b();
                break;
            default:
                if (!this.X) {
                    this.X = true;
                    this.b.b();
                    break;
                }
                break;
        }
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        switch (this.a) {
            case 0:
                if (!this.X) {
                    try {
                        if (this.c.test(obj)) {
                            this.X = true;
                            this.o.f();
                            Boolean bool = Boolean.TRUE;
                            bw9 bw9Var = this.b;
                            bw9Var.c(bool);
                            bw9Var.b();
                            break;
                        }
                    } catch (Throwable th) {
                        ek8.a0(th);
                        this.o.f();
                        onError(th);
                        return;
                    }
                }
                break;
            case 1:
                boolean z = this.X;
                bw9 bw9Var2 = this.b;
                if (z) {
                    bw9Var2.c(obj);
                    break;
                } else {
                    try {
                        if (!this.c.test(obj)) {
                            this.X = true;
                            bw9Var2.c(obj);
                            break;
                        }
                    } catch (Throwable th2) {
                        ek8.a0(th2);
                        this.o.f();
                        bw9Var2.onError(th2);
                        return;
                    }
                }
                break;
            default:
                if (!this.X) {
                    bw9 bw9Var3 = this.b;
                    bw9Var3.c(obj);
                    try {
                        if (this.c.test(obj)) {
                            this.X = true;
                            this.o.f();
                            bw9Var3.b();
                            break;
                        }
                    } catch (Throwable th3) {
                        ek8.a0(th3);
                        this.o.f();
                        onError(th3);
                    }
                }
                break;
        }
    }

    @Override // defpackage.bw9
    public final void d(xi4 xi4Var) {
        switch (this.a) {
            case 0:
                if (bj4.g(this.o, xi4Var)) {
                    this.o = xi4Var;
                    this.b.d(this);
                    break;
                }
                break;
            case 1:
                if (bj4.g(this.o, xi4Var)) {
                    this.o = xi4Var;
                    this.b.d(this);
                    break;
                }
                break;
            default:
                if (bj4.g(this.o, xi4Var)) {
                    this.o = xi4Var;
                    this.b.d(this);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.xi4
    public final void f() {
        switch (this.a) {
            case 0:
                this.o.f();
                break;
            case 1:
                this.o.f();
                break;
            default:
                this.o.f();
                break;
        }
    }

    @Override // defpackage.xi4
    public final boolean h() {
        switch (this.a) {
        }
        return this.o.h();
    }

    @Override // defpackage.bw9
    public final void onError(Throwable th) {
        switch (this.a) {
            case 0:
                if (!this.X) {
                    this.X = true;
                    this.b.onError(th);
                    break;
                } else {
                    xs7.F(th);
                    break;
                }
            case 1:
                this.b.onError(th);
                break;
            default:
                if (!this.X) {
                    this.X = true;
                    this.b.onError(th);
                    break;
                } else {
                    xs7.F(th);
                    break;
                }
        }
    }
}

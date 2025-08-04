package defpackage;

/* loaded from: classes.dex */
public final class ss9 implements bw9, xi4 {
    public boolean X;
    public final Object Y;
    public final /* synthetic */ int a;
    public final lk0 b;
    public final Object c;
    public xi4 o;

    public /* synthetic */ ss9(Object obj, Object obj2, lk0 lk0Var, int i) {
        this.a = i;
        this.Y = obj;
        this.b = lk0Var;
        this.c = obj2;
    }

    @Override // defpackage.bw9
    public final void b() {
        switch (this.a) {
            case 0:
                if (!this.X) {
                    this.X = true;
                    Object obj = this.c;
                    bw9 bw9Var = (bw9) this.Y;
                    bw9Var.c(obj);
                    bw9Var.b();
                    break;
                }
                break;
            default:
                if (!this.X) {
                    this.X = true;
                    ((zhd) this.Y).a(this.c);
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
                        this.b.accept(this.c, obj);
                        break;
                    } catch (Throwable th) {
                        ek8.a0(th);
                        this.o.f();
                        onError(th);
                        return;
                    }
                }
                break;
            default:
                if (!this.X) {
                    try {
                        this.b.accept(this.c, obj);
                        break;
                    } catch (Throwable th2) {
                        ek8.a0(th2);
                        this.o.f();
                        onError(th2);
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
                    ((bw9) this.Y).d(this);
                    break;
                }
                break;
            default:
                if (bj4.g(this.o, xi4Var)) {
                    this.o = xi4Var;
                    ((zhd) this.Y).d(this);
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
                    ((bw9) this.Y).onError(th);
                    break;
                } else {
                    xs7.F(th);
                    break;
                }
            default:
                if (!this.X) {
                    this.X = true;
                    ((zhd) this.Y).onError(th);
                    break;
                } else {
                    xs7.F(th);
                    break;
                }
        }
    }
}

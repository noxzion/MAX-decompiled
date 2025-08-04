package defpackage;

import io.reactivex.rxjava3.exceptions.CompositeException;

/* loaded from: classes.dex */
public final class ix7 implements zhd, xi4, wx7 {
    public final /* synthetic */ int a;
    public final wx7 b;
    public final v1b c;
    public xi4 o;

    public /* synthetic */ ix7(wx7 wx7Var, v1b v1bVar, int i) {
        this.a = i;
        this.b = wx7Var;
        this.c = v1bVar;
    }

    @Override // defpackage.zhd
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                wx7 wx7Var = this.b;
                try {
                    if (!this.c.test(obj)) {
                        wx7Var.b();
                        break;
                    } else {
                        wx7Var.a(obj);
                        break;
                    }
                } catch (Throwable th) {
                    ek8.a0(th);
                    wx7Var.onError(th);
                    return;
                }
            default:
                this.b.a(obj);
                break;
        }
    }

    @Override // defpackage.wx7
    public void b() {
        this.b.b();
    }

    @Override // defpackage.zhd
    public final void d(xi4 xi4Var) {
        switch (this.a) {
            case 0:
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
                xi4 xi4Var = this.o;
                this.o = bj4.a;
                xi4Var.f();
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

    @Override // defpackage.zhd
    public final void onError(Throwable th) {
        switch (this.a) {
            case 0:
                this.b.onError(th);
                break;
            default:
                wx7 wx7Var = this.b;
                try {
                    if (!this.c.test(th)) {
                        wx7Var.onError(th);
                        break;
                    } else {
                        wx7Var.b();
                        break;
                    }
                } catch (Throwable th2) {
                    ek8.a0(th2);
                    wx7Var.onError(new CompositeException(th, th2));
                }
        }
    }
}

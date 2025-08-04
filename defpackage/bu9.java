package defpackage;

import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.Objects;

/* loaded from: classes.dex */
public final class bu9 implements bw9, xi4 {
    public final /* synthetic */ int a;
    public final bw9 b;
    public final j26 c;
    public xi4 o;

    public /* synthetic */ bu9(bw9 bw9Var, j26 j26Var, int i) {
        this.a = i;
        this.b = bw9Var;
        this.c = j26Var;
    }

    @Override // defpackage.bw9
    public final void b() {
        switch (this.a) {
            case 0:
                xi4 xi4Var = this.o;
                bj4 bj4Var = bj4.a;
                if (xi4Var != bj4Var) {
                    this.o = bj4Var;
                    this.b.b();
                    break;
                }
                break;
            default:
                this.b.b();
                break;
        }
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        switch (this.a) {
            case 0:
                if (this.o != bj4.a) {
                    try {
                        for (Object obj2 : (Iterable) this.c.mo45apply(obj)) {
                            try {
                                try {
                                    Objects.requireNonNull(obj2, "The iterator returned a null value");
                                    this.b.c(obj2);
                                } catch (Throwable th) {
                                    ek8.a0(th);
                                    this.o.f();
                                    onError(th);
                                    return;
                                }
                            } catch (Throwable th2) {
                                ek8.a0(th2);
                                this.o.f();
                                onError(th2);
                                return;
                            }
                        }
                        break;
                    } catch (Throwable th3) {
                        ek8.a0(th3);
                        this.o.f();
                        onError(th3);
                        return;
                    }
                }
                break;
            default:
                this.b.c(obj);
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
                this.o = bj4.a;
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
                xi4 xi4Var = this.o;
                bj4 bj4Var = bj4.a;
                if (xi4Var != bj4Var) {
                    this.o = bj4Var;
                    this.b.onError(th);
                    break;
                } else {
                    xs7.F(th);
                    break;
                }
            default:
                bw9 bw9Var = this.b;
                try {
                    Object objMo45apply = this.c.mo45apply(th);
                    if (objMo45apply != null) {
                        bw9Var.c(objMo45apply);
                        bw9Var.b();
                        break;
                    } else {
                        NullPointerException nullPointerException = new NullPointerException("The supplied value is null");
                        nullPointerException.initCause(th);
                        bw9Var.onError(nullPointerException);
                        break;
                    }
                } catch (Throwable th2) {
                    ek8.a0(th2);
                    bw9Var.onError(new CompositeException(th, th2));
                }
        }
    }
}

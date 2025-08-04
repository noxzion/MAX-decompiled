package defpackage;

import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class bx7 extends AtomicReference implements wx7, xi4 {
    public final /* synthetic */ int a = 0;
    public final Object b;
    public final Object c;
    public Object o;

    public bx7(of3 of3Var, of3 of3Var2, j6 j6Var) {
        this.b = of3Var;
        this.c = of3Var2;
        this.o = j6Var;
    }

    @Override // defpackage.wx7
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                lazySet(bj4.a);
                try {
                    ((of3) this.b).accept(obj);
                    break;
                } catch (Throwable th) {
                    ek8.a0(th);
                    xs7.F(th);
                }
            default:
                try {
                    Object objMo45apply = ((j26) this.c).mo45apply(obj);
                    Objects.requireNonNull(objMo45apply, "The mapper returned a null MaybeSource");
                    ay7 ay7Var = (ay7) objMo45apply;
                    if (!h()) {
                        ay7Var.a(new mb1(15, this));
                        break;
                    }
                } catch (Throwable th2) {
                    ek8.a0(th2);
                    ((wx7) this.b).onError(th2);
                    return;
                }
                break;
        }
    }

    @Override // defpackage.wx7
    public final void b() {
        switch (this.a) {
            case 0:
                lazySet(bj4.a);
                try {
                    ((j6) this.o).run();
                    break;
                } catch (Throwable th) {
                    ek8.a0(th);
                    xs7.F(th);
                    return;
                }
            default:
                ((wx7) this.b).b();
                break;
        }
    }

    @Override // defpackage.wx7
    public final void d(xi4 xi4Var) {
        switch (this.a) {
            case 0:
                bj4.e(this, xi4Var);
                break;
            default:
                if (bj4.g((xi4) this.o, xi4Var)) {
                    this.o = xi4Var;
                    ((wx7) this.b).d(this);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.xi4
    public final void f() {
        switch (this.a) {
            case 0:
                bj4.a(this);
                break;
            default:
                bj4.a(this);
                ((xi4) this.o).f();
                break;
        }
    }

    @Override // defpackage.xi4
    public final boolean h() {
        switch (this.a) {
        }
        return bj4.b((xi4) get());
    }

    @Override // defpackage.wx7
    public final void onError(Throwable th) {
        switch (this.a) {
            case 0:
                lazySet(bj4.a);
                try {
                    ((of3) this.c).accept(th);
                    break;
                } catch (Throwable th2) {
                    ek8.a0(th2);
                    xs7.F(new CompositeException(th, th2));
                    return;
                }
            default:
                ((wx7) this.b).onError(th);
                break;
        }
    }

    public bx7(wx7 wx7Var, j26 j26Var) {
        this.b = wx7Var;
        this.c = j26Var;
    }
}

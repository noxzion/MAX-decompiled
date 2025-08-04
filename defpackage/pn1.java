package defpackage;

import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class pn1 extends AtomicReference implements g73, xi4, zhd, wx7, bw9 {
    public final /* synthetic */ int a;
    public final Object b;
    public Object c;

    public /* synthetic */ pn1(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.zhd
    public void a(Object obj) {
        switch (this.a) {
            case 2:
                lazySet(bj4.a);
                try {
                    ((of3) this.b).accept(obj);
                    break;
                } catch (Throwable th) {
                    ek8.a0(th);
                    xs7.F(th);
                    return;
                }
            case 3:
                ((wx7) this.c).a(obj);
                break;
            case 4:
                ((wx7) this.b).a(obj);
                break;
            case 5:
            default:
                try {
                    Object objMo45apply = ((j26) this.c).mo45apply(obj);
                    Objects.requireNonNull(objMo45apply, "The mapper returned a null CompletableSource");
                    v63 v63Var = (v63) objMo45apply;
                    if (!h()) {
                        v63Var.i(this);
                        break;
                    }
                } catch (Throwable th2) {
                    ek8.a0(th2);
                    onError(th2);
                    return;
                }
                break;
            case 6:
                ((zhd) this.b).a(obj);
                break;
        }
    }

    @Override // defpackage.g73, defpackage.bw9
    public void b() {
        switch (this.a) {
            case 0:
                try {
                    ((j6) this.c).run();
                } catch (Throwable th) {
                    ek8.a0(th);
                    xs7.F(th);
                }
                lazySet(bj4.a);
                break;
            case 1:
                ((v63) this.c).i(new nu7(this, (g73) this.b));
                break;
            case 2:
            default:
                ((g73) this.b).b();
                break;
            case 3:
                ((wx7) this.c).b();
                break;
            case 4:
                xi4 xi4Var = (xi4) get();
                if (xi4Var != bj4.a && compareAndSet(xi4Var, null)) {
                    ((ay7) this.c).a(new afc((wx7) this.b, this));
                    break;
                }
                break;
            case 5:
                ((bw9) this.b).b();
                break;
        }
    }

    @Override // defpackage.bw9
    public void c(Object obj) {
        ((bw9) this.b).c(obj);
    }

    @Override // defpackage.g73, defpackage.zhd
    public final void d(xi4 xi4Var) {
        switch (this.a) {
            case 0:
                bj4.e(this, xi4Var);
                break;
            case 1:
                if (bj4.e(this, xi4Var)) {
                    ((g73) this.b).d(this);
                    break;
                }
                break;
            case 2:
                bj4.e(this, xi4Var);
                break;
            case 3:
                bj4.e(this, xi4Var);
                break;
            case 4:
                if (bj4.e(this, xi4Var)) {
                    ((wx7) this.b).d(this);
                    break;
                }
                break;
            case 5:
                bj4.e((AtomicReference) this.c, xi4Var);
                break;
            case 6:
                if (bj4.g((xi4) this.c, xi4Var)) {
                    this.c = xi4Var;
                    ((zhd) this.b).d(this);
                    break;
                }
                break;
            default:
                bj4.c(this, xi4Var);
                break;
        }
    }

    @Override // defpackage.xi4
    public final void f() {
        switch (this.a) {
            case 0:
                bj4.a(this);
                break;
            case 1:
                bj4.a(this);
                break;
            case 2:
                bj4.a(this);
                break;
            case 3:
                bj4.a(this);
                bw1 bw1Var = (bw1) this.b;
                bw1Var.getClass();
                bj4.a(bw1Var);
                break;
            case 4:
                bj4.a(this);
                break;
            case 5:
                bj4.a((AtomicReference) this.c);
                bj4.a(this);
                break;
            case 6:
                j6 j6Var = (j6) getAndSet(null);
                if (j6Var != null) {
                    try {
                        j6Var.run();
                    } catch (Throwable th) {
                        ek8.a0(th);
                        xs7.F(th);
                    }
                    ((xi4) this.c).f();
                    break;
                }
                break;
            default:
                bj4.a(this);
                break;
        }
    }

    @Override // defpackage.xi4
    public final boolean h() {
        switch (this.a) {
            case 0:
                return get() == bj4.a;
            case 1:
                return bj4.b((xi4) get());
            case 2:
                return get() == bj4.a;
            case 3:
                return bj4.b((xi4) get());
            case 4:
                return bj4.b((xi4) get());
            case 5:
                return bj4.b((xi4) get());
            case 6:
                return ((xi4) this.c).h();
            default:
                return bj4.b((xi4) get());
        }
    }

    @Override // defpackage.g73, defpackage.zhd
    public final void onError(Throwable th) {
        switch (this.a) {
            case 0:
                try {
                    ((of3) this.b).accept(th);
                } catch (Throwable th2) {
                    ek8.a0(th2);
                    xs7.F(th2);
                }
                lazySet(bj4.a);
                break;
            case 1:
                ((g73) this.b).onError(th);
                break;
            case 2:
                lazySet(bj4.a);
                try {
                    ((of3) this.c).accept(th);
                    break;
                } catch (Throwable th3) {
                    ek8.a0(th3);
                    xs7.F(new CompositeException(th, th3));
                    return;
                }
            case 3:
                ((wx7) this.c).onError(th);
                break;
            case 4:
                ((wx7) this.b).onError(th);
                break;
            case 5:
                ((bw9) this.b).onError(th);
                break;
            case 6:
                ((zhd) this.b).onError(th);
                break;
            default:
                ((g73) this.b).onError(th);
                break;
        }
    }

    public pn1(bw9 bw9Var) {
        this.a = 5;
        this.b = bw9Var;
        this.c = new AtomicReference();
    }

    public pn1(zhd zhdVar, j6 j6Var) {
        this.a = 6;
        this.b = zhdVar;
        lazySet(j6Var);
    }

    public pn1(wx7 wx7Var) {
        this.a = 3;
        this.c = wx7Var;
        this.b = new bw1(2);
    }
}

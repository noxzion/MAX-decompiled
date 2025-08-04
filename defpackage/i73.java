package defpackage;

import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.Collection;
import java.util.NoSuchElementException;
import java.util.Objects;

/* loaded from: classes.dex */
public final class i73 implements g73, xi4, wx7, bw9, zhd {
    public final /* synthetic */ int a;
    public xi4 b;
    public final Object c;
    public Object o;

    public /* synthetic */ i73(Object obj, int i, Object obj2) {
        this.a = i;
        this.c = obj;
        this.o = obj2;
    }

    @Override // defpackage.wx7
    public void a(Object obj) {
        switch (this.a) {
            case 1:
                wx7 wx7Var = (wx7) this.c;
                try {
                    Object objMo45apply = ((j26) this.o).mo45apply(obj);
                    Objects.requireNonNull(objMo45apply, "The mapper returned a null item");
                    wx7Var.a(objMo45apply);
                    break;
                } catch (Throwable th) {
                    ek8.a0(th);
                    wx7Var.onError(th);
                    return;
                }
            case 2:
                xi4 xi4Var = this.b;
                bj4 bj4Var = bj4.a;
                if (xi4Var != bj4Var) {
                    try {
                        ((zx7) this.o).b.accept(obj);
                        this.b = bj4Var;
                        ((wx7) this.c).a(obj);
                        e();
                        break;
                    } catch (Throwable th2) {
                        ek8.a0(th2);
                        g(th2);
                        return;
                    }
                }
                break;
            case 3:
                this.b = bj4.a;
                ((zhd) this.c).a(obj);
                break;
            case 4:
            case 5:
            default:
                ((zhd) this.c).a(obj);
                try {
                    ((j6) this.o).run();
                    break;
                } catch (Throwable th3) {
                    ek8.a0(th3);
                    xs7.F(th3);
                }
            case 6:
                ((zhd) this.c).a(obj);
                try {
                    ((of3) this.o).accept(obj);
                    break;
                } catch (Throwable th4) {
                    ek8.a0(th4);
                    xs7.F(th4);
                    return;
                }
        }
    }

    @Override // defpackage.g73, defpackage.bw9
    public void b() {
        switch (this.a) {
            case 0:
                g73 g73Var = (g73) this.c;
                j73 j73Var = (j73) this.o;
                if (this.b != bj4.a) {
                    try {
                        j73Var.o.run();
                        j73Var.X.run();
                        g73Var.b();
                        try {
                            j73Var.Y.run();
                            break;
                        } catch (Throwable th) {
                            ek8.a0(th);
                            xs7.F(th);
                            return;
                        }
                    } catch (Throwable th2) {
                        ek8.a0(th2);
                        g73Var.onError(th2);
                        return;
                    }
                }
                break;
            case 1:
                ((wx7) this.c).b();
                break;
            case 2:
                xi4 xi4Var = this.b;
                bj4 bj4Var = bj4.a;
                if (xi4Var != bj4Var) {
                    try {
                        ((zx7) this.o).o.run();
                        this.b = bj4Var;
                        ((wx7) this.c).b();
                        e();
                        break;
                    } catch (Throwable th3) {
                        ek8.a0(th3);
                        g(th3);
                        return;
                    }
                }
                break;
            case 3:
                this.b = bj4.a;
                zhd zhdVar = (zhd) this.c;
                Object obj = this.o;
                if (obj == null) {
                    zhdVar.onError(new NoSuchElementException("The MaybeSource is empty"));
                    break;
                } else {
                    zhdVar.a(obj);
                    break;
                }
            case 4:
                Collection collection = (Collection) this.o;
                this.o = null;
                bw9 bw9Var = (bw9) this.c;
                bw9Var.c(collection);
                bw9Var.b();
                break;
            default:
                Collection collection2 = (Collection) this.o;
                this.o = null;
                ((zhd) this.c).a(collection2);
                break;
        }
    }

    @Override // defpackage.bw9
    public void c(Object obj) {
        switch (this.a) {
            case 4:
                ((Collection) this.o).add(obj);
                break;
            default:
                ((Collection) this.o).add(obj);
                break;
        }
    }

    @Override // defpackage.g73, defpackage.zhd
    public final void d(xi4 xi4Var) {
        switch (this.a) {
            case 0:
                g73 g73Var = (g73) this.c;
                try {
                    ((j73) this.o).b.accept(xi4Var);
                    if (bj4.g(this.b, xi4Var)) {
                        this.b = xi4Var;
                        g73Var.d(this);
                        break;
                    }
                } catch (Throwable th) {
                    ek8.a0(th);
                    xi4Var.f();
                    this.b = bj4.a;
                    g73Var.d(cw4.a);
                    g73Var.onError(th);
                    return;
                }
                break;
            case 1:
                if (bj4.g(this.b, xi4Var)) {
                    this.b = xi4Var;
                    ((wx7) this.c).d(this);
                    break;
                }
                break;
            case 2:
                wx7 wx7Var = (wx7) this.c;
                if (bj4.g(this.b, xi4Var)) {
                    try {
                        ((zx7) this.o).getClass();
                        this.b = xi4Var;
                        wx7Var.d(this);
                        break;
                    } catch (Throwable th2) {
                        ek8.a0(th2);
                        xi4Var.f();
                        this.b = bj4.a;
                        wx7Var.d(cw4.a);
                        wx7Var.onError(th2);
                        return;
                    }
                }
                break;
            case 3:
                if (bj4.g(this.b, xi4Var)) {
                    this.b = xi4Var;
                    ((zhd) this.c).d(this);
                    break;
                }
                break;
            case 4:
                if (bj4.g(this.b, xi4Var)) {
                    this.b = xi4Var;
                    ((bw9) this.c).d(this);
                    break;
                }
                break;
            case 5:
                if (bj4.g(this.b, xi4Var)) {
                    this.b = xi4Var;
                    ((zhd) this.c).d(this);
                    break;
                }
                break;
            case 6:
                if (bj4.g(this.b, xi4Var)) {
                    this.b = xi4Var;
                    ((zhd) this.c).d(this);
                    break;
                }
                break;
            default:
                if (bj4.g(this.b, xi4Var)) {
                    this.b = xi4Var;
                    ((zhd) this.c).d(this);
                    break;
                }
                break;
        }
    }

    public void e() {
        try {
            ((zx7) this.o).getClass();
        } catch (Throwable th) {
            ek8.a0(th);
            xs7.F(th);
        }
    }

    @Override // defpackage.xi4
    public final void f() {
        switch (this.a) {
            case 0:
                try {
                    ((j73) this.o).Z.run();
                } catch (Throwable th) {
                    ek8.a0(th);
                    xs7.F(th);
                }
                this.b.f();
                break;
            case 1:
                xi4 xi4Var = this.b;
                this.b = bj4.a;
                xi4Var.f();
                break;
            case 2:
                try {
                    ((zx7) this.o).getClass();
                } catch (Throwable th2) {
                    ek8.a0(th2);
                    xs7.F(th2);
                }
                this.b.f();
                this.b = bj4.a;
                break;
            case 3:
                this.b.f();
                this.b = bj4.a;
                break;
            case 4:
                this.b.f();
                break;
            case 5:
                this.b.f();
                break;
            case 6:
                this.b.f();
                break;
            default:
                this.b.f();
                break;
        }
    }

    public void g(Throwable th) {
        try {
            ((zx7) this.o).c.accept(th);
        } catch (Throwable th2) {
            ek8.a0(th2);
            th = new CompositeException(th, th2);
        }
        this.b = bj4.a;
        ((wx7) this.c).onError(th);
        e();
    }

    @Override // defpackage.xi4
    public final boolean h() {
        switch (this.a) {
        }
        return this.b.h();
    }

    @Override // defpackage.g73, defpackage.zhd
    public final void onError(Throwable th) {
        switch (this.a) {
            case 0:
                j73 j73Var = (j73) this.o;
                if (this.b == bj4.a) {
                    xs7.F(th);
                    break;
                } else {
                    try {
                        j73Var.c.accept(th);
                        j73Var.X.run();
                    } catch (Throwable th2) {
                        ek8.a0(th2);
                        th = new CompositeException(th, th2);
                    }
                    ((g73) this.c).onError(th);
                    try {
                        j73Var.Y.run();
                        break;
                    } catch (Throwable th3) {
                        ek8.a0(th3);
                        xs7.F(th3);
                        return;
                    }
                }
            case 1:
                ((wx7) this.c).onError(th);
                break;
            case 2:
                if (this.b != bj4.a) {
                    g(th);
                    break;
                } else {
                    xs7.F(th);
                    break;
                }
            case 3:
                this.b = bj4.a;
                ((zhd) this.c).onError(th);
                break;
            case 4:
                this.o = null;
                ((bw9) this.c).onError(th);
                break;
            case 5:
                this.o = null;
                ((zhd) this.c).onError(th);
                break;
            case 6:
                ((zhd) this.c).onError(th);
                break;
            default:
                ((zhd) this.c).onError(th);
                try {
                    ((j6) this.o).run();
                    break;
                } catch (Throwable th4) {
                    ek8.a0(th4);
                    xs7.F(th4);
                }
        }
    }

    public i73(j73 j73Var, g73 g73Var) {
        this.a = 0;
        this.o = j73Var;
        this.c = g73Var;
    }
}

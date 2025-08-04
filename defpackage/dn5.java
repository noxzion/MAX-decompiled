package defpackage;

import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class dn5 implements ko5, xi4 {
    public boolean X;
    public Object Y;
    public final /* synthetic */ int a = 1;
    public final zhd b;
    public final Object c;
    public d1e o;

    public dn5(zhd zhdVar, Object obj) {
        this.b = zhdVar;
        this.c = obj;
    }

    @Override // defpackage.b1e
    public final void b() {
        switch (this.a) {
            case 0:
                if (!this.X) {
                    this.X = true;
                    this.o = f1e.a;
                    this.b.a(this.c);
                    break;
                }
                break;
            default:
                if (!this.X) {
                    this.X = true;
                    this.o = f1e.a;
                    Object obj = this.Y;
                    this.Y = null;
                    if (obj == null) {
                        obj = this.c;
                    }
                    zhd zhdVar = this.b;
                    if (obj == null) {
                        zhdVar.onError(new NoSuchElementException());
                        break;
                    } else {
                        zhdVar.a(obj);
                        break;
                    }
                }
                break;
        }
    }

    @Override // defpackage.b1e
    public final void c(Object obj) {
        switch (this.a) {
            case 0:
                if (!this.X) {
                    try {
                        ((lk0) this.Y).accept(this.c, obj);
                        break;
                    } catch (Throwable th) {
                        ek8.a0(th);
                        this.o.cancel();
                        onError(th);
                        return;
                    }
                }
                break;
            default:
                if (!this.X) {
                    if (this.Y == null) {
                        this.Y = obj;
                        break;
                    } else {
                        this.X = true;
                        this.o.cancel();
                        this.o = f1e.a;
                        this.b.onError(new IllegalArgumentException("Sequence contains more than one element!"));
                        break;
                    }
                }
                break;
        }
    }

    @Override // defpackage.b1e
    public final void e(d1e d1eVar) {
        switch (this.a) {
            case 0:
                if (f1e.e(this.o, d1eVar)) {
                    this.o = d1eVar;
                    this.b.d(this);
                    d1eVar.i(Long.MAX_VALUE);
                    break;
                }
                break;
            default:
                if (f1e.e(this.o, d1eVar)) {
                    this.o = d1eVar;
                    this.b.d(this);
                    d1eVar.i(Long.MAX_VALUE);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.xi4
    public final void f() {
        switch (this.a) {
            case 0:
                this.o.cancel();
                this.o = f1e.a;
                break;
            default:
                this.o.cancel();
                this.o = f1e.a;
                break;
        }
    }

    @Override // defpackage.xi4
    public final boolean h() {
        switch (this.a) {
            case 0:
                if (this.o == f1e.a) {
                }
                break;
            default:
                if (this.o == f1e.a) {
                }
                break;
        }
        return false;
    }

    @Override // defpackage.b1e
    public final void onError(Throwable th) {
        switch (this.a) {
            case 0:
                if (!this.X) {
                    this.X = true;
                    this.o = f1e.a;
                    this.b.onError(th);
                    break;
                } else {
                    xs7.F(th);
                    break;
                }
            default:
                if (!this.X) {
                    this.X = true;
                    this.o = f1e.a;
                    this.b.onError(th);
                    break;
                } else {
                    xs7.F(th);
                    break;
                }
        }
    }

    public dn5(zhd zhdVar, Object obj, lk0 lk0Var) {
        this.b = zhdVar;
        this.Y = lk0Var;
        this.c = obj;
    }
}

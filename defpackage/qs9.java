package defpackage;

import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class qs9 implements bw9, xi4 {
    public Object X;
    public final /* synthetic */ int a = 1;
    public final zhd b;
    public xi4 c;
    public boolean o;

    public qs9(zhd zhdVar) {
        this.b = zhdVar;
    }

    @Override // defpackage.bw9
    public final void b() {
        switch (this.a) {
            case 0:
                if (!this.o) {
                    this.o = true;
                    this.b.a(Boolean.FALSE);
                    break;
                }
                break;
            default:
                if (!this.o) {
                    this.o = true;
                    Object obj = this.X;
                    this.X = null;
                    if (obj == null) {
                        obj = null;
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

    @Override // defpackage.bw9
    public final void c(Object obj) {
        switch (this.a) {
            case 0:
                if (!this.o) {
                    try {
                        if (((v1b) this.X).test(obj)) {
                            this.o = true;
                            this.c.f();
                            this.b.a(Boolean.TRUE);
                            break;
                        }
                    } catch (Throwable th) {
                        ek8.a0(th);
                        this.c.f();
                        onError(th);
                        return;
                    }
                }
                break;
            default:
                if (!this.o) {
                    if (this.X == null) {
                        this.X = obj;
                        break;
                    } else {
                        this.o = true;
                        this.c.f();
                        this.b.onError(new IllegalArgumentException("Sequence contains more than one element!"));
                        break;
                    }
                }
                break;
        }
    }

    @Override // defpackage.bw9
    public final void d(xi4 xi4Var) {
        switch (this.a) {
            case 0:
                if (bj4.g(this.c, xi4Var)) {
                    this.c = xi4Var;
                    this.b.d(this);
                    break;
                }
                break;
            default:
                if (bj4.g(this.c, xi4Var)) {
                    this.c = xi4Var;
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
                this.c.f();
                break;
            default:
                this.c.f();
                break;
        }
    }

    @Override // defpackage.xi4
    public final boolean h() {
        switch (this.a) {
        }
        return this.c.h();
    }

    @Override // defpackage.bw9
    public final void onError(Throwable th) {
        switch (this.a) {
            case 0:
                if (!this.o) {
                    this.o = true;
                    this.b.onError(th);
                    break;
                } else {
                    xs7.F(th);
                    break;
                }
            default:
                if (!this.o) {
                    this.o = true;
                    this.b.onError(th);
                    break;
                } else {
                    xs7.F(th);
                    break;
                }
        }
    }

    public qs9(zhd zhdVar, v1b v1bVar) {
        this.b = zhdVar;
        this.X = v1bVar;
    }
}

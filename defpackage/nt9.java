package defpackage;

import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class nt9 implements bw9, xi4 {
    public boolean X;
    public final Object Y;
    public final /* synthetic */ int a;
    public final long b;
    public xi4 c;
    public long o;

    public /* synthetic */ nt9(Object obj, long j, int i) {
        this.a = i;
        this.Y = obj;
        this.b = j;
    }

    @Override // defpackage.bw9
    public final void b() {
        switch (this.a) {
            case 0:
                if (!this.X) {
                    this.X = true;
                    ((wx7) this.Y).b();
                    break;
                }
                break;
            default:
                if (!this.X) {
                    this.X = true;
                    ((zhd) this.Y).onError(new NoSuchElementException());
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
                    long j = this.o;
                    if (j != this.b) {
                        this.o = j + 1;
                        break;
                    } else {
                        this.X = true;
                        this.c.f();
                        ((wx7) this.Y).a(obj);
                        break;
                    }
                }
                break;
            default:
                if (!this.X) {
                    long j2 = this.o;
                    if (j2 != this.b) {
                        this.o = j2 + 1;
                        break;
                    } else {
                        this.X = true;
                        this.c.f();
                        ((zhd) this.Y).a(obj);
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
                    ((wx7) this.Y).d(this);
                    break;
                }
                break;
            default:
                if (bj4.g(this.c, xi4Var)) {
                    this.c = xi4Var;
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
                if (!this.X) {
                    this.X = true;
                    ((wx7) this.Y).onError(th);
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

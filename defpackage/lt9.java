package defpackage;

import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class lt9 implements bw9, xi4 {
    public xi4 X;
    public long Y;
    public boolean Z;
    public final bw9 a;
    public final long b;
    public final Object c;
    public final boolean o;

    public lt9(bw9 bw9Var, long j, Object obj, boolean z) {
        this.a = bw9Var;
        this.b = j;
        this.c = obj;
        this.o = z;
    }

    @Override // defpackage.bw9
    public final void b() {
        if (this.Z) {
            return;
        }
        this.Z = true;
        bw9 bw9Var = this.a;
        Object obj = this.c;
        if (obj == null && this.o) {
            bw9Var.onError(new NoSuchElementException());
            return;
        }
        if (obj != null) {
            bw9Var.c(obj);
        }
        bw9Var.b();
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        if (this.Z) {
            return;
        }
        long j = this.Y;
        if (j != this.b) {
            this.Y = j + 1;
            return;
        }
        this.Z = true;
        this.X.f();
        bw9 bw9Var = this.a;
        bw9Var.c(obj);
        bw9Var.b();
    }

    @Override // defpackage.bw9
    public final void d(xi4 xi4Var) {
        if (bj4.g(this.X, xi4Var)) {
            this.X = xi4Var;
            this.a.d(this);
        }
    }

    @Override // defpackage.xi4
    public final void f() {
        this.X.f();
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.X.h();
    }

    @Override // defpackage.bw9
    public final void onError(Throwable th) {
        if (this.Z) {
            xs7.F(th);
        } else {
            this.Z = true;
            this.a.onError(th);
        }
    }
}

package defpackage;

/* loaded from: classes.dex */
public final class zyc implements bw9, xi4 {
    public volatile boolean X;
    public final bw9 a;
    public xi4 b;
    public boolean c;
    public jn o;

    public zyc(bw9 bw9Var) {
        this.a = bw9Var;
    }

    @Override // defpackage.bw9
    public final void b() {
        if (this.X) {
            return;
        }
        synchronized (this) {
            try {
                if (this.X) {
                    return;
                }
                if (!this.c) {
                    this.X = true;
                    this.c = true;
                    this.a.b();
                } else {
                    jn jnVar = this.o;
                    if (jnVar == null) {
                        jnVar = new jn(1, (byte) 0);
                        this.o = jnVar;
                    }
                    jnVar.d(ap9.a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        Object[] objArr;
        if (this.X) {
            return;
        }
        if (obj == null) {
            this.b.f();
            onError(i15.b("onNext called with a null value."));
            return;
        }
        synchronized (this) {
            try {
                if (this.X) {
                    return;
                }
                if (this.c) {
                    jn jnVar = this.o;
                    if (jnVar == null) {
                        jnVar = new jn(1, (byte) 0);
                        this.o = jnVar;
                    }
                    jnVar.d(obj);
                    return;
                }
                this.c = true;
                this.a.c(obj);
                while (true) {
                    synchronized (this) {
                        try {
                            jn jnVar2 = this.o;
                            if (jnVar2 == null) {
                                this.c = false;
                                return;
                            }
                            this.o = null;
                            bw9 bw9Var = this.a;
                            for (Object[] objArr2 = (Object[]) jnVar2.c; objArr2 != null; objArr2 = objArr2[4]) {
                                for (int i = 0; i < 4 && (objArr = objArr2[i]) != null; i++) {
                                    if (ap9.b(bw9Var, objArr)) {
                                        return;
                                    }
                                }
                            }
                        } finally {
                        }
                    }
                }
            } finally {
            }
        }
    }

    @Override // defpackage.bw9
    public final void d(xi4 xi4Var) {
        if (bj4.g(this.b, xi4Var)) {
            this.b = xi4Var;
            this.a.d(this);
        }
    }

    @Override // defpackage.xi4
    public final void f() {
        this.X = true;
        this.b.f();
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.b.h();
    }

    @Override // defpackage.bw9
    public final void onError(Throwable th) {
        if (this.X) {
            xs7.F(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z = true;
                if (!this.X) {
                    if (this.c) {
                        this.X = true;
                        jn jnVar = this.o;
                        if (jnVar == null) {
                            jnVar = new jn(1, (byte) 0);
                            this.o = jnVar;
                        }
                        ((Object[]) jnVar.c)[0] = new yo9(th);
                        return;
                    }
                    this.X = true;
                    this.c = true;
                    z = false;
                }
                if (z) {
                    xs7.F(th);
                } else {
                    this.a.onError(th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}

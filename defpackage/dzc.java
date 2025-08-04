package defpackage;

/* loaded from: classes.dex */
public final class dzc implements ko5, d1e {
    public volatile boolean X;
    public final b1e a;
    public d1e b;
    public boolean c;
    public jn o;

    public dzc(b1e b1eVar) {
        this.a = b1eVar;
    }

    @Override // defpackage.b1e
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

    @Override // defpackage.b1e
    public final void c(Object obj) {
        jn jnVar;
        if (this.X) {
            return;
        }
        if (obj == null) {
            this.b.cancel();
            onError(i15.b("onNext called with a null value."));
            return;
        }
        synchronized (this) {
            try {
                if (this.X) {
                    return;
                }
                if (this.c) {
                    jn jnVar2 = this.o;
                    if (jnVar2 == null) {
                        jnVar2 = new jn(1, (byte) 0);
                        this.o = jnVar2;
                    }
                    jnVar2.d(obj);
                    return;
                }
                this.c = true;
                this.a.c(obj);
                do {
                    synchronized (this) {
                        try {
                            jnVar = this.o;
                            if (jnVar == null) {
                                this.c = false;
                                return;
                            }
                            this.o = null;
                        } finally {
                        }
                    }
                } while (!jnVar.b(this.a));
            } finally {
            }
        }
    }

    @Override // defpackage.d1e
    public final void cancel() {
        this.b.cancel();
    }

    @Override // defpackage.b1e
    public final void e(d1e d1eVar) {
        if (f1e.e(this.b, d1eVar)) {
            this.b = d1eVar;
            this.a.e(this);
        }
    }

    @Override // defpackage.d1e
    public final void i(long j) {
        this.b.i(j);
    }

    @Override // defpackage.b1e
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

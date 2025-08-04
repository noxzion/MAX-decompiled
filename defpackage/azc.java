package defpackage;

/* loaded from: classes.dex */
public final class azc extends zn5 {
    public volatile boolean X;
    public final zn5 b;
    public boolean c;
    public jn o;

    public azc(hue hueVar) {
        this.b = hueVar;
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
                this.X = true;
                if (!this.c) {
                    this.c = true;
                    this.b.b();
                    return;
                }
                jn jnVar = this.o;
                if (jnVar == null) {
                    jnVar = new jn(1, (byte) 0);
                    this.o = jnVar;
                }
                jnVar.d(ap9.a);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.b1e
    public final void c(Object obj) {
        if (this.X) {
            return;
        }
        synchronized (this) {
            try {
                if (this.X) {
                    return;
                }
                if (!this.c) {
                    this.c = true;
                    this.b.c(obj);
                    h();
                } else {
                    jn jnVar = this.o;
                    if (jnVar == null) {
                        jnVar = new jn(1, (byte) 0);
                        this.o = jnVar;
                    }
                    jnVar.d(obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.b1e
    public final void e(d1e d1eVar) {
        boolean z = true;
        if (!this.X) {
            synchronized (this) {
                try {
                    if (!this.X) {
                        if (this.c) {
                            jn jnVar = this.o;
                            if (jnVar == null) {
                                jnVar = new jn(1, (byte) 0);
                                this.o = jnVar;
                            }
                            jnVar.d(new zo9(d1eVar));
                            return;
                        }
                        this.c = true;
                        z = false;
                    }
                } finally {
                }
            }
        }
        if (z) {
            d1eVar.cancel();
        } else {
            this.b.e(d1eVar);
            h();
        }
    }

    @Override // defpackage.an5
    public final void g(b1e b1eVar) {
        this.b.f(b1eVar);
    }

    public final void h() {
        jn jnVar;
        while (true) {
            synchronized (this) {
                try {
                    jnVar = this.o;
                    if (jnVar == null) {
                        this.c = false;
                        return;
                    }
                    this.o = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            jnVar.b(this.b);
        }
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
                    this.X = true;
                    if (this.c) {
                        jn jnVar = this.o;
                        if (jnVar == null) {
                            jnVar = new jn(1, (byte) 0);
                            this.o = jnVar;
                        }
                        ((Object[]) jnVar.c)[0] = new yo9(th);
                        return;
                    }
                    this.c = true;
                    z = false;
                }
                if (z) {
                    xs7.F(th);
                } else {
                    this.b.onError(th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}

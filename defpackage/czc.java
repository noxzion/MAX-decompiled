package defpackage;

/* loaded from: classes.dex */
public final class czc extends tc3 implements er {
    public final tc3 a;
    public boolean b;
    public jn c;
    public volatile boolean o;

    public czc(ajb ajbVar) {
        this.a = ajbVar;
    }

    @Override // defpackage.bw9
    public final void b() {
        if (this.o) {
            return;
        }
        synchronized (this) {
            try {
                if (this.o) {
                    return;
                }
                this.o = true;
                if (!this.b) {
                    this.b = true;
                    this.a.b();
                    return;
                }
                jn jnVar = this.c;
                if (jnVar == null) {
                    jnVar = new jn(1, (byte) 0);
                    this.c = jnVar;
                }
                jnVar.d(ap9.a);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        if (this.o) {
            return;
        }
        synchronized (this) {
            try {
                if (this.o) {
                    return;
                }
                if (!this.b) {
                    this.b = true;
                    this.a.c(obj);
                    z();
                } else {
                    jn jnVar = this.c;
                    if (jnVar == null) {
                        jnVar = new jn(1, (byte) 0);
                        this.c = jnVar;
                    }
                    jnVar.d(obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.bw9
    public final void d(xi4 xi4Var) {
        boolean z = true;
        if (!this.o) {
            synchronized (this) {
                try {
                    if (!this.o) {
                        if (this.b) {
                            jn jnVar = this.c;
                            if (jnVar == null) {
                                jnVar = new jn(1, (byte) 0);
                                this.c = jnVar;
                            }
                            jnVar.d(new xo9(xi4Var));
                            return;
                        }
                        this.b = true;
                        z = false;
                    }
                } finally {
                }
            }
        }
        if (z) {
            xi4Var.f();
        } else {
            this.a.d(xi4Var);
            z();
        }
    }

    @Override // defpackage.bw9
    public final void onError(Throwable th) {
        if (this.o) {
            xs7.F(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z = true;
                if (!this.o) {
                    this.o = true;
                    if (this.b) {
                        jn jnVar = this.c;
                        if (jnVar == null) {
                            jnVar = new jn(1, (byte) 0);
                            this.c = jnVar;
                        }
                        ((Object[]) jnVar.c)[0] = new yo9(th);
                        return;
                    }
                    this.b = true;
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

    @Override // defpackage.ms9
    public final void q(bw9 bw9Var) {
        this.a.a(bw9Var);
    }

    @Override // defpackage.v1b
    public final boolean test(Object obj) {
        return ap9.b(this.a, obj);
    }

    public final void z() {
        jn jnVar;
        while (true) {
            synchronized (this) {
                try {
                    jnVar = this.c;
                    if (jnVar == null) {
                        this.b = false;
                        return;
                    }
                    this.c = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            jnVar.q(this);
        }
    }
}

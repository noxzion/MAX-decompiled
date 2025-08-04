package defpackage;

/* loaded from: classes.dex */
public final class wnc implements aq6 {
    public final aq6 a;
    public final Object b = new Object();
    public boolean c;
    public cs1 d;

    public wnc(aq6 aq6Var) {
        this.a = aq6Var;
    }

    @Override // defpackage.aq6
    public final void a(long j, cs1 cs1Var) {
        jue jueVar;
        synchronized (this.b) {
            this.c = true;
            this.d = cs1Var;
        }
        aq6 aq6Var = this.a;
        if (aq6Var != null) {
            aq6Var.a(j, new cs1(1, this));
            jueVar = jue.a;
        } else {
            jueVar = null;
        }
        if (jueVar == null) {
            c();
        }
    }

    public final void b() {
        aq6 aq6Var;
        synchronized (this.b) {
            try {
                if (this.c && (aq6Var = this.a) != null) {
                    aq6Var.clear();
                }
                this.c = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        synchronized (this.b) {
            try {
                cs1 cs1Var = this.d;
                if (cs1Var != null) {
                    cs1Var.a();
                }
                this.d = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.aq6
    public final void clear() {
        b();
    }
}

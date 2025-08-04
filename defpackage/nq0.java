package defpackage;

/* loaded from: classes2.dex */
public final class nq0 extends dl {
    public final mq0 b;
    public final oq0 c;

    public nq0(mq0 mq0Var, oq0 oq0Var) {
        super(mq0Var.a);
        this.b = mq0Var;
        this.c = oq0Var;
    }

    @Override // defpackage.dl
    public final boolean a() {
        this.b.getClass();
        return this.c.canRepeat();
    }

    @Override // defpackage.dl
    public final boolean b() {
        return this.c.isSupplied();
    }

    @Override // defpackage.dl
    public final boolean c() {
        this.b.getClass();
        return this.c.shouldPost();
    }

    @Override // defpackage.dl
    public final void d(t67 t67Var) {
        oq0 oq0Var = this.c;
        if (oq0Var.shouldSkipParam()) {
            t67Var.getClass();
        } else {
            t67Var.g0(this.b.a);
            oq0Var.write(t67Var);
        }
    }

    public final String toString() {
        return this.a + " = " + this.c;
    }
}

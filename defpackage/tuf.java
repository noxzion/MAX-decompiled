package defpackage;

/* loaded from: classes.dex */
public abstract class tuf extends v83 {
    public final zh0 k;

    public tuf(zh0 zh0Var) {
        this.k = zh0Var;
    }

    public abstract void A(vje vjeVar);

    public void B() {
        y(null, this.k);
    }

    @Override // defpackage.zh0
    public final vje h() {
        return this.k.h();
    }

    @Override // defpackage.zh0
    public final l68 i() {
        return this.k.i();
    }

    @Override // defpackage.zh0
    public final boolean j() {
        return this.k.j();
    }

    @Override // defpackage.zh0
    public final void m(cqe cqeVar) {
        this.j = cqeVar;
        this.i = oze.o(null);
        B();
    }

    @Override // defpackage.zh0
    public void t(l68 l68Var) {
        this.k.t(l68Var);
    }

    @Override // defpackage.v83
    public final se8 u(Object obj, se8 se8Var) {
        return z(se8Var);
    }

    @Override // defpackage.v83
    public final long v(long j, Object obj) {
        return j;
    }

    @Override // defpackage.v83
    public final int w(int i, Object obj) {
        return i;
    }

    @Override // defpackage.v83
    public final void x(Object obj, zh0 zh0Var, vje vjeVar) {
        A(vjeVar);
    }

    public se8 z(se8 se8Var) {
        return se8Var;
    }
}

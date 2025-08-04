package defpackage;

/* loaded from: classes2.dex */
public final class pib extends yg0 {
    public final int j;

    public pib(it4 it4Var, cd3 cd3Var, und undVar, yd3 yd3Var, int i) {
        super(it4Var, cd3Var, undVar, yd3Var);
        this.j = i;
    }

    @Override // defpackage.zz2
    public final void close() {
    }

    @Override // defpackage.zz2
    public final int d() {
        return ((Number) this.f.d.getValue()).intValue();
    }

    @Override // defpackage.zz2
    public final void g(boolean z) {
    }

    @Override // defpackage.zz2
    public final String i() {
        return this.f.a;
    }

    @Override // defpackage.zz2
    public final int j() {
        return this.j;
    }

    public final String toString() {
        return "ProxyClient{connectionHost=" + this.f + "}";
    }
}

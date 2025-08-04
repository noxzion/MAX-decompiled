package defpackage;

/* loaded from: classes2.dex */
public final class jpa {
    public final ppa a;
    public final ls4 b;
    public final ipa c;
    public final bd4 d;
    public npa e;

    public jpa(ppa ppaVar, ls4 ls4Var, ipa ipaVar, bd4 bd4Var, js4 js4Var, boolean z, boolean z2, boolean z3) {
        this.a = ppaVar;
        this.b = ls4Var;
        ls4Var.b = this;
        this.c = ipaVar;
        ppaVar.a.add(this);
        this.d = bd4Var;
        npa npaVar = new npa(false, false, false, z, z2, false, z3);
        this.e = npaVar;
        ppaVar.a(npaVar);
        bd4Var.a(ls4Var, js4Var, true);
        if (z && z2) {
            ls4Var.a.setDrawStickerEnabled(true);
            bd4Var.a(ls4Var, ls4Var.a(), false);
        }
    }
}

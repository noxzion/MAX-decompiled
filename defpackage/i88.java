package defpackage;

/* loaded from: classes.dex */
public final class i88 implements p38, hya {
    public final vd8 a;
    public final kc8 b;

    public i88(vd8 vd8Var, kc8 kc8Var) {
        this.a = vd8Var;
        this.b = kc8Var;
    }

    @Override // defpackage.hya
    public final void Y(kya kyaVar, fya fyaVar) {
        if (fyaVar.a.a(4, 5, 14, 0)) {
            this.a.f(this.b, false);
        }
    }

    @Override // defpackage.p38
    public final void e() {
        this.a.f(this.b, false);
    }

    @Override // defpackage.p38
    public final void g() {
        this.a.f(this.b, false);
    }

    @Override // defpackage.p38
    public final void onDisconnected() {
        vd8 vd8Var = this.a;
        kc8 kc8Var = this.b;
        if (vd8Var.d(kc8Var)) {
            vd8Var.g(kc8Var);
        }
        vd8Var.f(kc8Var, false);
    }

    public final void s(boolean z) {
        if (z) {
            this.a.f(this.b, false);
        }
    }
}

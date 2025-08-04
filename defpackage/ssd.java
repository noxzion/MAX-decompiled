package defpackage;

/* loaded from: classes2.dex */
public final class ssd extends oy {
    public final t97 c;
    public final t97 d;
    public final bf5 e;
    public vw f;
    public final rsd g;

    public ssd(o10 o10Var, r7e r7eVar, r7e r7eVar2, bf5 bf5Var) {
        super(o10Var);
        this.g = new rsd(this);
        this.c = r7eVar;
        this.d = r7eVar2;
        this.e = bf5Var;
    }

    @Override // defpackage.oy
    public final void a() {
        b(this.f, new Exception("cancelled"));
    }

    @Override // defpackage.oy
    public final ms9 d() {
        ms9 ms9VarD = super.d();
        if (ms9VarD != null) {
            return ms9VarD;
        }
        vw vwVar = this.f;
        if (vwVar != null) {
            return vwVar;
        }
        this.f = new vw();
        i10 i10Var = this.a.f;
        if (i10Var.j == 4) {
            kg9.a(i10Var.l, 1, true).e(this.g);
        } else {
            String str = i10Var.h;
            if (r1g.p(str)) {
                str = i10Var.b;
            }
            ((xq6) this.d.getValue()).a(str, new x3a(25, this));
        }
        return this.f;
    }
}

package defpackage;

/* loaded from: classes2.dex */
public final class hpa extends oy {
    public final t97 c;
    public vw d;

    public hpa(o10 o10Var, r7e r7eVar) {
        super(o10Var);
        this.c = r7eVar;
    }

    @Override // defpackage.oy
    public final void a() {
        b(this.d, new Throwable("cancelled"));
    }

    @Override // defpackage.oy
    public final ms9 d() {
        ms9 ms9VarD = super.d();
        if (ms9VarD != null) {
            return ms9VarD;
        }
        l7c l7cVar = new l7c();
        vw vwVar = this.d;
        l7cVar.a = vwVar;
        if (vwVar != null) {
            return vwVar;
        }
        vw vwVar2 = new vw();
        this.d = vwVar2;
        l7cVar.a = vwVar2;
        ((xq6) this.c.getValue()).a(this.a.b.a(), new mn(this, l7cVar, false, 27));
        return (ms9) l7cVar.a;
    }
}

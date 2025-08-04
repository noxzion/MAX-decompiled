package defpackage;

/* loaded from: classes2.dex */
public final class waf implements bd3 {
    public final u16 a;
    public final t97 b;
    public final hcd c;
    public final s0c o;

    public waf(t97 t97Var, u16 u16Var) {
        this.a = u16Var;
        this.b = t97Var;
        hcd hcdVarB = icd.b(0, 0, 0, 7);
        this.c = hcdVarB;
        this.o = new s0c(hcdVarB);
    }

    public final g37 a(ou3 ou3Var, hu3 hu3Var, ru3 ru3Var, i26 i26Var) {
        return xs7.D(ou3Var, hu3Var, ru3Var, new vaf(this, i26Var, null));
    }

    @Override // defpackage.bd3
    public final s0c f() {
        return this.o;
    }
}

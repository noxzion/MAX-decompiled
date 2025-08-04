package defpackage;

/* loaded from: classes2.dex */
public final class oue {
    public final ou3 a;
    public final ap3 b;
    public final pae c;
    public final t97 d;
    public final t97 e;
    public final t97 f;
    public final t97 g;
    public final grd h;
    public final t0c i;

    public oue(zqd zqdVar, ou3 ou3Var, ap3 ap3Var, pae paeVar, t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4) {
        tf3 tf3VarK;
        this.a = ou3Var;
        this.b = ap3Var;
        this.c = paeVar;
        this.d = t97Var2;
        this.e = t97Var3;
        this.f = t97Var4;
        this.g = t97Var;
        Long lValueOf = null;
        grd grdVarA = hrd.a(null);
        this.h = grdVarA;
        this.i = new t0c(grdVarA);
        i22 i22Var = (i22) zqdVar.getValue();
        if (i22Var != null && i22Var.J() && ((i22Var.A() || i22Var.O()) && (tf3VarK = i22Var.k()) != null && !tf3VarK.t())) {
            lValueOf = Long.valueOf(tf3VarK.n());
        }
        if (lValueOf != null) {
            ez3.N(ez3.J(new ck5(new ik5(ap3Var.c(lValueOf.longValue()), 2), new kbb(2, this, oue.class, "handleContact", "handleContact(Lru/ok/tamtam/contacts/Contact;)V", 4, 21), 5), ((n3a) paeVar).b()), ou3Var);
        }
    }
}

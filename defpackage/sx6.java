package defpackage;

/* loaded from: classes2.dex */
public final class sx6 extends taf implements bd3 {
    public static final /* synthetic */ k77[] y0;
    public final e3 X;
    public final l05 Y;
    public final p87 Z;
    public final /* synthetic */ waf b;
    public final String c;
    public final String o;
    public final l05 w0;
    public final q02 x0;

    static {
        hc9 hc9Var = new hc9(sx6.class, "registerJob", "getRegisterJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        y0 = new k77[]{hc9Var};
    }

    public sx6(String str, String str2, t97 t97Var) {
        waf wafVar = new waf(t97Var, new t13(28));
        this.b = wafVar;
        this.c = str;
        this.o = str2;
        this.X = hwf.t();
        this.Y = new l05(0);
        this.Z = new p87(p23.B(new cb7(), new yc(), new fk9()));
        l05 l05Var = new l05(0);
        this.w0 = l05Var;
        this.x0 = ez3.Q(l05Var, new ik5(new ik5(wafVar.o, 2), 9));
    }

    @Override // defpackage.bd3
    public final s0c f() {
        return this.b.o;
    }

    @Override // defpackage.taf
    public final void p() {
        k77[] k77VarArr = y0;
        k77 k77Var = k77VarArr[0];
        e3 e3Var = this.X;
        g37 g37Var = (g37) e3Var.T0(this, k77Var);
        if (g37Var != null) {
            g37Var.cancel(null);
        }
        e3Var.o1(this, k77VarArr[0], null);
    }

    public final void q(String str, boolean z) {
        taf.o(this.w0, (z || str.length() != 0) ? hed.a : vf6.a);
    }

    public final boolean r(int i, String str) {
        r33 r33VarA = this.Z.a(i, str);
        mge mgeVar = r33VarA != null ? (mge) o23.X(r33VarA.a) : null;
        if (mgeVar == null) {
            return true;
        }
        taf.o(this.w0, new ix6(i, mgeVar));
        return false;
    }
}

package defpackage;

/* loaded from: classes2.dex */
public final class y9d extends taf implements dc3 {
    public static final /* synthetic */ k77[] Y;
    public final l05 X;
    public final t97 b;
    public final t97 c;
    public final e3 o;

    static {
        hc9 hc9Var = new hc9(y9d.class, "codeJob", "getCodeJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        Y = new k77[]{hc9Var};
    }

    public y9d() {
        y8d y8dVar = y8d.a;
        t97 t97VarB = y8dVar.b();
        r7e r7eVarD = y8dVar.getAccessor().d(g15.class);
        this.b = t97VarB;
        this.c = r7eVarD;
        this.o = hwf.t();
        this.X = new l05(0);
    }

    @Override // defpackage.dc3
    public final void d(String str) {
        qod qodVarD = xs7.D(this.a, ((n3a) ((pae) this.b.getValue())).a().plus(new qj((g15) this.c.getValue())), ru3.b, new x9d(str, this, null));
        this.o.o1(this, Y[0], qodVarD);
    }
}

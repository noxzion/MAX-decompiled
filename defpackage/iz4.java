package defpackage;

/* loaded from: classes2.dex */
public final class iz4 extends taf implements dc3 {
    public static final /* synthetic */ k77[] y0;
    public final l05 X;
    public final l05 Y;
    public final l05 Z;
    public final t97 b;
    public final t97 c;
    public final t97 o;
    public final e3 w0;
    public boolean x0;

    static {
        hc9 hc9Var = new hc9(iz4.class, "codeJob", "getCodeJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        y0 = new k77[]{hc9Var};
    }

    public iz4() {
        y8d y8dVar = y8d.a;
        r7e r7eVarD = y8dVar.getAccessor().d(f03.class);
        t97 t97VarB = y8dVar.b();
        r7e r7eVarD2 = y8dVar.getAccessor().d(g15.class);
        this.b = r7eVarD;
        this.c = t97VarB;
        this.o = r7eVarD2;
        this.X = new l05(0);
        this.Y = new l05(0);
        this.Z = new l05(0);
        this.w0 = hwf.t();
    }

    @Override // defpackage.dc3
    public final void d(String str) {
        qod qodVarD = xs7.D(this.a, ((n3a) ((pae) this.c.getValue())).a().plus(new qj((g15) this.o.getValue())), ru3.b, new hz4(this, str, null));
        this.w0.o1(this, y0[0], qodVarD);
    }
}

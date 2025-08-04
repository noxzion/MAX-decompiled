package defpackage;

/* loaded from: classes2.dex */
public final class c8c implements zwc, bd3 {
    public static final /* synthetic */ k77[] D0;
    public final hcd A0;
    public final s0c B0;
    public final t0c C0;
    public final t97 X;
    public final t97 Y;
    public final t97 Z;
    public final /* synthetic */ waf a;
    public z7c b;
    public final ou3 c;
    public final s16 o;
    public final t97 w0;
    public final t97 x0;
    public final t97 y0;
    public final e3 z0 = hwf.t();

    static {
        hc9 hc9Var = new hc9(c8c.class, "registerJob", "getRegisterJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        D0 = new k77[]{hc9Var};
    }

    public c8c(z7c z7cVar, ou3 ou3Var, mj9 mj9Var, r7e r7eVar, t97 t97Var, r7e r7eVar2, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5) {
        this.a = new waf(t97Var, new u1c(1));
        this.b = z7cVar;
        this.c = ou3Var;
        this.o = mj9Var;
        this.X = t97Var2;
        this.Y = r7eVar2;
        this.Z = r7eVar;
        this.w0 = t97Var3;
        this.x0 = t97Var4;
        this.y0 = t97Var5;
        hcd hcdVarA = icd.a(1, 1, 2);
        this.A0 = hcdVarA;
        this.B0 = new s0c(hcdVarA);
        this.C0 = new t0c(hrd.a(cxa.a));
    }

    @Override // defpackage.zwc
    public final void a(hwc hwcVar) {
        this.A0.g(hwcVar);
    }

    @Override // defpackage.zwc
    public final void b(jwc jwcVar) {
        g37 g37VarA = this.a.a(this.c, ((n3a) ((pae) this.X.getValue())).b(), ru3.b, new b8c(jwcVar, this, null));
        this.z0.o1(this, D0[0], g37VarA);
    }

    @Override // defpackage.zwc
    public final t0c c() {
        return this.C0;
    }

    @Override // defpackage.zwc
    public final void d(mi9 mi9Var) {
        this.A0.g(new hwc(mi9Var.a, mi9Var.b, mi9Var.c));
    }

    @Override // defpackage.zwc
    public final s0c e() {
        return this.B0;
    }

    @Override // defpackage.bd3
    public final s0c f() {
        return this.a.o;
    }

    @Override // defpackage.zwc
    public final ghe g() {
        return new ghe(utb.oneme_login_neuro_avatars_title, utb.oneme_login_neuro_avatars_description, utb.oneme_login_neuro_avatars_continue_button);
    }
}

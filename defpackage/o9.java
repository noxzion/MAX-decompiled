package defpackage;

/* loaded from: classes2.dex */
public final class o9 implements mua {
    public static final /* synthetic */ k77[] i;
    public final long a;
    public final t97 b;
    public final t97 c;
    public ou3 d;
    public final hcd e;
    public final s0c f;
    public final e3 g;
    public final boolean h;

    static {
        hc9 hc9Var = new hc9(o9.class, "processActionJob", "getProcessActionJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        i = new k77[]{hc9Var};
    }

    public o9(long j, t97 t97Var, t97 t97Var2) {
        this.a = j;
        this.b = t97Var;
        this.c = t97Var2;
        boolean z = false;
        hcd hcdVarB = icd.b(0, Integer.MAX_VALUE, 0, 5);
        this.e = hcdVarB;
        this.f = new s0c(hcdVarB);
        this.g = hwf.t();
        i22 i22Var = (i22) ((aw2) ((bv2) t97Var.getValue())).m(j).a.getValue();
        if (i22Var != null && i22Var.G()) {
            z = true;
        }
        this.h = z;
    }

    @Override // defpackage.mua
    public final void a() {
        this.d = null;
    }

    @Override // defpackage.mua
    public final void b(zta ztaVar) {
    }

    @Override // defpackage.mua
    public final void c(ou3 ou3Var) {
        this.d = ou3Var;
    }

    @Override // defpackage.mua
    public final void e(long j) {
    }
}

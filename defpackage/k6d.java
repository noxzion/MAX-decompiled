package defpackage;

/* loaded from: classes2.dex */
public final class k6d extends taf implements ny4 {
    public static final /* synthetic */ k77[] D0;
    public int A0;
    public final e3 B0;
    public final l05 C0;
    public final t97 X;
    public final t97 Y;
    public final t97 Z;
    public final ao0 b;
    public final t97 c;
    public final t97 o;
    public final t97 w0;
    public final grd x0;
    public final t0c y0;
    public Long z0;

    static {
        hc9 hc9Var = new hc9(k6d.class, "openProfileJob", "getOpenProfileJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        D0 = new k77[]{hc9Var};
    }

    public k6d(ao0 ao0Var) {
        y8d y8dVar = y8d.a;
        r7e r7eVarD = y8dVar.getAccessor().d(pk.class);
        r7e r7eVarD2 = y8dVar.getAccessor().d(ap3.class);
        r7e r7eVarD3 = y8dVar.getAccessor().d(bv2.class);
        r7e r7eVarD4 = y8dVar.getAccessor().d(kn3.class);
        r7e r7eVarD5 = y8dVar.getAccessor().d(mn3.class);
        t97 t97VarB = y8dVar.b();
        this.b = ao0Var;
        this.c = r7eVarD;
        this.o = r7eVarD2;
        this.X = r7eVarD3;
        this.Y = r7eVarD4;
        this.Z = r7eVarD5;
        this.w0 = t97VarB;
        grd grdVarA = hrd.a(iw4.a);
        this.x0 = grdVarA;
        this.y0 = new t0c(grdVarA);
        this.B0 = hwf.t();
        this.C0 = new l05(0);
        ez3.N(new ck5(new s0c(ao0Var.b), new f6d(this, r7eVarD2, null), 5), this.a);
        taf.n(this, null, null, new g6d(this, null), 3);
    }

    @Override // defpackage.ny4
    public final boolean c() {
        return false;
    }

    @Override // defpackage.ny4
    public final void l() {
        q(this.A0);
    }

    @Override // defpackage.ny4
    public final boolean m() {
        return this.A0 < Integer.MAX_VALUE;
    }

    @Override // defpackage.taf
    public final void p() {
        ao0 ao0Var = this.b;
        ((tt0) ao0Var.a.getValue()).f(ao0Var);
    }

    public final void q(int i) {
        if (this.z0 == null) {
            gy9 gy9Var = (gy9) ((pk) this.c.getValue());
            this.z0 = Long.valueOf(gy9.v(gy9Var, new ek3(((j2b) gy9Var.z()).a.n(), i)));
        }
    }
}

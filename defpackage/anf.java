package defpackage;

/* loaded from: classes2.dex */
public final class anf extends taf {
    public static final /* synthetic */ k77[] D0 = {new hc9(anf.class, "toggleBiometryJob", "getToggleBiometryJob()Lkotlinx/coroutines/Job;"), c3d.g(m7c.a, anf.class, "loadWebAppSectionsJob", "getLoadWebAppSectionsJob()Lkotlinx/coroutines/Job;")};
    public final l05 A0;
    public final e3 B0;
    public final e3 C0;
    public final String X;
    public final t97 Y;
    public final t97 Z;
    public final long b;
    public final long c;
    public final wjf o;
    public final t97 w0;
    public final grd x0;
    public final t0c y0;
    public final l05 z0;

    public anf(long j, long j2) {
        StringBuilder sbK = hr1.k(j, "webapp_biom_s_key_", "_");
        sbK.append(j2);
        wjf wjfVar = new wjf(sbK.toString(), true);
        uif uifVar = uif.a;
        r7e r7eVarD = uifVar.getAccessor().d(xff.class);
        r7e r7eVarD2 = uifVar.getAccessor().d(b96.class);
        r7e r7eVarD3 = uifVar.getAccessor().d(pae.class);
        this.b = j;
        this.c = j2;
        this.o = wjfVar;
        this.X = anf.class.getName();
        this.Y = r7eVarD;
        this.Z = r7eVarD2;
        this.w0 = r7eVarD3;
        grd grdVarA = hrd.a(new wmf("", hw4.a));
        this.x0 = grdVarA;
        this.y0 = new t0c(grdVarA);
        this.z0 = new l05(0);
        this.A0 = new l05(0);
        this.B0 = hwf.t();
        this.C0 = hwf.t();
        q();
    }

    public final void q() {
        qod qodVarD = xs7.D(this.a, ((n3a) ((pae) this.w0.getValue())).b(), ru3.b, new xmf(this, null));
        this.C0.o1(this, D0[1], qodVarD);
    }
}

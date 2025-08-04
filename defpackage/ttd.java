package defpackage;

/* loaded from: classes2.dex */
public final class ttd extends taf {
    public static final /* synthetic */ k77[] L0 = {new hc9(ttd.class, "loadStickerJob", "getLoadStickerJob()Lkotlinx/coroutines/Job;"), c3d.g(m7c.a, ttd.class, "loadChatTitleJob", "getLoadChatTitleJob()Lkotlinx/coroutines/Job;"), new hc9(ttd.class, "markFavoriteJob", "getMarkFavoriteJob()Lkotlinx/coroutines/Job;"), new hc9(ttd.class, "markStickerSetFavoriteJob", "getMarkStickerSetFavoriteJob()Lkotlinx/coroutines/Job;")};
    public final grd B0;
    public final t0c C0;
    public final grd D0;
    public final t0c E0;
    public final grd F0;
    public final t0c G0;
    public final e3 H0;
    public final e3 I0;
    public final e3 J0;
    public final e3 K0;
    public final t97 X;
    public final t97 Y;
    public final t97 Z;
    public final long b;
    public final pae c;
    public final t97 o;
    public final t97 w0;
    public final t97 x0;
    public final t97 y0;
    public final l05 z0 = new l05(0);
    public final l05 A0 = new l05(0);

    public ttd(long j, pae paeVar, t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6, t97 t97Var7) {
        this.b = j;
        this.c = paeVar;
        this.o = t97Var;
        this.X = t97Var2;
        this.Y = t97Var3;
        this.Z = t97Var4;
        this.w0 = t97Var5;
        this.x0 = t97Var6;
        this.y0 = t97Var7;
        grd grdVarA = hrd.a(null);
        this.B0 = grdVarA;
        this.C0 = new t0c(grdVarA);
        grd grdVarA2 = hrd.a("");
        this.D0 = grdVarA2;
        this.E0 = new t0c(grdVarA2);
        grd grdVarA3 = hrd.a(null);
        this.F0 = grdVarA3;
        this.G0 = new t0c(grdVarA3);
        this.H0 = hwf.t();
        this.I0 = hwf.t();
        this.J0 = hwf.t();
        this.K0 = hwf.t();
    }

    public final void q(Long l) {
        ktd ktdVar = (ktd) this.B0.getValue();
        if (ktdVar != null) {
            long j = ktdVar.b;
            if (j != 0) {
                rn1 rn1VarC = am7.c(((lud) this.X.getValue()).b(j));
                l95 l95Var = (l95) this.Z.getValue();
                l95Var.getClass();
                f00 f00Var = new f00(j, 15);
                jk0 jk0Var = l95Var.w0;
                jk0Var.getClass();
                ez3.N(ez3.J(new ck5(new v11(rn1VarC, am7.c(new au9(jk0Var, f00Var, 1)), otd.w0, 4), new ptd(this, l, null), 5), ((n3a) this.c).b()), this.a);
                return;
            }
        }
        udd.q(ttd.class.getName(), "Can't load sticker set because we haven't selected sticker or setId");
    }

    public final ktd r(osd osdVar, boolean z, Long l) {
        String str = osdVar.w0;
        if (str == null) {
            str = "";
        }
        if (str.length() == 0) {
            str = osdVar.o;
        }
        String str2 = str;
        boolean z2 = l != null && l.longValue() == osdVar.a;
        String str3 = ((kb5) ((jb5) this.y0.getValue())).v() ? osdVar.D0 : null;
        int i = osdVar.c;
        long j = osdVar.a;
        long j2 = osdVar.z0;
        return new ktd(j, j2, j2, str2, osdVar.A0, str3, osdVar.b, i, z, z2, 0L, 4672);
    }

    public final void s(long j) {
        ktd ktdVar = (ktd) this.C0.a.getValue();
        if (ktdVar == null || ktdVar.a != j) {
            qod qodVarD = xs7.D(this.a, ((n3a) this.c).b(), ru3.b, new qtd(this, j, null));
            this.H0.o1(this, L0[0], qodVarD);
        }
    }
}

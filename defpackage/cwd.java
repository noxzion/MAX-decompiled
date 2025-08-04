package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class cwd extends taf {
    public static final /* synthetic */ k77[] D0;
    public final AtomicReference A0;
    public final e3 B0;
    public qod C0;
    public final t97 X;
    public final t97 Y;
    public final grd Z;
    public final long b;
    public final pae c;
    public final t97 o;
    public final t0c w0;
    public final l05 x0;
    public final grd y0;
    public final AtomicReference z0;

    static {
        hc9 hc9Var = new hc9(cwd.class, "searchJob", "getSearchJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        D0 = new k77[]{hc9Var};
    }

    public cwd(long j, t97 t97Var, wed wedVar, t97 t97Var2, t97 t97Var3, pae paeVar) {
        this.b = j;
        this.c = paeVar;
        this.o = t97Var;
        this.X = t97Var2;
        this.Y = t97Var3;
        grd grdVarA = hrd.a(xrc.c);
        this.Z = grdVarA;
        this.w0 = new t0c(grdVarA);
        this.x0 = new l05(0);
        grd grdVarA2 = hrd.a(null);
        this.y0 = grdVarA2;
        this.z0 = new AtomicReference(hw4.a);
        this.A0 = new AtomicReference(new xvd((String) null, 3));
        this.B0 = hwf.t();
        ez3.N(ez3.J(new ck5(ez3.e0(new w09(am7.c(((zsd) wedVar.a.getValue()).l), wedVar, 8), 1), new wvd(this, null), 5), ((n3a) paeVar).b()), this.a);
        ez3.N(new ck5(ez3.x(new nl5(grdVarA2, 0), 200L), new kbb(2, this, cwd.class, "searchStickersByQuery", "searchStickersByQuery(Ljava/lang/String;)V", 4, 12), 5), this.a);
    }

    public static final ktd q(cwd cwdVar, osd osdVar) {
        cwdVar.getClass();
        long j = osdVar.a;
        String str = osdVar.w0;
        if (r1g.p(str)) {
            str = osdVar.o;
        }
        String str2 = str;
        String str3 = ((kb5) ((jb5) cwdVar.Y.getValue())).v() ? osdVar.D0 : null;
        long j2 = osdVar.z0;
        return new ktd(j, j2, j2, str2, osdVar.A0, str3, osdVar.b, osdVar.c, false, false, 0L, 7744);
    }

    public final boolean r() {
        xvd xvdVar = (xvd) this.A0.get();
        String str = xvdVar.a;
        return (xvdVar.b == 0 || str == null || str.length() == 0 || !(((xrc) this.w0.a.getValue()).b.isEmpty() ^ true)) ? false : true;
    }
}

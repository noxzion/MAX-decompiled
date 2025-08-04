package defpackage;

import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class fa5 {
    public final nj4 a;
    public final nj4 b;
    public final nj4 c;
    public final nj4 d;
    public final nj4 e;
    public final nj4 f;
    public final nj4 g;
    public final n83 h = new n83();
    public final ajb i = new ajb();
    public final jk0 j = jk0.z(Collections.emptyList());

    public fa5(nj4 nj4Var, nj4 nj4Var2, nj4 nj4Var3, nj4 nj4Var4, nj4 nj4Var5, nj4 nj4Var6, nj4 nj4Var7) {
        this.a = nj4Var;
        this.b = nj4Var2;
        this.c = nj4Var3;
        this.d = nj4Var4;
        this.e = nj4Var5;
        this.f = nj4Var6;
        this.g = nj4Var7;
    }

    public final au9 a() {
        jk0 jk0Var = this.j;
        jk0Var.getClass();
        return new au9(new it9(jk0Var, 0), new g95(24), 3);
    }

    public final void b(long j) {
        int i = 2;
        int i2 = 5;
        udd.p("fa5", "loadFromMarker: marker=%d", Long.valueOf(j));
        aa5 aa5Var = (aa5) this.g.get();
        aa5Var.getClass();
        yhd yhdVarL = ((gy9) aa5Var.a).L(new dt(0, "FAVORITE_STICKERS", j, 50, (String) null), aa5Var.c);
        lce lceVar = aa5Var.b;
        lceVar.getClass();
        f73 f73VarK = new w63(new mhd(yhdVarL.j(new ice(lceVar, 1, 0)).h(new mb1(13, kt.class)).h(new g95(17)), new da5(this, i2), i).h(new g95(25)), i, new da5(this, 6)).k((qmc) this.d.get());
        pn1 pn1Var = new pn1(new f00(j, 22), 0, new f95(j, i2));
        f73VarK.i(pn1Var);
        this.h.a(pn1Var);
    }

    public final void c() {
        udd.q("fa5", "reloadFavoritesFromServer: ");
        ((lqc) ((f03) this.e.get())).k("user.favoritesLastSync", 0L);
        aa5 aa5Var = (aa5) this.g.get();
        aa5Var.getClass();
        udd.p("aa5", "assetsUpdate: request, sync=%d", 0L);
        f73 f73VarK = new w63(aa5Var.e.a(p23.B(una.W0, una.Y0, una.Z0, una.X0)), 0, new y63(1, new l52(aa5Var))).k(aa5Var.c);
        pn1 pn1Var = new pn1(new f00(), 0, new f95());
        f73VarK.i(pn1Var);
        aa5Var.g.a(pn1Var);
    }

    public final j73 d(List list) {
        udd.p("fa5", "removeFromFavorites: ids=%s", list);
        return new w63(new w63(((a95) this.a.get()).a(), 2, new d52(8, list)), 0, e(ek8.n(list))).f(new b95(3, list)).g(new d52(16, list));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final f73 e(long[] jArr) {
        udd.p("fa5", "removeFromFavorites: stickerIds=%s", jArr);
        aa5 aa5Var = (aa5) this.g.get();
        aa5Var.getClass();
        return new w63(new jhd(new u95(aa5Var, jArr, 1), 0).h(new mb1(13, tt.class)), 2, new g95(18)).k(aa5Var.d);
    }

    public final void f(long j) {
        udd.p("fa5", "setSectionUpdateTime: %d", Long.valueOf(j));
        ((lqc) ((f03) this.e.get())).k("user.favorites.stickers.updateTime", Long.valueOf(j));
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class l95 implements pp7 {
    public final t97 X;
    public final t97 Y;
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 o;
    public final ajb Z = new ajb();
    public final jk0 w0 = jk0.z(Collections.emptyList());
    public final n83 x0 = new n83();

    public l95(t97 t97Var, t97 t97Var2, t97 t97Var3, r7e r7eVar, r7e r7eVar2, t97 t97Var4) {
        this.a = t97Var;
        this.b = t97Var2;
        this.Y = t97Var3;
        this.c = r7eVar;
        this.o = r7eVar2;
        this.X = t97Var4;
    }

    @Override // defpackage.pp7
    public final void a() throws InterruptedException {
        int i = 2;
        udd.q("l95", "clear: ");
        w95 w95Var = (w95) this.Y.getValue();
        w95Var.getClass();
        udd.q("w95", "cancelRequests: ");
        w95Var.f.clear();
        w95Var.g.d();
        this.x0.d();
        iu7.a0(new w63(b(), i, new g95(5)).l(), z3d.j, new g95(6), new d74(i));
        this.w0.c(Collections.emptyList());
    }

    public final mv9 b() {
        t97 t97Var = this.a;
        Objects.requireNonNull(t97Var);
        return new mv9(2, new m5(4, t97Var));
    }

    public final void c(long j) {
        int i = 2;
        int i2 = 13;
        int i3 = 1;
        udd.p("l95", "loadFromMarker: marker=%d", Long.valueOf(j));
        w95 w95Var = (w95) this.Y.getValue();
        w95Var.getClass();
        yhd yhdVarL = ((gy9) w95Var.a).L(new dt(0, "FAVORITE_STICKER_SETS", j, 50, (String) null), w95Var.c);
        lce lceVar = w95Var.b;
        lceVar.getClass();
        f73 f73VarK = new w63(new mhd(yhdVarL.j(new ice(lceVar, i3, 0)).h(new mb1(i2, kt.class)).h(new g95(i2)), new d95(this, 5), i).h(new g95(7)), i, new d95(this, 6)).k((qmc) this.o.getValue());
        pn1 pn1Var = new pn1(new f00(j, 17), 0, new f95(j, i3));
        f73VarK.i(pn1Var);
        this.x0.a(pn1Var);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.Serializable, long[]] */
    public final j73 d(long j, boolean z) {
        f73 f73VarK;
        int i = 13;
        int i2 = 1;
        int i3 = 4;
        int i4 = 2;
        int i5 = 0;
        udd.p("l95", "markAsFavorite: setId=%d, favorite=%b", Long.valueOf(j), Boolean.valueOf(z));
        w63 w63Var = new w63(z ? new w63(new phd(b(), new g95(i3), i5), i4, new d95(this, i3)) : c73.a, i5, new w63(b(), i4, new u85(i2, j, z)));
        t97 t97Var = this.Y;
        if (z) {
            w95 w95Var = (w95) t97Var.getValue();
            w95Var.getClass();
            f73VarK = new w63(new jhd(new s95(w95Var, j, i5), i5).h(new mb1(i, ft.class)), i4, new g95(14)).k(w95Var.d);
        } else {
            w95 w95Var2 = (w95) t97Var.getValue();
            w95Var2.getClass();
            f73VarK = new w63(new jhd(new u95(w95Var2, new long[]{j}, i5), i5).h(new mb1(i, tt.class)), i4, new g95(16)).k(w95Var2.d);
        }
        return new w63(w63Var, i5, f73VarK).f(new h95(i5, j, z)).g(new u85(i4, j, z));
    }

    public final void e(ArrayList arrayList) {
        List listEmptyList;
        RuntimeException runtimeException;
        List list = (List) this.w0.A();
        if (ek8.J(list)) {
            return;
        }
        if ((list instanceof Collection) && list.isEmpty()) {
            listEmptyList = Collections.emptyList();
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                try {
                    if (arrayList.contains(Long.valueOf(((xtd) obj).a))) {
                        arrayList2.add(obj);
                    }
                } finally {
                }
            }
            listEmptyList = arrayList2;
        }
        if (!listEmptyList.isEmpty()) {
            ArrayList arrayList3 = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    arrayList3.add(Long.valueOf(((xtd) it.next()).a));
                } finally {
                }
            }
            this.Z.c(arrayList3);
        }
    }

    public final void f() {
        udd.q("l95", "reloadFavoritesFromServer: ");
        ((lqc) ((ece) this.X.getValue()).a).k("user.favoritesLastSync", 0L);
        h(0L);
    }

    public final void g(long j) {
        udd.p("l95", "setSectionUpdateTime: %d", Long.valueOf(j));
        ((lqc) ((ece) this.X.getValue()).a).k("user.favorites.stickerSets.updateTime", Long.valueOf(j));
    }

    public final void h(long j) {
        int i = 2;
        w95 w95Var = (w95) this.Y.getValue();
        w95Var.getClass();
        udd.p("w95", "assetsUpdate: request, sync=%d", Long.valueOf(j));
        f73 f73VarK = new w63(w95Var.e.a(p23.B(una.W0, una.Y0, una.Z0, una.X0)), 0, new y63(1, new l52(w95Var, j, i))).k(w95Var.c);
        pn1 pn1Var = new pn1(new f00(j, 18), 0, new f95(j, i));
        f73VarK.i(pn1Var);
        w95Var.g.a(pn1Var);
    }

    public final void i() {
        long j = ((lqc) ((ece) this.X.getValue()).a).g.getLong("user.favoritesLastSync", 0L);
        udd.p("l95", "updateFavoritesFromServerFromLastSync: last sync =%d", Long.valueOf(j));
        h(j);
    }
}

package defpackage;

import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class lud implements pp7 {
    public final qmc X;
    public final lce Y;
    public final nud a;
    public final pud b;
    public final pk c;
    public final qmc o;

    public lud(nud nudVar, pud pudVar, pk pkVar, qmc qmcVar, qmc qmcVar2, lce lceVar) {
        this.a = nudVar;
        this.b = pudVar;
        this.c = pkVar;
        this.o = qmcVar;
        this.X = qmcVar2;
        this.Y = lceVar;
    }

    public static bud e(ytd ytdVar) {
        long j = ytdVar.a;
        vtd vtdVar = new vtd();
        vtdVar.a = j;
        vtdVar.b = ytdVar.b;
        vtdVar.c = ytdVar.c;
        vtdVar.d = ytdVar.d;
        vtdVar.e = ytdVar.e;
        vtdVar.f = ytdVar.f;
        vtdVar.g = ytdVar.g;
        vtdVar.h = ytdVar.h;
        vtdVar.i = ytdVar.i;
        return new bud(vtdVar);
    }

    @Override // defpackage.pp7
    public final void a() throws InterruptedException {
        udd.q("lud", "clear: ");
        iu7.a0(new w63(this.a.a.n().h(new xsd(24)), 2, new xsd(20)).l(), z3d.j, new xsd(16), new d74(11));
    }

    public final ov9 b(long j) {
        dx7 dx7Var = new dx7(new ay7[]{new nx7(this.a.a(new long[]{j}), new xsd(21), 0), new jx7(d(Collections.singletonList(Long.valueOf(j))), 2, new xsd(18))}, 0);
        iud iudVar = new iud(this, 2);
        fja.D(2, "prefetch");
        return new it9(new n73(5, new hn5(dx7Var, iudVar)), 0).r(this.X);
    }

    public final phd c(List list) {
        int i = 3;
        int i2 = 1;
        return new lx7(new phd(new o73(this.a.a(ek8.n(list)), i2, new mv9(2, new be(1))), new jud(this, list, i2), 0), new dd9(i), i).f(new iud(this, 2)).w(new jce(list, new xsd(19)));
    }

    public final yhd d(List list) {
        int i = 2;
        int i2 = 0;
        udd.p("lud", "getStickersSetsFromNetwork: %s", list);
        int i3 = 3;
        dt dtVar = new dt(3, ek8.n(list));
        gy9 gy9Var = (gy9) this.c;
        qmc qmcVar = this.o;
        mhd mhdVar = new mhd(new au9(new lx7(gy9Var.L(dtVar, qmcVar).h(new mb1(13, ht.class)).h(new xsd(17)), new dd9(i3), i3), new iud(this, i2), i3).v(), new iud(this, 1), i);
        lce lceVar = this.Y;
        lceVar.getClass();
        return mhdVar.j(new ice(lceVar, i, i2)).m(qmcVar);
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import me.leolin.shortcutbadger.impl.NewHtcHomeBadger;

/* loaded from: classes2.dex */
public final class vs7 {
    public final t52 a;
    public final qmc b;
    public final qmc c;
    public final qbe d;
    public final tt0 e;
    public final lce f;
    public final g15 g;
    public ms7 h;
    public d97 i;
    public pn1 j;
    public pn1 k;
    public pn1 l;
    public String q;
    public final fq3 s;
    public ArrayList m = new ArrayList();
    public volatile List n = new ArrayList();
    public final ArrayList o = new ArrayList();
    public final ArrayList p = new ArrayList();
    public String r = "";

    public vs7(final t52 t52Var, final di3 di3Var, final gsc gscVar, final kn3 kn3Var, qmc qmcVar, qmc qmcVar2, qbe qbeVar, tt0 tt0Var, lce lceVar, final boolean z, g15 g15Var, final xzc xzcVar) {
        this.a = t52Var;
        this.b = qmcVar2;
        this.c = qmcVar;
        this.d = qbeVar;
        this.e = tt0Var;
        this.f = lceVar;
        this.g = g15Var;
        this.s = new fq3(new r3e() { // from class: rs7
            @Override // defpackage.r3e
            public final Object get() {
                vqc vqcVar = (vqc) xzcVar;
                bsc bscVar = null;
                String[] strArr = vqcVar.u() ? (String[]) vqcVar.l.getValue() : null;
                t52 t52Var2 = t52Var;
                di3 di3Var2 = di3Var;
                kn3 kn3Var2 = kn3Var;
                gsc gscVar2 = gscVar;
                boolean z2 = z;
                asc ascVar = new asc(t52Var2, di3Var2, kn3Var2, gscVar2, z2);
                if (strArr != null) {
                    if (!(!(strArr.length == 0))) {
                        strArr = null;
                    }
                    if (strArr != null) {
                        bscVar = new bsc(strArr, t52Var2, gscVar2);
                    }
                }
                return new zrc(t52Var2, di3Var2, gscVar2, z2, ascVar, bscVar);
            }
        });
    }

    public final void a() {
        if (!tic.c(this.i)) {
            d97 d97Var = this.i;
            d97Var.getClass();
            f1e.a(d97Var);
            try {
                this.e.f(this);
            } catch (Exception unused) {
            }
        }
        this.m.clear();
        this.q = null;
        this.r = "";
    }

    public final void b() {
        if (!tic.c(this.j)) {
            pn1 pn1Var = this.j;
            pn1Var.getClass();
            bj4.a(pn1Var);
            try {
                this.e.f(this);
            } catch (Exception unused) {
            }
        }
        this.o.clear();
        this.n.clear();
    }

    public final void c() {
        if (!tic.c(this.k)) {
            pn1 pn1Var = this.k;
            pn1Var.getClass();
            bj4.a(pn1Var);
        }
        this.p.clear();
        this.r = "";
    }

    public final void d() {
        udd.q("vs7", "clear");
        a();
        b();
        c();
    }

    public final yhd e(String str) {
        bm9 bm9Var = new bm9((dfa) null, 4);
        bm9Var.s("query", str);
        bm9Var.g(5, NewHtcHomeBadger.COUNT);
        bm9Var.s("type", "ALL");
        ybe ybeVar = (ybe) this.d;
        ybeVar.getClass();
        mv9 mv9Var = new mv9(1, new joc(ybeVar, 6, bm9Var));
        qmc qmcVar = this.c;
        return new aid(mv9Var.i(qmcVar).h(new os7(this, 2)).h(new j67(6)), new j67(7), null).m(qmcVar);
    }

    public final void f(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        udd.I("vs7", "searchChats start", new Object[0]);
        b();
        yhd yhdVarI = new mv9(2, new rz3(this, 5, str)).m(this.c).i(this.b);
        pn1 pn1Var = new pn1(new qs7(this, jCurrentTimeMillis, str, 1), 2, new ps7(this, str, 2));
        yhdVarI.k(pn1Var);
        this.j = pn1Var;
    }

    @a1e
    public void onEvent(mw2 mw2Var) {
        Iterator it = this.m.iterator();
        while (it.hasNext()) {
            i22 i22Var = ((prc) it.next()).o;
            if (i22Var != null && mw2Var.b.contains(Long.valueOf(i22Var.a))) {
                tic.b(this.l);
                this.l = tic.a(new f5(11, this), this.c, null, new j67(14), null);
                return;
            }
        }
    }
}

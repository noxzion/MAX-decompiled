package defpackage;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import ru.ok.messages.location.FrgLocationMap;
import ru.ok.messages.location.TamSupportMapFragment;

/* loaded from: classes2.dex */
public final class be9 extends u2 implements km7 {
    public final av7 A0;
    public final di3 B0;
    public final duf C0;
    public final mbe D0;
    public final g2b E0;
    public final FrgLocationMap F0;
    public hm7 G0;
    public dm7 H0;
    public av7 I0;
    public boolean J0;
    public final ajb K0;
    public final ajb L0;
    public c97 M0;
    public final pn1 N0;
    public bx7 O0;
    public final n83 X;
    public final mm7 Y;
    public final wae Z;
    public final ConcurrentHashMap c;
    public final ConcurrentHashMap o;
    public final di7 w0;
    public final long x0;
    public final long y0;
    public final String z0;

    public be9(hm7 hm7Var, kt7 kt7Var, dm7 dm7Var, boolean z, af9 af9Var, mm7 mm7Var, wae waeVar, di7 di7Var, long j, long j2, String str, av7 av7Var, FrgLocationMap frgLocationMap, di3 di3Var, duf dufVar, rf4 rf4Var, mbe mbeVar, g2b g2bVar) {
        super(0, af9Var);
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.c = concurrentHashMap;
        this.o = new ConcurrentHashMap();
        n83 n83Var = new n83();
        this.X = n83Var;
        this.G0 = hm7Var;
        this.H0 = dm7Var;
        this.J0 = z;
        this.Y = mm7Var;
        this.Z = waeVar;
        this.w0 = di7Var;
        this.x0 = j;
        this.y0 = j2;
        this.z0 = str;
        this.A0 = av7Var;
        this.D0 = mbeVar;
        zu7 zu7Var = new zu7(dm7.Z);
        zu7Var.i = true;
        this.I0 = new av7(zu7Var);
        this.F0 = frgLocationMap;
        this.B0 = di3Var;
        this.C0 = dufVar;
        this.E0 = g2bVar;
        boolean z2 = this.G0.a;
        b2(new ai0(17));
        if (av7Var != null) {
            concurrentHashMap.put(Long.valueOf(av7Var.c), av7Var);
        }
        if (this.G0.d == 3) {
            zu7 zu7Var2 = new zu7(this.H0);
            zu7Var2.b = j;
            zu7Var2.h = true;
            zu7Var2.e = str;
            zu7Var2.d = ev7.c;
            zu7Var2.k = true;
            concurrentHashMap.put(0L, zu7Var2.a());
        }
        af9Var.t(this);
        af9Var.P0 = kt7Var;
        TamSupportMapFragment tamSupportMapFragment = af9Var.F0;
        zg4.a(80.0f);
        tamSupportMapFragment.getClass();
        x3e x3eVar = new x3e(af9Var.Z, af9Var.B0, af9Var);
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("getMapAsync must be called on the main thread.");
        }
        yha yhaVar = tamSupportMapFragment.p1;
        v2b v2bVar = (v2b) yhaVar.a;
        if (v2bVar != null) {
            v2bVar.k(x3eVar);
        } else {
            ((ArrayList) yhaVar.w0).add(x3eVar);
        }
        h2(null);
        c2();
        f2();
        ajb ajbVar = new ajb();
        this.L0 = ajbVar;
        nbe nbeVar = (nbe) mbeVar;
        nu9 nu9VarN = new au9(new ps9(ajbVar.n(nbeVar.a()), new dd9(14), 1), new yd9(this, 0), 3).n(de.a());
        yd9 yd9Var = new yd9(this, 1);
        dd9 dd9Var = new dd9(8);
        z26 z26Var = z3d.i;
        c97 c97Var = new c97(yd9Var, dd9Var, z26Var);
        nu9VarN.a(c97Var);
        n83Var.a(c97Var);
        if (this.G0.c == 1) {
            ajb ajbVar2 = new ajb();
            this.K0 = ajbVar2;
            c97 c97Var2 = new c97(new yd9(this, 2), new dd9(9), z26Var);
            ajbVar2.a(c97Var2);
            n83Var.a(c97Var2);
            ajb ajbVar3 = this.K0;
            Boolean bool = Boolean.TRUE;
            ajbVar3.c(bool);
            di7Var.getClass();
            udd.q("be9", "onLiveLocationUpdate");
            this.K0.c(bool);
        }
        if (z2) {
            ((ei7) di7Var).getClass();
            yhd yhdVarI = dhd.g(Boolean.FALSE).m(nbeVar.a()).i(de.a());
            pn1 pn1Var = new pn1(new yd9(this, 8), 2, new dd9(13));
            yhdVarI.k(pn1Var);
            this.N0 = pn1Var;
        }
    }

    @Override // defpackage.km7
    public final void U0() {
    }

    public final void Z1() {
        b2(new jv1(1, this));
        ConcurrentHashMap concurrentHashMap = this.c;
        h2((concurrentHashMap.size() < 1 || !concurrentHashMap.containsKey(0L)) ? null : new yd9(this, 4));
        f2();
    }

    public final void a2(int i) {
        ((j2b) this.E0).c.j(i, "app.location.map.type");
        af9 af9Var = (af9) ((ge9) this.b);
        nt7 nt7Var = af9Var.O0;
        if (nt7Var == null || nt7Var.d.C() == i) {
            return;
        }
        af9Var.O0.f(i);
    }

    public final void b2(rf3 rf3Var) {
        hm7 hm7Var = this.G0;
        hm7Var.getClass();
        fm7 fm7Var = new fm7();
        fm7Var.a = hm7Var.a;
        fm7Var.b = hm7Var.b;
        fm7Var.c = hm7Var.c;
        fm7Var.d = hm7Var.d;
        fm7Var.e = hm7Var.e;
        fm7Var.f = hm7Var.f;
        fm7Var.g = hm7Var.g;
        fm7Var.h = hm7Var.h;
        fm7Var.i = hm7Var.i;
        fm7Var.j = hm7Var.j;
        fm7Var.k = hm7Var.k;
        fm7Var.l = hm7Var.l;
        fm7Var.m = hm7Var.m;
        fm7Var.n = hm7Var.n;
        fm7Var.o = hm7Var.o;
        fm7Var.p = hm7Var.p;
        fm7Var.q = hm7Var.q;
        fm7Var.r = hm7Var.r;
        rf3Var.accept(fm7Var);
        this.G0 = new hm7(fm7Var);
    }

    public final void c2() {
        yd9 yd9Var = new yd9(this, 7);
        mm7 mm7Var = this.Y;
        mm7Var.getClass();
        String[] strArr = urd.e;
        Context context = mm7Var.o;
        if (urd.j(context, strArr)) {
            wa6 wa6Var = (wa6) mm7Var.Z.get();
            e3 e3Var = new e3(yd9Var);
            wa6Var.getClass();
            wa6.a(context, e3Var);
            return;
        }
        try {
            yd9Var.accept(Boolean.FALSE);
        } catch (Throwable th) {
            udd.s("mm7", "isServiceAvailable", th);
        }
    }

    public final void d2() {
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            this.L0.c((av7) it.next());
        }
        if (this.G0.d == 2) {
            zu7 zu7VarA = this.I0.a();
            zu7VarA.i = true;
            av7 av7Var = new av7(zu7VarA);
            this.I0 = av7Var;
            this.L0.c(av7Var);
            f2();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x06e8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0254  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e2() {
        /*
            Method dump skipped, instructions count: 1846
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.be9.e2():void");
    }

    public final void f2() {
        hm7 hm7Var;
        af9 af9Var = (af9) ((ge9) this.b);
        av7 av7Var = this.I0;
        ef9 ef9Var = af9Var.N0;
        if (ef9Var == null || (hm7Var = ef9Var.A0) == null || hm7Var.d != 2) {
            return;
        }
        boolean z = av7Var.i;
        Context context = (Context) ef9Var.b;
        if (z) {
            ef9Var.x0.setSubtitle(context.getString(cic.s0));
            return;
        }
        String str = av7Var.f;
        if (r1g.p(str)) {
            ef9Var.x0.setSubtitle(context.getString(cic.c3));
        } else {
            ef9Var.x0.setSubtitle(str);
        }
    }

    public final void g2(long j) {
        av7 av7Var;
        tic.b(this.O0);
        udd.p("be9", "Update track for message %d", Long.valueOf(j));
        if (this.G0.d != 1) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.c;
        av7 av7Var2 = (av7) concurrentHashMap.get(Long.valueOf(j));
        if (av7Var2 != null && av7Var2.h) {
            List listEmptyList = (List) this.o.get(Long.valueOf(j));
            if (listEmptyList == null) {
                listEmptyList = Collections.emptyList();
            }
            ((af9) ((ge9) this.b)).C(listEmptyList, av7Var2.k);
            hm7 hm7Var = this.G0;
            if (hm7Var.o != -1 && (av7Var = (av7) concurrentHashMap.get(Long.valueOf(hm7Var.h))) != null) {
                this.L0.c(av7Var);
            }
            udd.p("be9", "Update track for message %d: load track", Long.valueOf(j));
            this.w0.getClass();
            hx7 hx7Var = hx7.a;
            mbe mbeVar = this.D0;
            mbeVar.getClass();
            vx7 vx7VarF = hx7Var.h(((nbe) mbeVar).a()).f(de.a());
            bx7 bx7Var = new bx7(new b52(this, j, av7Var2, 9), new f00(j, 25), new f95(j, 6));
            vx7VarF.a(bx7Var);
            this.O0 = bx7Var;
        }
    }

    public final void h2(yd9 yd9Var) {
        int i;
        af9 af9Var = (af9) ((ge9) this.b);
        hm7 hm7Var = this.G0;
        hm7 hm7Var2 = af9Var.S0;
        af9Var.S0 = hm7Var;
        if (af9Var.z0.h()) {
            kre kreVar = new kre();
            kreVar.T(new ty1());
            kreVar.J(200L);
            kreVar.w0 = cre.p(kreVar.w0, yqb.layout_contact_location__rv_markers);
            kreVar.q(yqb.frg_location_map__top_no_permission_panel_anchor);
            if (hm7Var2 == null || (((i = hm7Var2.d) == 1 && hm7Var.d == 3) || (i == 3 && hm7Var.d == 1))) {
                mjd mjdVar = new mjd();
                mjdVar.X0 = mjd.a1;
                zed zedVar = new zed();
                zedVar.a = 3.0f;
                zedVar.b = 80;
                mjdVar.M0 = zedVar;
                kreVar.T(mjdVar);
            } else {
                kreVar.T(new p75());
            }
            if (yd9Var != null) {
                kreVar.R(new ei0(0, yd9Var));
            }
            ire.b((ViewGroup) ((View) af9Var.c));
            ire.a((ViewGroup) ((View) af9Var.c), kreVar);
        }
        hm7 hm7Var3 = af9Var.S0;
        int iT = hr1.t(hm7Var3.d);
        if (iT == 0) {
            View view = (View) af9Var.N0.c;
            if (view != null) {
                view.setVisibility(8);
            }
            af9Var.H0.setVisibility(8);
        } else if (iT == 1) {
            ef9 ef9Var = af9Var.N0;
            if (((View) ef9Var.c) == null) {
                int i2 = ef9.C0;
                ViewStub viewStub = af9Var.M0;
                viewStub.setLayoutResource(i2);
                ef9Var.c = viewStub.inflate();
                ef9Var.n();
                af9Var.N0.t(af9Var);
            }
            ((View) af9Var.N0.c).setVisibility(0);
            af9Var.N0.A(hm7Var3);
            af9Var.H0.setVisibility(0);
        } else if (iT == 2) {
            ef9 ef9Var2 = af9Var.N0;
            if (((View) ef9Var2.c) == null) {
                int i3 = ef9.C0;
                ViewStub viewStub2 = af9Var.M0;
                viewStub2.setLayoutResource(i3);
                ef9Var2.c = viewStub2.inflate();
                ef9Var2.n();
                af9Var.N0.t(af9Var);
            }
            ((View) af9Var.N0.c).setVisibility(0);
            af9Var.N0.A(hm7Var3);
            af9Var.H0.setVisibility(8);
        }
        boolean z = af9Var.S0.j;
        af9Var.C0.e();
        hm7 hm7Var4 = af9Var.S0;
        boolean z2 = hm7Var4.m;
        if (hm7Var4.f) {
            boolean z3 = hm7Var4.g;
        }
        if (!(!r2.h()) || yd9Var == null) {
            return;
        }
        be9 be9Var = yd9Var.b;
        be9Var.c.remove(0L);
        be9Var.e2();
    }

    @Override // defpackage.km7
    public final void p1(dm7 dm7Var) {
        nt7 nt7Var;
        boolean zA = this.H0.a();
        ge9 ge9Var = (ge9) this.b;
        if (!zA) {
            af9 af9Var = (af9) ge9Var;
            nt7 nt7Var2 = af9Var.O0;
            if (nt7Var2 != null) {
                nt7Var2.g((Context) af9Var.b, true);
            }
            if (this.G0.d != 1 && (nt7Var = af9Var.O0) != null) {
                nt7Var.d(dm7Var.a, dm7Var.b, Float.valueOf(14.0f), Float.valueOf(0.0f), Float.valueOf(0.0f));
            }
        }
        if (this.G0.d != 1 && this.J0 && this.H0.a()) {
            ((af9) ge9Var).B(dm7Var.a, dm7Var.b, false);
        }
        if (this.G0.d == 3) {
            ConcurrentHashMap concurrentHashMap = this.c;
            av7 av7Var = (av7) concurrentHashMap.get(0L);
            if (av7Var != null) {
                zu7 zu7VarA = av7Var.a();
                zu7VarA.a = dm7Var;
                concurrentHashMap.put(Long.valueOf(av7Var.c), new av7(zu7VarA));
            } else {
                zu7 zu7Var = new zu7(dm7Var);
                zu7Var.b = this.x0;
                zu7Var.h = true;
                zu7Var.e = this.z0;
                zu7Var.d = ev7.c;
                zu7Var.k = true;
                concurrentHashMap.put(0L, zu7Var.a());
            }
            e2();
        }
        if (this.G0.d == 2 && this.J0) {
            zu7 zu7VarA2 = this.I0.a();
            zu7VarA2.a = dm7Var;
            this.I0 = new av7(zu7VarA2);
        }
        dm7 dm7Var2 = this.H0;
        if (!((od) this.Z).f(dm7Var.a, dm7Var.b, dm7Var2.a, dm7Var2.b)) {
            d2();
        }
        this.H0 = dm7Var;
        if (this.I0.a.a()) {
            return;
        }
        double[] dArrD = ((af9) ge9Var).D();
        zu7 zu7VarA3 = this.I0.a();
        zu7VarA3.a = new dm7(dArrD[0], dArrD[1]);
        this.I0 = new av7(zu7VarA3);
        if (this.G0.d == 2) {
            d2();
        }
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

/* loaded from: classes2.dex */
public final class k3e implements h3e {
    public final pk a;
    public final tt0 b;
    public final t52 c;
    public final zo0 d;
    public final k2e e;
    public final gvf f;
    public final qmc g;
    public final gsc h;
    public final f2b i;
    public final g2b j;
    public final o2b k;
    public final f3d l;
    public final t97 m;
    public i22 n;
    public final ArrayList o;
    public final ArrayList p;
    public pn1 q;
    public pn1 r;
    public final t97 s;

    public k3e(pk pkVar, tt0 tt0Var, t52 t52Var, zo0 zo0Var, i22 i22Var, qmc qmcVar, gsc gscVar, w6a w6aVar, g2b g2bVar, o2b o2bVar, f3d f3dVar) {
        t97 t97Var = mqc.z;
        t97 t97Var2 = mqc.q;
        this.o = new ArrayList();
        this.p = new ArrayList();
        this.b = tt0Var;
        this.c = t52Var;
        this.d = zo0Var;
        n62 n62Var = i22Var.b.b;
        this.f = new gvf(4, n62Var);
        this.n = i22Var;
        this.a = pkVar;
        this.e = new k2e(n62Var);
        this.g = qmcVar;
        this.h = gscVar;
        this.j = g2bVar;
        this.k = o2bVar;
        this.l = f3dVar;
        this.i = new f2b(gscVar, w6aVar, false, 9);
        this.s = t97Var;
        this.m = t97Var2;
        tt0Var.d(this);
        d();
    }

    @Override // defpackage.h3e
    public final mv9 a(int i, String str) {
        return new mv9(1, new ph0(this, str, i, 12));
    }

    @Override // defpackage.h3e
    public final List b(LinkedHashSet linkedHashSet) {
        j2e j2eVarC = c();
        this.e.getClass();
        return j2eVarC.m(linkedHashSet);
    }

    public final j2e c() {
        if (((h3d) this.l).h != 3 || this.n.b.e.size() >= this.n.b.c()) {
            return new pb5(this.h, this.i, this.j, this.k, this.s, new j3e(this));
        }
        long j = this.n.b.a;
        pk pkVar = this.a;
        f2b f2bVar = this.i;
        qmc qmcVar = this.g;
        t97 t97Var = this.s;
        kd8 kd8Var = new kd8();
        kd8Var.o = j;
        kd8Var.a = pkVar;
        kd8Var.b = f2bVar;
        kd8Var.c = qmcVar;
        kd8Var.X = t97Var;
        return kd8Var;
    }

    @Override // defpackage.h3e
    public final void clear() {
        this.o.clear();
        this.p.clear();
        try {
            this.b.f(this);
        } catch (Exception unused) {
        }
    }

    public final void d() {
        tic.b(this.r);
        if (e()) {
            long j = this.n.b.a;
            dt dtVar = new dt((dfa) null, 12);
            dtVar.n(j, ApiProtocol.PARAM_CHAT_ID);
            yhd yhdVarL = ((gy9) this.a).L(dtVar, cnc.b());
            pn1 pn1Var = new pn1(new j3e(this), 2, new xsd(28));
            yhdVarL.k(pn1Var);
            this.r = pn1Var;
        }
    }

    public final boolean e() {
        i22 i22Var = this.n;
        return i22Var.b.a != 0 && i22Var.b0() && this.n.A() && this.n.k0();
    }

    @a1e
    public void onEvent(mw2 mw2Var) {
        i22 i22Var = this.n;
        if (i22Var != null && mw2Var.b.contains(Long.valueOf(i22Var.a))) {
            tic.b(this.q);
            this.q = tic.a(new f5(16, this), this.g, null, new xsd(27), null);
        }
    }
}

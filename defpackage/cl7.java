package defpackage;

import android.net.Uri;

/* loaded from: classes2.dex */
public class cl7 implements mwc, lwc {
    public final tk7 X;
    public final pl7 a;
    public final pwc b;
    public final mbe c;
    public final n83 o = new n83();

    public cl7(pl7 pl7Var, pwc pwcVar, mbe mbeVar, tk7 tk7Var) {
        this.a = pl7Var;
        this.b = pwcVar;
        this.c = mbeVar;
        this.X = tk7Var;
    }

    public void a() {
        this.o.d();
    }

    public final void b() {
        pwc pwcVar = this.b;
        tk7 tk7Var = this.X;
        kpa kpaVarE = pwcVar.e(tk7Var);
        this.a.O(tk7Var, kpa.a(kpaVarE, tk7Var), 0, kpaVarE != null ? kpaVarE.X : null);
    }

    public void c() {
        int i = 2;
        tk7 tk7Var = this.X;
        udd.p("cl7", "loadThumbnail with localMediaId = %d", Long.valueOf(tk7Var.b));
        Uri uriX = at7.x(tk7Var.c);
        long j = tk7Var.b;
        if (uriX != null) {
            udd.p("cl7", "loadThumbnail: %d, cachedUri is not empty", Long.valueOf(j));
            d(0, uriX.toString());
            return;
        }
        this.a.O(tk7Var, null, 0, null);
        rwc rwcVarH = this.b.h(tk7Var);
        String str = rwcVarH != null ? r1g.p(rwcVarH.d) ? rwcVarH.a.o : rwcVarH.d : tk7Var.o;
        mv9 mv9Var = new mv9(2, new m5(8, str));
        mbe mbeVar = this.c;
        mbeVar.getClass();
        nbe nbeVar = (nbe) mbeVar;
        mhd mhdVar = new mhd(mv9Var.m(nbeVar.a()).i(nbeVar.b()), new sq1(j, str, 3), i);
        pn1 pn1Var = new pn1(new e44(this, 19, str), 2, new hy5(11, this));
        mhdVar.k(pn1Var);
        this.o.a(pn1Var);
    }

    public final void d(int i, String str) {
        Uri uriX = at7.x(str);
        pwc pwcVar = this.b;
        tk7 tk7Var = this.X;
        kpa kpaVarE = pwcVar.e(tk7Var);
        if (kpa.b(kpaVarE, tk7Var)) {
            Uri uriA = kpa.a(kpaVarE, tk7Var);
            if (!uriA.getPath().equals(tk7Var.c)) {
                uriX = uriA;
            }
            i = 0;
        }
        this.a.O(tk7Var, uriX, i, kpaVarE != null ? kpaVarE.X : null);
    }

    @Override // defpackage.lwc
    public final void j(rwc rwcVar) {
        tk7 tk7Var = this.X;
        if (tk7Var != null) {
            String str = tk7Var.c;
            tk7 tk7Var2 = rwcVar.a;
            if (str.equals(tk7Var2.c)) {
                d(tk7Var2.X, r1g.p(rwcVar.d) ? tk7Var2.o : rwcVar.d);
            }
        }
    }

    @Override // defpackage.mwc
    public final void s1(rwc rwcVar) {
        b();
    }
}

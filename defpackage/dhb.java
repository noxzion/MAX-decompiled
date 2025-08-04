package defpackage;

import android.os.Looper;

/* loaded from: classes.dex */
public final class dhb extends zh0 {
    public final nz3 h;
    public final ss8 i;
    public final no4 j;
    public final mk9 k;
    public final int l;
    public boolean m = true;
    public long n = -9223372036854775807L;
    public boolean o;
    public boolean p;
    public cqe q;
    public l68 r;

    public dhb(l68 l68Var, nz3 nz3Var, ss8 ss8Var, no4 no4Var, mk9 mk9Var, int i) {
        this.r = l68Var;
        this.h = nz3Var;
        this.i = ss8Var;
        this.j = no4Var;
        this.k = mk9Var;
        this.l = i;
    }

    @Override // defpackage.zh0
    public final boolean a(l68 l68Var) {
        a68 a68Var = i().b;
        a68Var.getClass();
        a68 a68Var2 = l68Var.b;
        return a68Var2 != null && a68Var2.a.equals(a68Var.a) && a68Var2.i == a68Var.i && oze.a(a68Var2.f, a68Var.f);
    }

    @Override // defpackage.zh0
    public final s88 c(se8 se8Var, l34 l34Var, long j) {
        qz3 qz3VarA = this.h.a();
        cqe cqeVar = this.q;
        if (cqeVar != null) {
            qz3VarA.H(cqeVar);
        }
        a68 a68Var = i().b;
        a68Var.getClass();
        oyb.l(this.g);
        k75 k75Var = (k75) this.i.b;
        ul7 ul7Var = new ul7();
        ul7Var.a = k75Var;
        fo4 fo4Var = new fo4(this.d.c, 0, se8Var);
        jn jnVarB = b(se8Var);
        long jS = oze.S(a68Var.i);
        return new ygb(a68Var.a, qz3VarA, ul7Var, this.j, fo4Var, this.k, jnVarB, this, l34Var, a68Var.f, this.l, jS);
    }

    @Override // defpackage.zh0
    public final synchronized l68 i() {
        return this.r;
    }

    @Override // defpackage.zh0
    public final void k() {
    }

    @Override // defpackage.zh0
    public final void m(cqe cqeVar) {
        this.q = cqeVar;
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        cza czaVar = this.g;
        oyb.l(czaVar);
        no4 no4Var = this.j;
        no4Var.c(looperMyLooper, czaVar);
        no4Var.prepare();
        u();
    }

    @Override // defpackage.zh0
    public final void o(s88 s88Var) {
        ygb ygbVar = (ygb) s88Var;
        if (ygbVar.L0) {
            for (wjc wjcVar : ygbVar.I0) {
                wjcVar.h();
                zn4 zn4Var = wjcVar.h;
                if (zn4Var != null) {
                    zn4Var.f(wjcVar.e);
                    wjcVar.h = null;
                    wjcVar.g = null;
                }
            }
        }
        ygbVar.A0.E(ygbVar);
        ygbVar.F0.removeCallbacksAndMessages(null);
        ygbVar.G0 = null;
        ygbVar.c1 = true;
    }

    @Override // defpackage.zh0
    public final void q() {
        this.j.release();
    }

    @Override // defpackage.zh0
    public final synchronized void t(l68 l68Var) {
        this.r = l68Var;
    }

    public final void u() {
        long j = this.n;
        boolean z = this.o;
        boolean z2 = this.p;
        l68 l68VarI = i();
        did didVar = new did(-9223372036854775807L, -9223372036854775807L, j, j, 0L, 0L, z, false, false, null, l68VarI, z2 ? l68VarI.c : null);
        n(this.m ? new ahb(didVar) : didVar);
    }

    public final void v(long j, boolean z, boolean z2) {
        if (j == -9223372036854775807L) {
            j = this.n;
        }
        if (!this.m && this.n == j && this.o == z && this.p == z2) {
            return;
        }
        this.n = j;
        this.o = z;
        this.p = z2;
        this.m = false;
        u();
    }
}

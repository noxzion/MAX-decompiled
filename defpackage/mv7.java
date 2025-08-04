package defpackage;

/* loaded from: classes.dex */
public final class mv7 extends tuf {
    public final boolean l;
    public final tje m;
    public final qje n;
    public iv7 o;
    public gv7 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public mv7(zh0 zh0Var, boolean z) {
        super(zh0Var);
        this.l = z && zh0Var.j();
        this.m = new tje();
        this.n = new qje();
        vje vjeVarH = zh0Var.h();
        if (vjeVarH == null) {
            this.o = new iv7(new kv7(zh0Var.i()), tje.q, iv7.h);
        } else {
            this.o = new iv7(vjeVarH, null, null);
            this.s = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.tuf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void A(defpackage.vje r15) {
        /*
            Method dump skipped, instructions count: 213
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mv7.A(vje):void");
    }

    @Override // defpackage.tuf
    public final void B() {
        if (this.l) {
            return;
        }
        this.q = true;
        y(null, this.k);
    }

    @Override // defpackage.zh0
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final gv7 c(se8 se8Var, l34 l34Var, long j) {
        gv7 gv7Var = new gv7(se8Var, l34Var, j);
        oyb.k(gv7Var.o == null);
        zh0 zh0Var = this.k;
        gv7Var.o = zh0Var;
        if (this.r) {
            Object obj = this.o.g;
            Object obj2 = se8Var.a;
            if (obj != null && obj2.equals(iv7.h)) {
                obj2 = this.o.g;
            }
            gv7Var.a(se8Var.a(obj2));
        } else {
            this.p = gv7Var;
            if (!this.q) {
                this.q = true;
                y(null, zh0Var);
            }
        }
        return gv7Var;
    }

    public final boolean D(long j) {
        gv7 gv7Var = this.p;
        int iB = this.o.b(gv7Var.a.a);
        if (iB == -1) {
            return false;
        }
        iv7 iv7Var = this.o;
        qje qjeVar = this.n;
        iv7Var.g(iB, qjeVar, false);
        long j2 = qjeVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        gv7Var.Z = j;
        return true;
    }

    @Override // defpackage.zh0
    public final boolean a(l68 l68Var) {
        return this.k.a(l68Var);
    }

    @Override // defpackage.v83, defpackage.zh0
    public final void k() {
    }

    @Override // defpackage.zh0
    public final void o(s88 s88Var) {
        ((gv7) s88Var).d();
        if (s88Var == this.p) {
            this.p = null;
        }
    }

    @Override // defpackage.v83, defpackage.zh0
    public final void q() {
        this.r = false;
        this.q = false;
        super.q();
    }

    @Override // defpackage.tuf, defpackage.zh0
    public final void t(l68 l68Var) {
        if (this.s) {
            iv7 iv7Var = this.o;
            this.o = new iv7(new sza(this.o.e, l68Var), iv7Var.f, iv7Var.g);
        } else {
            this.o = new iv7(new kv7(l68Var), tje.q, iv7.h);
        }
        this.k.t(l68Var);
    }

    @Override // defpackage.tuf
    public final se8 z(se8 se8Var) {
        Object obj = se8Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = iv7.h;
        }
        return se8Var.a(obj);
    }
}

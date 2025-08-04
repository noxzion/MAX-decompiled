package defpackage;

/* loaded from: classes2.dex */
public final class zpa implements mua {
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final grd d;
    public final t0c e;

    public zpa() {
        ipd ipdVar = ipd.a;
        r7e r7eVarD = ipdVar.getAccessor().d(ap3.class);
        r7e r7eVarD2 = ipdVar.getAccessor().d(pae.class);
        r7e r7eVarD3 = ipdVar.getAccessor().d(qna.class);
        this.a = r7eVarD;
        this.b = r7eVarD2;
        this.c = r7eVarD3;
        grd grdVarA = hrd.a(Boolean.FALSE);
        this.d = grdVarA;
        this.e = new t0c(grdVarA);
    }

    @Override // defpackage.mua
    public final void a() {
    }

    @Override // defpackage.mua
    public final void b(zta ztaVar) {
    }

    @Override // defpackage.mua
    public final void c(ou3 ou3Var) {
        if (((qna) this.c.getValue()).b(qna.f)) {
            return;
        }
        xs7.E(ou3Var, ((n3a) ((pae) this.b.getValue())).b(), null, new ypa(this, null), 2);
    }

    @Override // defpackage.mua
    public final void e(long j) {
    }
}

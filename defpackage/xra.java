package defpackage;

import java.util.Set;

/* loaded from: classes.dex */
public final class xra extends taf {
    public static final tra J0 = new tra(null, hw4.a);
    public final t0c A0;
    public final grd B0;
    public final t0c C0;
    public final grd D0;
    public final t0c E0;
    public final qe4 F0;
    public final l05 G0;
    public final grd H0;
    public boolean I0;
    public final t97 X;
    public final t97 Y;
    public final grd Z;
    public final b9 b;
    public final qr2 c;
    public final t97 o;
    public final t0c w0;
    public final grd x0;
    public final t0c y0;
    public final grd z0;

    public xra(Set set, Set set2, b9 b9Var, t97 t97Var, pae paeVar, bua buaVar, t97 t97Var2, qr2 qr2Var, t97 t97Var3) {
        this.b = b9Var;
        this.c = qr2Var;
        this.o = t97Var;
        this.X = t97Var2;
        this.Y = t97Var3;
        iw4 iw4Var = iw4.a;
        grd grdVarA = hrd.a(iw4Var);
        this.Z = grdVarA;
        this.w0 = new t0c(grdVarA);
        grd grdVarA2 = hrd.a(iw4Var);
        this.x0 = grdVarA2;
        this.y0 = new t0c(grdVarA2);
        grd grdVarA3 = hrd.a(set2);
        this.z0 = grdVarA3;
        this.A0 = new t0c(grdVarA3);
        grd grdVarA4 = hrd.a(null);
        this.B0 = grdVarA4;
        this.C0 = new t0c(grdVarA4);
        grd grdVarA5 = hrd.a(J0);
        this.D0 = grdVarA5;
        this.E0 = new t0c(grdVarA5);
        this.F0 = new qe4(17);
        this.G0 = new l05(0);
        grd grdVarA6 = hrd.a("");
        this.H0 = grdVarA6;
        n3a n3aVar = (n3a) paeVar;
        ez3.N(ez3.J(ez3.P(grdVarA3, new mra(this, null)), n3aVar.b()), this.a);
        if (!set.isEmpty()) {
            taf.n(this, n3aVar.b(), null, new nra(this, set, buaVar, null), 2);
        } else if (b9Var != null) {
            taf.n(this, n3aVar.b(), null, new ora(this, buaVar, null), 2);
        }
        ez3.N(new ck5(ez3.P(ez3.z(new w09(ez3.x(grdVarA6, 200L), this, 2)), new pra(this, null)), new rra(this, null), 5), this.a);
    }

    @Override // defpackage.taf
    public final void p() {
        q().h = null;
    }

    public final vs7 q() {
        return (vs7) this.X.getValue();
    }

    public final void r(long j) {
        grd grdVar = this.z0;
        Set setV0 = o23.v0((Iterable) grdVar.getValue());
        if (!setV0.remove(Long.valueOf(j))) {
            setV0.add(Long.valueOf(j));
        }
        grdVar.m(null, setV0);
    }
}

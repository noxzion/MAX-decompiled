package defpackage;

import java.util.Set;

/* loaded from: classes.dex */
public final class wra extends taf {
    public final t0c X;
    public final grd Y;
    public final t0c Z;
    public final lta b;
    public final mua c;
    public final grd o;
    public final l05 w0;
    public final grd x0;
    public final t0c y0;

    public wra(Set set, lta ltaVar, mua muaVar, pae paeVar) {
        this.b = ltaVar;
        this.c = muaVar;
        grd grdVarA = hrd.a(iw4.a);
        this.o = grdVarA;
        this.X = new t0c(grdVarA);
        grd grdVarA2 = hrd.a(set);
        this.Y = grdVarA2;
        this.Z = new t0c(grdVarA2);
        this.w0 = new l05(0);
        icd.b(0, Integer.MAX_VALUE, 0, 4);
        grd grdVarA3 = hrd.a("");
        this.x0 = grdVarA3;
        pj5 pj5VarZ = ez3.z(ez3.x(grdVarA3, 200L));
        Object value = grdVarA3.getValue();
        this.y0 = ez3.d0(pj5VarZ, this.a, ucd.a, value);
        ez3.N(ez3.J(ez3.P(grdVarA2, new vra(this, null)), ((n3a) paeVar).b()), this.a);
        muaVar.c(this.a);
    }

    @Override // defpackage.taf
    public final void p() {
        this.c.a();
    }

    public final void q(long j, yta ytaVar) {
        grd grdVar = this.Y;
        Set setV0 = o23.v0((Iterable) grdVar.getValue());
        boolean zRemove = setV0.remove(Long.valueOf(j));
        mua muaVar = this.c;
        if (zRemove) {
            muaVar.e(j);
        } else {
            setV0.add(Long.valueOf(j));
            if (ytaVar != null) {
                muaVar.b(new zta(j, ytaVar));
            } else {
                muaVar.getClass();
            }
        }
        grdVar.m(null, setV0);
    }
}

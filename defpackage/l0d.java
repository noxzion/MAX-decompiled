package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class l0d extends d1d {
    public final long H0;

    public l0d(k0d k0dVar) {
        super(k0dVar);
        this.H0 = k0dVar.p;
    }

    @Override // defpackage.f1d, defpackage.c0d
    public final void x() {
        i22 i22VarB = b().B(this.c);
        if (i22VarB == null) {
            return;
        }
        to8 to8VarN = n();
        long j = this.H0;
        vo8 vo8VarQ = to8VarN.q(j);
        if (vo8VarQ != null) {
            ls8 ls8Var = ls8.DELETED;
            ls8 ls8Var2 = vo8VarQ.z0;
            if (ls8Var2 == ls8Var) {
                return;
            }
            n().x(vo8VarQ, bp8.X);
            jj7 jj7Var = y().n;
            List list = jj7Var != null ? (List) jj7Var.a : null;
            if (list == null) {
                list = hw4.a;
            }
            List list2 = list;
            d0d d0dVar = this.a;
            if (d0dVar == null) {
                d0dVar = null;
            }
            ((wr4) d0dVar.q.getValue()).a(this.H0, this.c, this.D0, this.E0, ls8.EDITED, list2, true);
            ((gy9) a()).D(this.c, this.H0, i22VarB.b.a, vo8VarQ.c, this.D0, vo8VarQ.w0, ls8Var2, vo8VarQ.m() ? (List) vo8VarQ.D0.a : null, true, vo8VarQ.V0);
            vo8 vo8VarQ2 = n().q(j);
            if (vo8VarQ2 != null) {
                int size = this.F0.size();
                for (int i = 0; i < size; i++) {
                    if (!(this.F0.get(i) instanceof nz)) {
                        o2 o2Var = (o2) this.F0.get(i);
                        String str = vo8VarQ2.D0.u(i).q;
                        d0d d0dVar2 = this.a;
                        if (d0dVar2 == null) {
                            d0dVar2 = null;
                        }
                        ((uc5) d0dVar2.b.getValue()).c(o2Var, this.H0, i22VarB.a, str);
                    }
                }
            }
        }
    }

    @Override // defpackage.d1d, defpackage.f1d
    public final uo8 y() throws Throwable {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(this.F0.size());
        for (o2 o2Var : this.F0) {
            d0d d0dVar = this.a;
            if (d0dVar == null) {
                d0dVar = null;
            }
            xia xiaVarB = ((n4b) d0dVar.B.getValue()).b(o2Var, this.G0);
            if (xiaVarB != null) {
                o2 o2Var2 = (o2) xiaVarB.a;
                o10 o10Var = (o10) xiaVarB.b;
                if (o2Var2 != null && o10Var != null) {
                    arrayList2.add(o2Var2);
                    arrayList.add(o10Var);
                }
            }
        }
        this.F0 = arrayList2;
        p10 p10Var = new p10();
        p10Var.a = arrayList;
        jj7 jj7VarC = p10Var.c();
        uo8 uo8Var = new uo8();
        uo8Var.n = jj7VarC;
        String str = this.D0;
        if (!r1g.p(str)) {
            uo8Var.g = str;
        }
        List list = this.E0;
        if (list != null && !list.isEmpty()) {
            uo8Var.F = list;
        }
        uo8Var.H = this.C0;
        return uo8Var;
    }
}

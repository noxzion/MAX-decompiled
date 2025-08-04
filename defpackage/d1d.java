package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class d1d extends f1d {
    public final String D0;
    public final List E0;
    public List F0;
    public final boolean G0;

    public d1d(c1d c1dVar) {
        super(c1dVar);
        this.D0 = c1dVar.m;
        this.E0 = c1dVar.n;
        this.F0 = c1dVar.l;
        this.G0 = c1dVar.o;
    }

    @Override // defpackage.f1d
    public uo8 y() throws Throwable {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(this.F0.size());
        Iterator it = this.F0.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            o2 o2Var = (o2) it.next();
            if (o2Var instanceof nz) {
                arrayList2.add(o2Var);
                arrayList.add(((nz) o2Var).c);
            } else {
                d0d d0dVar = this.a;
                xia xiaVarB = ((n4b) (d0dVar != null ? d0dVar : null).B.getValue()).b(o2Var, this.G0);
                if (xiaVarB != null) {
                    o2 o2Var2 = (o2) xiaVarB.a;
                    o10 o10Var = (o10) xiaVarB.b;
                    if (o2Var2 != null && o10Var != null) {
                        arrayList2.add(o2Var2);
                        arrayList.add(o10Var);
                    }
                }
            }
        }
        String str = this.D0;
        if ((str == null || str.length() == 0) && arrayList2.isEmpty()) {
            return null;
        }
        this.F0 = arrayList2;
        p10 p10Var = new p10();
        p10Var.a = arrayList;
        jj7 jj7VarC = p10Var.c();
        uo8 uo8Var = new uo8();
        uo8Var.n = jj7VarC;
        if (!r1g.p(str)) {
            uo8Var.g = str;
        }
        List list = this.E0;
        if (list != null && !list.isEmpty()) {
            uo8Var.F = list;
        }
        return uo8Var;
    }

    @Override // defpackage.f1d
    public final long z(long j, i22 i22Var) {
        vo8 vo8Var;
        int i;
        int i2;
        long jZ = super.z(j, i22Var);
        vo8 vo8VarQ = o().q(j);
        if (vo8VarQ == null) {
            return 0L;
        }
        int size = this.F0.size();
        int i3 = 0;
        while (i3 < size) {
            o2 o2Var = (o2) this.F0.get(i3);
            String str = vo8VarQ.D0.u(i3).q;
            if (o2Var instanceof r65) {
                r65 r65Var = (r65) o2Var;
                i = size;
                i2 = i3;
                vo8Var = vo8VarQ;
                u().b(new t65(((j2b) p()).a.n(), r65Var.b, str, j, i22Var.a, r65Var.Y));
            } else {
                vo8Var = vo8VarQ;
                i = size;
                i2 = i3;
                if (!(o2Var instanceof nz)) {
                    d0d d0dVar = this.a;
                    if (d0dVar == null) {
                        d0dVar = null;
                    }
                    ((uc5) d0dVar.b.getValue()).c(o2Var, j, i22Var.a, str);
                }
            }
            i3 = i2 + 1;
            size = i;
            vo8VarQ = vo8Var;
        }
        return jZ;
    }
}

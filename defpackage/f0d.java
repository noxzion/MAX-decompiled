package defpackage;

import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class f0d extends c0d {
    public final long b;
    public final boolean c;
    public final String o = f0d.class.getName();

    public f0d(long j, boolean z) {
        this.b = j;
        this.c = z;
    }

    @Override // defpackage.c0d
    public final void x() throws Throwable {
        ArrayList arrayList;
        o62 o62Var;
        ArrayList arrayList2;
        StringBuilder sb = new StringBuilder("process, chatsIds = ");
        long j = this.b;
        sb.append(j);
        sb.append(" , forAll = ");
        boolean z = this.c;
        sb.append(z);
        udd.q(this.o, sb.toString());
        if (j == 0) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        i22 i22VarB = d().B(j);
        if (i22VarB == null) {
            return;
        }
        o62 o62Var2 = i22VarB.b;
        long j2 = o62Var2.k;
        o().y(this.b, j2, ls8.DELETED);
        d().v(j);
        t52 t52VarD = d();
        t52VarD.getClass();
        z52 z52Var = z52.o;
        long j3 = i22VarB.a;
        t52VarD.c(j3, z52Var);
        t52VarD.h(j3, false, new ak0(18));
        pk pkVarA = a();
        boolean z2 = i22VarB.D() || z;
        gy9 gy9Var = (gy9) pkVarA;
        long j4 = i22VarB.a;
        if (gy9Var.o(j4)) {
            arrayList = arrayList3;
            o62Var = o62Var2;
            gy9.w(gy9Var, new p42(((j2b) gy9Var.z()).a.n(), j4, o62Var2.a, j2, z2));
        } else {
            arrayList = arrayList3;
            o62Var = o62Var2;
        }
        t().c(new q42(j));
        tf3 tf3VarK = i22VarB.k();
        if (tf3VarK != null) {
            arrayList2 = arrayList;
            arrayList2.add(Long.valueOf(tf3VarK.n()));
        } else {
            arrayList2 = arrayList;
        }
        um7 um7VarM = m();
        o().i(j);
        um7VarM.getClass();
        d0d d0dVar = this.a;
        if (d0dVar == null) {
            d0dVar = null;
        }
        ((p7a) d0dVar.x.getValue()).a(o62Var.a);
        if (!arrayList2.isEmpty()) {
            t().c(new lp3(arrayList2));
        }
        t().c(new mw2(Collections.singletonList(Long.valueOf(j)), true, false, null, null, 124));
    }
}

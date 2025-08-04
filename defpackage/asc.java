package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class asc implements csc {
    public final t52 a;
    public final di3 b;
    public final kn3 c;
    public final gsc d;
    public final boolean e;

    public asc(t52 t52Var, di3 di3Var, kn3 kn3Var, gsc gscVar, boolean z) {
        this.a = t52Var;
        this.b = di3Var;
        this.c = kn3Var;
        this.d = gscVar;
        this.e = z;
    }

    @Override // defpackage.csc
    public final List a(String str) {
        List listD;
        gsc gscVar;
        zb9 zb9Var = new zb9((Object) null);
        boolean z = this.e;
        t52 t52Var = this.a;
        if (z) {
            yz yzVar = t52.I;
            ArrayList arrayListC = t52Var.C(t52.M, true, null);
            Collections.sort(arrayListC, yzVar);
            listD = Collections.unmodifiableList(arrayListC);
        } else {
            listD = t52Var.D(t52.I);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listD.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            gscVar = this.d;
            if (!zHasNext) {
                break;
            }
            Object next = it.next();
            if (gscVar.f((i22) next, str)) {
                arrayList.add(next);
            }
        }
        if (arrayList.size() > 1) {
            t23.J(arrayList, new gu6(13));
        }
        ArrayList arrayList2 = new ArrayList(q23.H(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            i22 i22Var = (i22) it2.next();
            tf3 tf3VarK = i22Var.k();
            if (tf3VarK != null) {
                zb9Var.a(tf3VarK.n());
            }
            arrayList2.add(gscVar.a(i22Var, str));
        }
        ArrayList arrayList3 = new ArrayList(arrayList2);
        List listK = this.b.k();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : listK) {
            tf3 tf3Var = (tf3) obj;
            if (!zb9Var.d(tf3Var.n()) && gscVar.g(tf3Var, str)) {
                arrayList4.add(obj);
            }
        }
        kn3 kn3Var = this.c;
        kn3Var.getClass();
        t23.J(arrayList4, new i63(2, kn3Var));
        ArrayList arrayList5 = new ArrayList(q23.H(arrayList4, 10));
        Iterator it3 = arrayList4.iterator();
        while (it3.hasNext()) {
            arrayList5.add(gscVar.b((tf3) it3.next(), str));
        }
        arrayList3.addAll(arrayList5);
        return arrayList3;
    }
}

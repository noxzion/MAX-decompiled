package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class wta extends taf {
    public static final /* synthetic */ k77[] Y;
    public final e3 X;
    public final t0c b;
    public final fp3 c;
    public final grd o;

    static {
        hc9 hc9Var = new hc9(wta.class, "searchJob", "getSearchJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        Y = new k77[]{hc9Var};
    }

    public wta(ok3 ok3Var, t97 t97Var, t97 t97Var2) {
        w09 w09Var = new w09(ok3Var.a(), this, 4);
        hw4 hw4Var = hw4.a;
        this.b = ez3.d0(w09Var, this.a, ucd.a, hw4Var);
        fp3 fp3Var = new fp3(this.a, ok3Var.a(), null, t97Var, t97Var2);
        this.c = fp3Var;
        this.o = hrd.a(null);
        this.X = hwf.t();
        ok3Var.b();
        ez3.N(new ck5(fp3Var.i, new tta(this, null), 5), this.a);
    }

    public static final List q(wta wtaVar, bk3 bk3Var) {
        ArrayList arrayList;
        ArrayList arrayList2;
        wtaVar.getClass();
        if (bk3Var.b()) {
            return hw4.a;
        }
        lg7 lg7VarC = hwf.c();
        List<lk3> list = bk3Var.a;
        if (list != null) {
            arrayList = new ArrayList(q23.H(list, 10));
            for (lk3 lk3Var : list) {
                long j = lk3Var.a;
                CharSequence charSequence = lk3Var.X;
                arrayList.add(new ira(j, j, lk3Var.b, charSequence != null ? new lge(charSequence) : null, lk3Var.Z, false, lk3Var.x0, new zta(j, yta.b), lk3Var.y0, true));
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            lg7VarC.addAll(arrayList);
        }
        List<lk3> list2 = bk3Var.c;
        if (list2 != null) {
            arrayList2 = new ArrayList(q23.H(list2, 10));
            for (lk3 lk3Var2 : list2) {
                long j2 = lk3Var2.a;
                CharSequence charSequence2 = lk3Var2.X;
                arrayList2.add(new ira(j2, j2, lk3Var2.b, charSequence2 != null ? new lge(charSequence2) : null, lk3Var2.Z, false, lk3Var2.x0, new zta(j2, yta.c), lk3Var2.y0, true));
            }
        } else {
            arrayList2 = null;
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            lg7VarC.addAll(arrayList2);
        }
        return hwf.a(lg7VarC);
    }
}

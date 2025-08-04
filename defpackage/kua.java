package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class kua extends taf {
    public static final /* synthetic */ k77[] w0;
    public final t97 X;
    public final grd Y = hrd.a(null);
    public final e3 Z = hwf.t();
    public final long b;
    public final dk8 c;
    public final dl8 o;

    static {
        hc9 hc9Var = new hc9(kua.class, "searchJob", "getSearchJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        w0 = new k77[]{hc9Var};
    }

    public kua(long j, dk8 dk8Var, dl8 dl8Var, t97 t97Var) {
        this.b = j;
        this.c = dk8Var;
        this.o = dl8Var;
        this.X = t97Var;
        pk8 pk8Var = (pk8) dk8Var;
        if (pk8Var.g.compareAndSet(false, true)) {
            xs7.E(pk8Var.f, null, null, new ok8(pk8Var, null), 3);
        }
        ez3.N(new ck5(((pk8) dl8Var).l, new hua(this, null), 5), this.a);
    }

    public static final ArrayList q(kua kuaVar, List list) {
        kuaVar.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            ira iraVar = (ira) obj;
            i22 i22Var = (i22) ((aw2) ((bv2) kuaVar.X.getValue())).m(kuaVar.b).a.getValue();
            if (i22Var != null) {
                ArrayList arrayListI = i22Var.i();
                if (!arrayListI.isEmpty()) {
                    Iterator it = arrayListI.iterator();
                    while (it.hasNext()) {
                        if (((tf3) it.next()).n() == iraVar.a) {
                            break;
                        }
                    }
                }
            }
            arrayList.add(obj);
        }
        return arrayList;
    }

    public final boolean r() {
        i22 i22Var;
        long j = this.b;
        return j > 0 && (i22Var = (i22) ((aw2) ((bv2) this.X.getValue())).m(j).a.getValue()) != null && (i22Var.i().isEmpty() ^ true);
    }
}

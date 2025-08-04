package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* loaded from: classes2.dex */
public final /* synthetic */ class lxc implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lxc(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        boolean z;
        switch (this.a) {
            case 0:
                eu0 eu0Var = (eu0) this.c;
                urd.J((uw6) obj, (String) this.b, eu0Var.a, eu0Var.b, true);
                return jue.a;
            case 1:
                b1d b1dVar = (b1d) this.b;
                j7c j7cVar = (j7c) this.c;
                List list = (List) obj;
                if (!list.isEmpty()) {
                    pk pkVarA = b1dVar.a();
                    boolean z2 = b1dVar.b;
                    gy9 gy9Var = (gy9) pkVarA;
                    gy9Var.getClass();
                    if (!list.isEmpty()) {
                        ArrayList arrayListX0 = o23.x0(list, 100, 100);
                        int size = arrayListX0.size();
                        long[] jArr = new long[size];
                        for (int i = 0; i < size; i++) {
                            jArr[i] = gy9.v(gy9Var, new an7(((j2b) gy9Var.z()).a.n(), (List) arrayListX0.get(i), false, z2));
                        }
                    }
                    j7cVar.a = list.size() + j7cVar.a;
                    String str = b1dVar.o;
                    fn6 fn6Var = udd.e;
                    if (fn6Var != null && fn6Var.c()) {
                        fn6Var.d(tn7.X, str, wn6.h(list.size(), "sending events entries count="), null);
                    }
                }
                return jue.a;
            case 2:
                ve5 ve5Var = new ve5((String) this.b);
                qcd qcdVar = (qcd) this.c;
                return new x97(qcdVar.a, ve5Var, qcdVar.c, null);
            case 3:
                tf3 tf3Var = (tf3) obj;
                int iOrdinal = ((fkd) this.b).b.ordinal();
                boolean zC = true;
                if (iOrdinal != 0 && iOrdinal == 1) {
                    zC = ((i22) this.c).C(tf3Var.n());
                }
                return Boolean.valueOf(zC);
            case 4:
                tf3 tf3Var2 = (tf3) obj;
                if (((Set) this.b).contains(Long.valueOf(tf3Var2.n()))) {
                    if (!tf3Var2.t()) {
                        ((pb5) this.c).getClass();
                    }
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 5:
                bh2 bh2Var = (bh2) obj;
                uj3 uj3Var = bh2Var.a;
                String strC = ehe.c(uj3Var.A0);
                ArrayList arrayList = new ArrayList();
                List list2 = bh2Var.a.X;
                kd8 kd8Var = (kd8) this.c;
                kd8Var.getClass();
                kd8.n(arrayList, list2);
                return ((f2b) kd8Var.b).f(uj3Var.a, arrayList, strC, (String) this.b, uj3Var.d(fj0.c), fu7.l(bh2Var.b), ((ywc) ((t97) kd8Var.X).getValue()).a(uj3Var.a));
            case 6:
                if (((SharedPreferences) ((t97) ((ul7) this.c).b).getValue()).getString((String) this.b, null) == null) {
                    return null;
                }
                throw new el9("An operation is not implemented: Указать тут задачу  с кастомными темами");
            case 7:
                return new ase(obj, (u16) this.b, (u16) this.c);
            default:
                urd.O((m00) obj, (g10) this.b, ((lqc) ((f03) ((nve) this.c).c.getValue())).m());
                return jue.a;
        }
    }

    public /* synthetic */ lxc(Object obj, String str, int i) {
        this.a = i;
        this.c = obj;
        this.b = str;
    }
}

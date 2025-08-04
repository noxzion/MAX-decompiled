package defpackage;

import android.content.res.Resources;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import ru.ok.messages.media.attaches.ActAttachesView;

/* loaded from: classes2.dex */
public final /* synthetic */ class xc2 implements of3, bid {
    public final /* synthetic */ bd2 a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ xc2(bd2 bd2Var, boolean z) {
        this.a = bd2Var;
        this.b = z;
    }

    @Override // defpackage.of3
    public void accept(Object obj) throws Resources.NotFoundException {
        yc2 yc2VarE;
        h62 h62Var;
        t52 t52Var;
        List list = (List) obj;
        bd2 bd2Var = this.a;
        bd2Var.getClass();
        udd.q("bd2", "onLoad: count " + list.size());
        boolean z = this.b;
        if (z) {
            bd2Var.k = true;
            bd2Var.d.clear();
            bd2Var.e.clear();
        }
        ArrayList arrayListA = bd2Var.a(list, false);
        for (ad2 ad2Var : bd2Var.o) {
            if (ad2Var != null) {
                ((ActAttachesView) ad2Var).l0(arrayListA);
            }
        }
        long j = bd2Var.a;
        t52 t52Var2 = bd2Var.q;
        i22 i22VarB = t52Var2.B(j);
        if (i22VarB != null) {
            o62 o62Var = i22VarB.b;
            ArrayList arrayListD = o62Var.n.d(md4.REGULAR);
            Set set = bd2Var.g;
            if (!t52.K(o62Var, set) || (h62Var = t52.H(o62Var, set).a) == null) {
                h62Var = null;
            }
            if (h62Var == null) {
                h62 h62Var2 = (h62) oyb.z(arrayListD).b;
                if (h62Var2 != null) {
                    t52Var2.h(j, false, new xz(t52Var2, set, h62Var2, 3));
                }
            } else {
                Iterator it = arrayListD.iterator();
                while (it.hasNext()) {
                    h62 h62Var3 = (h62) it.next();
                    h62 h62VarA = h62Var.c().a();
                    long j2 = h62Var3.a;
                    boolean zI = oyb.I(j2, h62VarA);
                    long j3 = h62Var3.b;
                    if (zI) {
                        t52Var = t52Var2;
                        if (j3 > h62VarA.b) {
                            p7 p7VarC = h62VarA.c();
                            p7VarC.b(j3);
                            h62VarA = p7VarC.a();
                        }
                    } else {
                        t52Var = t52Var2;
                    }
                    if (oyb.I(j3, h62VarA) && j2 < h62VarA.a) {
                        p7 p7VarC2 = h62VarA.c();
                        if (j2 == -1) {
                            udd.S("Chunk.Builder", "", new IllegalStateException("start time is -1"));
                        }
                        p7VarC2.b = j2;
                        h62VarA = p7VarC2.a();
                    }
                    if (h62VarA.a != h62Var.a || h62VarA.b != h62Var.b) {
                        t52Var2 = t52Var;
                        t52Var2.h(j, false, new xz(t52Var2, set, h62VarA, 3));
                        break;
                    }
                    t52Var2 = t52Var;
                }
            }
        }
        if (!z) {
            bd2Var.b(true);
            return;
        }
        i22 i22VarB2 = t52Var2.B(j);
        if (i22VarB2 == null || !i22VarB2.b.g() || (yc2VarE = bd2Var.e(false)) == null) {
            return;
        }
        bd2Var.f(yc2VarE);
    }

    @Override // defpackage.bid
    public void j(ihd ihdVar) {
        bd2 bd2Var = this.a;
        bd2Var.getClass();
        List listEmptyList = Collections.emptyList();
        i22 i22VarB = bd2Var.q.B(bd2Var.a);
        if (i22VarB != null) {
            to8 to8Var = bd2Var.r;
            boolean z = this.b;
            hb2 hb2Var = bd2Var.s;
            if (z) {
                hb2Var.getClass();
                listEmptyList = hb2Var.f.b(((hz3) to8Var.a).c.l(bd2Var.a, Long.MAX_VALUE, bd2Var.f, null, true));
            } else {
                long j = bd2Var.b;
                long j2 = 0;
                if (j > 0) {
                    vo8 vo8VarQ = to8Var.q(j);
                    if (vo8VarQ != null) {
                        j2 = vo8VarQ.o;
                    }
                } else {
                    xm8 xm8Var = i22VarB.c;
                    j2 = xm8Var == null ? Long.MAX_VALUE : xm8Var.a.o;
                }
                hb2Var.getClass();
                long j3 = bd2Var.a;
                nec necVar = ((hz3) to8Var.a).c;
                Set set = bd2Var.f;
                ArrayList arrayListL = necVar.l(j3, j2, set, 40, true);
                ArrayList arrayListL2 = ((hz3) to8Var.a).c.l(j3, j2, set, 40, false);
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(arrayListL);
                arrayList.addAll(arrayListL2);
                TreeSet treeSet = new TreeSet(new yz(11));
                treeSet.addAll(arrayList);
                arrayList.clear();
                arrayList.addAll(treeSet);
                Collections.sort(arrayList, new yz(12));
                listEmptyList = !arrayList.isEmpty() ? hb2Var.f.b(arrayList) : Collections.emptyList();
            }
        }
        Iterator it = listEmptyList.iterator();
        while (it.hasNext()) {
            bd2Var.t.e(((xm8) it.next()).a);
        }
        ihdVar.a(listEmptyList);
    }
}

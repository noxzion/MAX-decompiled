package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class gt extends ol implements qce {
    public final long[] X;
    public final int o;

    public gt(int i, long j, long[] jArr) {
        super(j);
        this.o = i;
        this.X = jArr;
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) throws InterruptedException {
        int i = 2;
        int i2 = 1;
        ht htVar = (ht) lbeVar;
        int i3 = this.o;
        int iT = hr1.t(i3);
        if (iT == 1) {
            pl plVar = this.c;
            if (plVar == null) {
                plVar = null;
            }
            zsd zsdVar = (zsd) plVar.n.getValue();
            List list = htVar.c;
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(fu7.r((psd) it.next()));
            }
            zsdVar.e(arrayList);
            pl plVar2 = this.c;
            if (plVar2 == null) {
                plVar2 = null;
            }
            l95 l95Var = (l95) plVar2.q.getValue();
            List list2 = htVar.c;
            ArrayList arrayList2 = new ArrayList(q23.H(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Long.valueOf(((psd) it2.next()).k));
            }
            l95Var.e(arrayList2);
        } else if (iT == 2) {
            pl plVar3 = this.c;
            if (plVar3 == null) {
                plVar3 = null;
            }
            lud ludVar = (lud) plVar3.o.getValue();
            List<ytd> list3 = htVar.o;
            ludVar.getClass();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            for (ytd ytdVar : list3) {
                arrayList3.addAll(((zsd) ludVar.b).c(ytdVar.h));
                arrayList4.add(lud.e(ytdVar));
            }
            if (!arrayList3.isEmpty()) {
                ek8.U(arrayList3);
                Iterator it3 = ek8.Z(arrayList3).iterator();
                while (it3.hasNext()) {
                    ludVar.c.c(2, (List) it3.next());
                }
            }
            if (!arrayList4.isEmpty()) {
                nud nudVar = ludVar.a;
                nudVar.getClass();
                iu7.a0(new w63(new au9(ms9.j(arrayList4), new xsd(25), 3).v(), i, new kud(nudVar, i2)).l(), z3d.j, new d52(26, arrayList4), new b95(6, arrayList4));
            }
            pl plVar4 = this.c;
            if (plVar4 == null) {
                plVar4 = null;
            }
            l95 l95Var2 = (l95) plVar4.q.getValue();
            List list4 = htVar.o;
            ArrayList arrayList5 = new ArrayList(q23.H(list4, 10));
            Iterator it4 = list4.iterator();
            while (it4.hasNext()) {
                arrayList5.add(Long.valueOf(((ytd) it4.next()).a));
            }
            l95Var2.e(arrayList5);
        }
        pl plVar5 = this.c;
        (plVar5 != null ? plVar5 : null).b().c(new jt(i3, this.a, cs.f0(this.X)));
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        udd.s("gt", uaeVar.toString(), null);
    }

    @Override // defpackage.ol
    public final ibe i() {
        return new dt(this.o, this.X);
    }
}

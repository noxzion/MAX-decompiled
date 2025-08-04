package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final /* synthetic */ class vsd implements j26, of3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ zsd b;

    public /* synthetic */ vsd(zsd zsdVar, int i) {
        this.a = i;
        this.b = zsdVar;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        this.b.e((List) obj);
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        zsd zsdVar = this.b;
        int i = 2;
        int i2 = this.a;
        List<f2c> list = (List) obj;
        zsdVar.getClass();
        switch (i2) {
            case 0:
                ArrayList arrayList = new ArrayList();
                for (f2c f2cVar : list) {
                    if (f2cVar instanceof utd) {
                        arrayList.add(Long.valueOf(((utd) f2cVar).c));
                    }
                }
                ArrayList arrayListC = zsdVar.c(arrayList);
                if (!arrayListC.isEmpty()) {
                    zsdVar.d(arrayListC).e();
                }
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Long l = (Long) it.next();
                    l.getClass();
                    osd osdVar = (osd) zsdVar.a.get(l);
                    if (osdVar != null) {
                        arrayList2.add(osdVar);
                    }
                }
                return arrayList2;
            default:
                udd.p("zsd", "loadNetworkStickersSingle: ids=%s", list);
                phd phdVarH = ((gy9) ((pk) zsdVar.f.get())).L(new dt(2, ek8.n(list)), zsdVar.g).h(new mb1(13, ht.class)).h(new xsd(5)).h(new xsd(6));
                lce lceVar = (lce) zsdVar.i.get();
                lceVar.getClass();
                return new mhd(phdVarH.j(new ice(lceVar, 2, 0)), new vsd(zsdVar, i), 2);
        }
    }
}

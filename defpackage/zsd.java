package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class zsd implements pud {
    public final ConcurrentHashMap a = new ConcurrentHashMap();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final nj4 c;
    public final g2b d;
    public final nj4 e;
    public final nj4 f;
    public final qmc g;
    public final qmc h;
    public final nj4 i;
    public final nj4 j;
    public pn1 k;
    public final jk0 l;

    public zsd(nj4 nj4Var, g2b g2bVar, nj4 nj4Var2, nj4 nj4Var3, qmc qmcVar, qmc qmcVar2, nj4 nj4Var4, nj4 nj4Var5) {
        new ConcurrentHashMap();
        this.l = jk0.z(Collections.emptyList());
        this.c = nj4Var;
        this.d = g2bVar;
        this.e = nj4Var2;
        this.f = nj4Var3;
        this.g = qmcVar;
        this.h = qmcVar2;
        this.i = nj4Var4;
        this.j = nj4Var5;
    }

    public final au9 a() {
        return new au9(((v2c) this.j.get()).b().a(Collections.singletonList(r2c.STICKER)), new vsd(this, 0), 3);
    }

    public final phd b(List list) {
        int i = 0;
        int i2 = 3;
        udd.p("zsd", "getStickersByIds: ids count=%d", Integer.valueOf(list.size()));
        return new lx7(new phd(new au9(new ps9(ms9.j(this.a.entrySet()), new d52(24, list), 1), new xsd(1), i2).v(), new wsd(this, list, i), i), new dd9(i2), i2).w(new jce(list, new lpa(29)));
    }

    public final ArrayList c(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            l.getClass();
            if (((osd) this.a.get(l)) == null) {
                arrayList.add(l);
            }
        }
        return arrayList;
    }

    public final yhd d(List list) {
        udd.p("zsd", "loadNetworkStickers: %s", list);
        ek8.U(list);
        lx7 lx7VarF = ms9.j(ek8.Z(list)).f(new vsd(this, 1));
        ArrayList arrayList = new ArrayList();
        return new us9(lx7VarF, new b36(arrayList), new xsd(3)).m(this.g);
    }

    public final synchronized void e(List list) {
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                osd osdVar = (osd) it.next();
                this.a.put(Long.valueOf(osdVar.a), osdVar);
            }
            tic.a(new sz(this, 13, list), this.h, null, new xsd(7), null);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void f() {
        if (!lp.Q(((mg5) ((bf5) this.e.get())).p(), this.b)) {
            udd.q("zsd", "Failed to store initial showcase");
        }
    }

    public final void g(List list) {
        ConcurrentHashMap concurrentHashMap;
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            concurrentHashMap = this.b;
            if (!zHasNext) {
                break;
            }
            wsc wscVar = (wsc) it.next();
            Iterator it2 = concurrentHashMap.entrySet().iterator();
            while (it2.hasNext()) {
                if (((String) ((Map.Entry) it2.next()).getKey()).equals(wscVar.b)) {
                    it2.remove();
                }
            }
        }
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            wsc wscVar2 = (wsc) it3.next();
            int i = wscVar2.a;
            String str = wscVar2.b;
            if (i == 3) {
                if (!((oud) wscVar2).c.isEmpty()) {
                    concurrentHashMap.put(str, wscVar2);
                }
            } else if (i == 2 && !((dwd) wscVar2).c.isEmpty()) {
                concurrentHashMap.put(str, wscVar2);
            }
        }
        this.l.c(concurrentHashMap.values());
    }

    public final void h(List list) {
        int i = 0;
        udd.q("zsd", "Update recent section");
        for (int i2 = 0; i2 < list.size(); i2++) {
            wsc wscVar = (wsc) list.get(i2);
            if ("RECENT".equals(wscVar.b) && wscVar.a == 4) {
                tic.b(this.k);
                v2c v2cVar = (v2c) this.j.get();
                v2cVar.getClass();
                List list2 = ((w2c) wscVar).c;
                udd.p("v2c", "Replace recents. New size = %d", Integer.valueOf(list2.size()));
                n2c n2cVarB = v2cVar.b();
                f73 f73VarK = new w63(n2cVarB.b(), 2, new m2c(n2cVarB, (ArrayList) list2, i)).k(this.h);
                pn1 pn1Var = new pn1(new xsd(10), 0, new d74(9));
                f73VarK.i(pn1Var);
                this.k = pn1Var;
                return;
            }
        }
    }
}

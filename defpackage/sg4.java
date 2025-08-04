package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public final class sg4 {
    public static final lzc f;
    public final xwb a;
    public final dma b;
    public List c = Collections.emptyList();
    public Map d = Collections.emptyMap();
    public boolean e = false;

    static {
        lzc lzcVar = new lzc();
        f = lzcVar;
        lzcVar.a = true;
    }

    public sg4(xwb xwbVar, iue iueVar) {
        this.a = xwbVar;
        this.b = iueVar;
    }

    public final void a(List list) {
        List<f31> listEmptyList = this.e ? Collections.emptyList() : this.c;
        HashMap map = new HashMap();
        for (f31 f31Var : listEmptyList) {
            map.put(f31Var.a, f31Var);
        }
        HashMap map2 = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            f31 f31Var2 = (f31) it.next();
            map2.put(f31Var2.a, f31Var2);
        }
        ArrayList arrayList = new ArrayList();
        for (xm1 xm1Var : map2.keySet()) {
            f31 f31Var3 = (f31) map.get(xm1Var);
            f31 f31Var4 = (f31) map2.get(xm1Var);
            if (f31Var4 != null && (f31Var3 == null || !f31Var3.b.equals(f31Var4.b))) {
                xm1 xm1Var2 = f31Var4.a;
                o3f o3fVar = f31Var4.b;
                lzc lzcVar = new lzc();
                lzcVar.d = o3fVar.c != 1 ? 2 : 1;
                lzcVar.b = o3fVar.a;
                lzcVar.c = o3fVar.b;
                lzcVar.a = false;
                arrayList.add(new mzc(xm1Var2, lzcVar));
            }
        }
        for (xm1 xm1Var3 : map.keySet()) {
            f31 f31Var5 = (f31) map.get(xm1Var3);
            if (f31Var5 != null && !map2.containsKey(xm1Var3)) {
                arrayList.add(new mzc(f31Var5.a, f));
            }
        }
        boolean z = this.e;
        if (!arrayList.isEmpty()) {
            gve gveVar = new gve(arrayList, z);
            dhc dhcVarB = ((iue) this.b).F0.B();
            rg4 rg4Var = new rg4(this, 0);
            rg4 rg4Var2 = new rg4(this, 1);
            bhc bhcVar = new bhc(gveVar);
            bhcVar.c = rg4Var;
            bhcVar.d = rg4Var2;
            dhcVarB.d(new bhc(bhcVar));
        }
        this.c = list;
        HashMap map3 = new HashMap();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            f31 f31Var6 = (f31) it2.next();
            ge1 ge1Var = f31Var6.a.b;
            Set hashSet = (Set) map3.get(ge1Var);
            if (hashSet == null) {
                hashSet = new HashSet();
                map3.put(ge1Var, hashSet);
            }
            hashSet.add(f31Var6.a);
        }
        this.d = map3;
        this.e = false;
    }
}

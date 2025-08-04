package defpackage;

import android.content.Context;
import android.util.ArrayMap;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Map;

/* loaded from: classes.dex */
public final class ls1 implements sye {
    public final si4 b;

    public ls1(Context context) {
        this.b = si4.b(context);
    }

    @Override // defpackage.sye
    public final ia3 a(rye ryeVar, int i) {
        fc9 fc9VarC = fc9.c();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        HashSet hashSet = new HashSet();
        fc9 fc9VarC2 = fc9.c();
        ArrayList arrayList = new ArrayList();
        nc9 nc9VarA = nc9.a();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int iOrdinal = ryeVar.ordinal();
        int i2 = iOrdinal != 0 ? iOrdinal != 3 ? 1 : 3 : i == 2 ? 5 : 1;
        z80 z80Var = pye.k0;
        ArrayList arrayList5 = new ArrayList(linkedHashSet);
        ArrayList arrayList6 = new ArrayList(arrayList2);
        ArrayList arrayList7 = new ArrayList(arrayList3);
        ArrayList arrayList8 = new ArrayList(arrayList4);
        ArrayList arrayList9 = new ArrayList(hashSet);
        hga hgaVarA = hga.a(fc9VarC2);
        ArrayList arrayList10 = new ArrayList(arrayList);
        s9e s9eVar = s9e.b;
        ArrayMap arrayMap = new ArrayMap();
        Map map = nc9VarA.a;
        for (String str : map.keySet()) {
            arrayMap.put(str, map.get(str));
        }
        fc9VarC.j(z80Var, new c2d(arrayList5, arrayList6, arrayList7, arrayList8, new pw1(arrayList9, hgaVarA, i2, false, arrayList10, false, new s9e(arrayMap), null), null, null, 0, null));
        fc9VarC.j(pye.m0, ks1.a);
        HashSet hashSet2 = new HashSet();
        fc9 fc9VarC3 = fc9.c();
        ArrayList arrayList11 = new ArrayList();
        nc9 nc9VarA2 = nc9.a();
        int iOrdinal2 = ryeVar.ordinal();
        int i3 = iOrdinal2 != 0 ? iOrdinal2 != 3 ? 1 : 3 : i == 2 ? 5 : 2;
        z80 z80Var2 = pye.l0;
        ArrayList arrayList12 = new ArrayList(hashSet2);
        hga hgaVarA2 = hga.a(fc9VarC3);
        ArrayList arrayList13 = new ArrayList(arrayList11);
        s9e s9eVar2 = s9e.b;
        ArrayMap arrayMap2 = new ArrayMap();
        Map map2 = nc9VarA2.a;
        for (String str2 : map2.keySet()) {
            arrayMap2.put(str2, map2.get(str2));
        }
        fc9VarC.j(z80Var2, new pw1(arrayList12, hgaVarA2, i3, false, arrayList13, false, new s9e(arrayMap2), null));
        fc9VarC.j(pye.n0, ryeVar == rye.a ? dq6.c : rr1.a);
        rye ryeVar2 = rye.b;
        si4 si4Var = this.b;
        if (ryeVar == ryeVar2) {
            fc9VarC.j(br6.H, si4Var.e());
        }
        fc9VarC.j(br6.C, Integer.valueOf(si4Var.c(true).getRotation()));
        if (ryeVar == rye.o || ryeVar == rye.X) {
            fc9VarC.j(pye.q0, Boolean.TRUE);
        }
        return hga.a(fc9VarC);
    }
}

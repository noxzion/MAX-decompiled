package defpackage;

import android.util.ArrayMap;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;

/* loaded from: classes.dex */
public final class xw1 {
    public final pw1 a;

    public xw1() {
        HashSet hashSet = new HashSet();
        fc9 fc9VarC = fc9.c();
        ArrayList arrayList = new ArrayList();
        nc9 nc9VarA = nc9.a();
        ArrayList arrayList2 = new ArrayList(hashSet);
        hga hgaVarA = hga.a(fc9VarC);
        ArrayList arrayList3 = new ArrayList(arrayList);
        s9e s9eVar = s9e.b;
        ArrayMap arrayMap = new ArrayMap();
        Map map = nc9VarA.a;
        for (String str : map.keySet()) {
            arrayMap.put(str, map.get(str));
        }
        this.a = new pw1(arrayList2, hgaVarA, -1, false, arrayList3, false, new s9e(arrayMap), null);
    }
}

package defpackage;

import android.hardware.camera2.params.InputConfiguration;
import android.util.ArrayMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class c2d {
    public static final List j = Arrays.asList(1, 5, 3);
    public final List a;
    public final ra0 b;
    public final List c;
    public final List d;
    public final List e;
    public final a2d f;
    public final pw1 g;
    public final int h;
    public final InputConfiguration i;

    public c2d(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, pw1 pw1Var, a2d a2dVar, InputConfiguration inputConfiguration, int i, ra0 ra0Var) {
        this.a = arrayList;
        this.c = Collections.unmodifiableList(arrayList2);
        this.d = Collections.unmodifiableList(arrayList3);
        this.e = Collections.unmodifiableList(arrayList4);
        this.f = a2dVar;
        this.g = pw1Var;
        this.i = inputConfiguration;
        this.h = i;
        this.b = ra0Var;
    }

    public static c2d a() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(0);
        ArrayList arrayList3 = new ArrayList(0);
        ArrayList arrayList4 = new ArrayList(0);
        HashSet hashSet = new HashSet();
        fc9 fc9VarC = fc9.c();
        ArrayList arrayList5 = new ArrayList();
        nc9 nc9VarA = nc9.a();
        ArrayList arrayList6 = new ArrayList(hashSet);
        hga hgaVarA = hga.a(fc9VarC);
        ArrayList arrayList7 = new ArrayList(arrayList5);
        s9e s9eVar = s9e.b;
        ArrayMap arrayMap = new ArrayMap();
        Map map = nc9VarA.a;
        for (String str : map.keySet()) {
            arrayMap.put(str, map.get(str));
        }
        return new c2d(arrayList, arrayList2, arrayList3, arrayList4, new pw1(arrayList6, hgaVarA, -1, false, arrayList7, false, new s9e(arrayMap), null), null, null, 0, null);
    }

    public final List b() {
        ArrayList arrayList = new ArrayList();
        for (ra0 ra0Var : this.a) {
            arrayList.add(ra0Var.a);
            Iterator it = ra0Var.b.iterator();
            while (it.hasNext()) {
                arrayList.add((xc4) it.next());
            }
        }
        return Collections.unmodifiableList(arrayList);
    }
}

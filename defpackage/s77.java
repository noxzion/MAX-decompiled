package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes2.dex */
public final class s77 implements Serializable {
    public final Object a;

    public s77(String str) {
        this.a = str;
    }

    public void a(Object obj, Object obj2) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.a;
        List arrayList = (List) linkedHashMap.get(obj);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(obj, arrayList);
        }
        arrayList.add(obj2);
    }

    public int b() {
        Iterator it = ((LinkedHashMap) this.a).values().iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((List) it.next()).size();
        }
        return size;
    }

    public s77(f71 f71Var) {
        this.a = f71Var.a;
    }

    public s77() {
        this.a = new LinkedHashMap();
    }
}

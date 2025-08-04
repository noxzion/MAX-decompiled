package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public abstract class ju7 extends gt0 {
    public static Object Q(Map map, Object obj) {
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    public static HashMap R(wia... wiaVarArr) {
        HashMap map = new HashMap(S(wiaVarArr.length));
        for (wia wiaVar : wiaVarArr) {
            map.put(wiaVar.a, wiaVar.b);
        }
        return map;
    }

    public static int S(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((i / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static Map T(wia... wiaVarArr) {
        if (wiaVarArr.length <= 0) {
            return iw4.a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(S(wiaVarArr.length));
        for (wia wiaVar : wiaVarArr) {
            linkedHashMap.put(wiaVar.a, wiaVar.b);
        }
        return linkedHashMap;
    }

    public static void U(List list, Map map) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wia wiaVar = (wia) it.next();
            map.put(wiaVar.a, wiaVar.b);
        }
    }

    public static Map V(ArrayList arrayList) {
        iw4 iw4Var = iw4.a;
        int size = arrayList.size();
        if (size == 0) {
            return iw4Var;
        }
        if (size == 1) {
            wia wiaVar = (wia) arrayList.get(0);
            return Collections.singletonMap(wiaVar.a, wiaVar.b);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(S(arrayList.size()));
        U(arrayList, linkedHashMap);
        return linkedHashMap;
    }

    public static Map W(Map map) {
        int size = map.size();
        if (size == 0) {
            return iw4.a;
        }
        if (size != 1) {
            return new LinkedHashMap(map);
        }
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        return Collections.singletonMap(entry.getKey(), entry.getValue());
    }
}

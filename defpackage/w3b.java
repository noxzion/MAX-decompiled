package defpackage;

import android.util.SparseArray;
import java.util.HashMap;

/* loaded from: classes.dex */
public abstract class w3b {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap map = new HashMap();
        b = map;
        map.put(t3b.a, 0);
        map.put(t3b.b, 1);
        map.put(t3b.c, 2);
        for (t3b t3bVar : map.keySet()) {
            a.append(((Integer) b.get(t3bVar)).intValue(), t3bVar);
        }
    }

    public static int a(t3b t3bVar) {
        Integer num = (Integer) b.get(t3bVar);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + t3bVar);
    }

    public static t3b b(int i) {
        t3b t3bVar = (t3b) a.get(i);
        if (t3bVar != null) {
            return t3bVar;
        }
        throw new IllegalArgumentException(wn6.h(i, "Unknown Priority for value "));
    }
}

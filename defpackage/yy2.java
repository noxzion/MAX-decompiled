package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class yy2 {
    public final HashMap a = new HashMap();
    public final Map b;

    public yy2(HashMap map) {
        this.b = map;
        for (Map.Entry entry : map.entrySet()) {
            nb7 nb7Var = (nb7) entry.getValue();
            List arrayList = (List) this.a.get(nb7Var);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.a.put(nb7Var, arrayList);
            }
            arrayList.add((zy2) entry.getKey());
        }
    }

    public static void a(List list, nc7 nc7Var, nb7 nb7Var, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                zy2 zy2Var = (zy2) list.get(size);
                zy2Var.getClass();
                try {
                    int i = zy2Var.a;
                    Method method = zy2Var.b;
                    if (i == 0) {
                        method.invoke(obj, null);
                    } else if (i == 1) {
                        method.invoke(obj, nc7Var);
                    } else if (i == 2) {
                        method.invoke(obj, nc7Var, nb7Var);
                    }
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                } catch (InvocationTargetException e2) {
                    throw new RuntimeException("Failed to call observer method", e2.getCause());
                }
            }
        }
    }
}

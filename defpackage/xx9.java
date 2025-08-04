package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ServiceLoader;

/* loaded from: classes2.dex */
public abstract class xx9 {
    public static final ArrayList a = new ArrayList();

    static {
        Iterator it = ServiceLoader.load(yx9.class, yx9.class.getClassLoader()).iterator();
        while (it.hasNext()) {
            ArrayList arrayList = a;
            hr1.r(it.next());
            arrayList.add(null);
        }
    }
}

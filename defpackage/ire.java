package defpackage;

import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class ire {
    public static final i80 a = new i80();
    public static final ThreadLocal b = new ThreadLocal();
    public static final ArrayList c = new ArrayList();

    public static void a(ViewGroup viewGroup, cre creVar) {
        ArrayList arrayList = c;
        if (arrayList.contains(viewGroup) || !viewGroup.isLaidOut()) {
            return;
        }
        arrayList.add(viewGroup);
        if (creVar == null) {
            creVar = a;
        }
        cre creVarClone = creVar.clone();
        ArrayList arrayList2 = (ArrayList) c().get(viewGroup);
        if (arrayList2 != null && arrayList2.size() > 0) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ((cre) it.next()).C(viewGroup);
            }
        }
        if (creVarClone != null) {
            creVarClone.j(viewGroup, true);
        }
        hr1.r(viewGroup.getTag(job.transition_current_scene));
        viewGroup.setTag(job.transition_current_scene, null);
        hre hreVar = new hre();
        hreVar.a = creVarClone;
        hreVar.b = viewGroup;
        viewGroup.addOnAttachStateChangeListener(hreVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(hreVar);
    }

    public static void b(ViewGroup viewGroup) {
        c.remove(viewGroup);
        ArrayList arrayList = (ArrayList) c().get(viewGroup);
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            ((cre) arrayList2.get(size)).r(viewGroup);
        }
    }

    public static yr c() {
        yr yrVar;
        ThreadLocal threadLocal = b;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        if (weakReference != null && (yrVar = (yr) weakReference.get()) != null) {
            return yrVar;
        }
        yr yrVar2 = new yr();
        threadLocal.set(new WeakReference(yrVar2));
        return yrVar2;
    }
}

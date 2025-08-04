package defpackage;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.a;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class d6c implements dc7 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ d6c(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.dc7
    public final void m(nc7 nc7Var, nb7 nb7Var) throws NoSuchMethodException, SecurityException {
        View view;
        Object obj = this.b;
        switch (this.a) {
            case 0:
                if (nb7Var != nb7.ON_CREATE) {
                    throw new AssertionError("Next event must be ON_CREATE");
                }
                nc7Var.R().f(this);
                zkc zkcVar = (zkc) obj;
                Bundle bundleC = zkcVar.y().c("androidx.savedstate.Restarter");
                if (bundleC == null) {
                    return;
                }
                ArrayList<String> stringArrayList = bundleC.getStringArrayList("classes_to_restore");
                if (stringArrayList == null) {
                    throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                }
                for (String str : stringArrayList) {
                    try {
                        Class<? extends U> clsAsSubclass = Class.forName(str, false, d6c.class.getClassLoader()).asSubclass(xkc.class);
                        try {
                            Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            try {
                                if (!(zkcVar instanceof cbf)) {
                                    throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner".toString());
                                }
                                bbf bbfVarV = ((cbf) zkcVar).v();
                                mm mmVarY = zkcVar.y();
                                bbfVarV.getClass();
                                LinkedHashMap linkedHashMap = bbfVarV.a;
                                Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                while (it.hasNext()) {
                                    uaf uafVar = (uaf) linkedHashMap.get((String) it.next());
                                    pc7 pc7VarR = zkcVar.R();
                                    ukc ukcVar = (ukc) uafVar.c("androidx.lifecycle.savedstate.vm.tag");
                                    if (ukcVar != null && !ukcVar.c) {
                                        ukcVar.a(mmVarY, pc7VarR);
                                        a06.K(mmVarY, pc7VarR);
                                    }
                                }
                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                    mmVarY.g();
                                }
                            } catch (Exception e) {
                                throw new RuntimeException(rf0.h("Failed to instantiate ", str), e);
                            }
                        } catch (NoSuchMethodException e2) {
                            throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                        }
                    } catch (ClassNotFoundException e3) {
                        throw new RuntimeException(wn6.i("Class ", str, " wasn't found"), e3);
                    }
                }
                return;
            case 1:
                e83 e83Var = (e83) obj;
                if (e83Var.X == null) {
                    a83 a83Var = (a83) e83Var.getLastNonConfigurationInstance();
                    if (a83Var != null) {
                        e83Var.X = a83Var.b;
                    }
                    if (e83Var.X == null) {
                        e83Var.X = new bbf();
                    }
                }
                e83Var.a.f(this);
                return;
            case 2:
                new HashMap();
                s66[] s66VarArr = (s66[]) obj;
                if (s66VarArr.length > 0) {
                    s66 s66Var = s66VarArr[0];
                    throw null;
                }
                if (s66VarArr.length <= 0) {
                    return;
                }
                s66 s66Var2 = s66VarArr[0];
                throw null;
            case 3:
                if (nb7Var == nb7.ON_DESTROY) {
                    b75 b75Var = (b75) obj;
                    b75Var.a = null;
                    LinkedList linkedList = b75Var.b;
                    Iterator it2 = linkedList.iterator();
                    while (it2.hasNext()) {
                        ((a75) it2.next()).b.invoke();
                    }
                    linkedList.clear();
                    return;
                }
                return;
            case 4:
                if (nb7Var != nb7.ON_STOP || (view = ((a) obj).Y0) == null) {
                    return;
                }
                view.cancelPendingInputEvents();
                return;
            case 5:
                ((mu7) obj).b(false);
                return;
            case 6:
                udd.q("ez2", "onStateChanged: new event = " + nb7Var);
                if (nb7Var != nb7.ON_RESUME) {
                    return;
                }
                ez2 ez2Var = (ez2) obj;
                g37 g37Var = (g37) ez2Var.X;
                if (g37Var != null) {
                    g37Var.cancel(null);
                }
                int i = ((bv6) ((nfc) ez2Var.c).b).D0.get();
                udd.q("ez2", "onStateChanged: prevAllMediaCount = " + i);
                ez2Var.X = xs7.E((ou3) ez2Var.a, (ku3) ez2Var.b, null, new bt7(ez2Var, i, null), 2);
                return;
            default:
                if (nb7Var != nb7.ON_CREATE) {
                    throw new IllegalStateException(("Next event must be ON_CREATE, it was " + nb7Var).toString());
                }
                nc7Var.R().f(this);
                ((wkc) obj).b();
                return;
        }
    }
}

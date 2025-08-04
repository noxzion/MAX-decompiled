package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public final class sb7 implements jc7 {
    public final uwb a;
    public final nc7 b;

    public sb7(nc7 nc7Var, uwb uwbVar) {
        this.b = nc7Var;
        this.a = uwbVar;
    }

    @lx9(nb7.ON_DESTROY)
    public void onDestroy(nc7 nc7Var) {
        uwb uwbVar = this.a;
        synchronized (uwbVar.b) {
            try {
                sb7 sb7VarK = uwbVar.k(nc7Var);
                if (sb7VarK == null) {
                    return;
                }
                uwbVar.o(nc7Var);
                Iterator it = ((Set) ((HashMap) uwbVar.d).get(sb7VarK)).iterator();
                while (it.hasNext()) {
                    ((HashMap) uwbVar.c).remove((v90) it.next());
                }
                ((HashMap) uwbVar.d).remove(sb7VarK);
                sb7VarK.b.R().f(sb7VarK);
            } finally {
            }
        }
    }

    @lx9(nb7.ON_START)
    public void onStart(nc7 nc7Var) {
        this.a.n(nc7Var);
    }

    @lx9(nb7.ON_STOP)
    public void onStop(nc7 nc7Var) {
        this.a.o(nc7Var);
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes.dex */
public final class tx4 implements ex4, ns9 {
    public final LinkedHashMap a = new LinkedHashMap();
    public gs0 b = gs0.b;
    public final ArrayList c = new ArrayList();
    public final /* synthetic */ xx4 o;

    public tx4(xx4 xx4Var) {
        this.o = xx4Var;
    }

    public final void a(boolean z) {
        gs0 gs0Var = gs0.b;
        gs0 gs0Var2 = z ? gs0.a : gs0Var;
        if (this.b == gs0Var2) {
            return;
        }
        this.b = gs0Var2;
        if (gs0Var2 == gs0Var) {
            ArrayList arrayList = this.c;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((ch7) it.next()).cancel(true);
            }
            arrayList.clear();
        }
        for (Map.Entry entry : this.a.entrySet()) {
            try {
                ((Executor) entry.getValue()).execute(new ii4(entry, 10, gs0Var2));
            } catch (RejectedExecutionException unused) {
                String str = this.o.a;
            }
        }
    }

    @Override // defpackage.ns9
    public final void g(Executor executor, ls9 ls9Var) {
        this.o.h.execute(new px4(this, ls9Var, executor, 0));
    }

    @Override // defpackage.ns9
    public final ch7 m() {
        return hwf.f(new qx4(this, 0));
    }

    @Override // defpackage.ns9
    public final void r(ls9 ls9Var) {
        this.o.h.execute(new ii4(this, 12, ls9Var));
    }
}

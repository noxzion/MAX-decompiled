package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class gh5 implements qd0 {
    public static final AtomicReference a = new AtomicReference();

    @Override // defpackage.qd0
    public final void a(boolean z) {
        synchronized (ih5.j) {
            try {
                Iterator it = new ArrayList(ih5.k.values()).iterator();
                while (it.hasNext()) {
                    ih5 ih5Var = (ih5) it.next();
                    if (ih5Var.e.get()) {
                        Iterator it2 = ih5Var.i.iterator();
                        while (it2.hasNext()) {
                            ih5 ih5Var2 = ((fh5) it2.next()).a;
                            if (z) {
                                ih5Var2.getClass();
                            } else {
                                ((z74) ih5Var2.h.get()).b();
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

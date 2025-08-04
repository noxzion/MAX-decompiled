package defpackage;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class k05 implements c1e, cjb {
    public final HashMap a;
    public ArrayDeque b;
    public final Executor c;

    public k05() {
        xte xteVar = xte.a;
        this.a = new HashMap();
        this.b = new ArrayDeque();
        this.c = xteVar;
    }

    public final void a(hs1 hs1Var) {
        Executor executor = this.c;
        synchronized (this) {
            try {
                executor.getClass();
                if (!this.a.containsKey(ez3.class)) {
                    this.a.put(ez3.class, new ConcurrentHashMap());
                }
                ((ConcurrentHashMap) this.a.get(ez3.class)).put(hs1Var, executor);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

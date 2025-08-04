package defpackage;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class tne {
    public static final ConcurrentHashMap i = new ConcurrentHashMap();
    public final zne a;
    public final lu7 b;
    public final x3a c;
    public final v2b d;
    public final duf e;
    public volatile boolean f;
    public final t97 g;
    public final AtomicInteger h;

    public tne(zne zneVar) {
        Object objPutIfAbsent;
        lu7 lu7Var = new lu7();
        this.a = zneVar;
        this.b = lu7Var;
        this.c = new x3a(17);
        v2b v2bVar = zneVar.k;
        this.d = v2bVar;
        this.e = new duf(zneVar, v2bVar);
        this.g = ez3.O(2, new ke(10, this));
        ConcurrentHashMap concurrentHashMap = i;
        String str = zneVar.a;
        Object atomicInteger = concurrentHashMap.get(str);
        if (atomicInteger == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(str, (atomicInteger = new AtomicInteger()))) != null) {
            atomicInteger = objPutIfAbsent;
        }
        this.h = (AtomicInteger) atomicInteger;
    }

    public final void a(String str, Throwable th) {
        if (!this.f && ((Boolean) this.g.getValue()).booleanValue()) {
            v2b v2bVar = this.d;
            v2bVar.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis >= v2bVar.l().getLong("system.shutdown.until.ts", Long.MIN_VALUE) && jCurrentTimeMillis >= v2bVar.l().getLong("system.CRASH_REPORT.shutdown.until.ts", Long.MIN_VALUE)) {
                int iIncrementAndGet = this.h.incrementAndGet();
                if (iIncrementAndGet <= 8) {
                    ((Executor) this.a.j.a).execute(new wc3(this, th, str));
                } else if (iIncrementAndGet - 8 == 1) {
                    ((Executor) this.a.j.a).execute(new pfe(2, this));
                }
            }
        }
    }
}

package defpackage;

import android.view.View;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes.dex */
public final class f5f {
    public final ReentrantLock a = new ReentrantLock();
    public final LinkedHashMap b = new LinkedHashMap();
    public final hcd c;
    public final ck5 d;

    public f5f(t97 t97Var) {
        hcd hcdVarA = icd.a(1, 1, 2);
        this.c = hcdVarA;
        this.d = new ck5(new u09(new v11(hcdVarA, new e5f(((ep1) ((so1) t97Var.getValue())).I, 0), new ah1(3, null, 5), 4), 29), new b5f(2, null), 5);
    }

    public final void a(View view, t8f t8fVar) {
        ReentrantLock reentrantLock = this.a;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.b;
        try {
            ti4 ti4Var = null;
            if (view.isAttachedToWindow() && t8fVar != null && t8fVar.a && view.getMeasuredWidth() != 0 && view.getMeasuredHeight() != 0) {
                ti4Var = new ti4(t8fVar.b, view.getMeasuredWidth(), view.getMeasuredHeight());
            }
            if (ti4Var == null) {
                boolean zC = c(view);
                udd.q("CallVideoDisplayLayoutUpdater", hashCode() + " display layout " + view.hashCode() + " is empty, skip. old value from cache was removed = " + zC + ". total = " + linkedHashMap.size());
                return;
            }
            boolean zF = hhd.f(linkedHashMap.get(view), ti4Var);
            hcd hcdVar = this.c;
            if (zF) {
                udd.q("CallVideoDisplayLayoutUpdater", hashCode() + " display layout " + view.hashCode() + ", already added with params = " + ti4Var + ", simple update. total = " + linkedHashMap.size());
                hcdVar.g(linkedHashMap);
                return;
            }
            ht7 ht7Var = new ht7();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                if (!hhd.f(entry.getKey(), view)) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            ht7Var.putAll(linkedHashMap2);
            ht7Var.put(view, ti4Var);
            ht7 ht7VarB = ht7Var.b();
            linkedHashMap.clear();
            linkedHashMap.putAll(ht7VarB);
            udd.q("CallVideoDisplayLayoutUpdater", hashCode() + " add display layout " + view.hashCode() + ", params = " + ti4Var + ", total = " + linkedHashMap.size());
            hcdVar.g(ht7VarB);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void b() {
        udd.q("CallVideoDisplayLayoutUpdater", hashCode() + " clear cached states");
        this.b.clear();
        this.c.g(iw4.a);
    }

    public final boolean c(View view) {
        ReentrantLock reentrantLock = this.a;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.b;
        try {
            if (!linkedHashMap.containsKey(view)) {
                reentrantLock.unlock();
                return false;
            }
            ht7 ht7Var = new ht7();
            ht7Var.clear();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            Object value = null;
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                if (hhd.f(entry.getKey(), view)) {
                    value = entry.getValue();
                }
                if (true ^ hhd.f(entry.getKey(), view)) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            ht7Var.putAll(linkedHashMap2);
            ht7 ht7VarB = ht7Var.b();
            linkedHashMap.clear();
            linkedHashMap.putAll(ht7VarB);
            this.c.g(ht7VarB);
            udd.q("CallVideoDisplayLayoutUpdater", hashCode() + " remove display layout participantId=" + value + " for " + view.hashCode() + ", total = " + linkedHashMap.size());
            reentrantLock.unlock();
            return true;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}

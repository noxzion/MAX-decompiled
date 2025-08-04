package defpackage;

import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class n1b {
    public final tt0 a;
    public final t97 b;
    public final ConcurrentHashMap c = new ConcurrentHashMap();

    public n1b(tt0 tt0Var, t97 t97Var) {
        this.a = tt0Var;
        this.b = t97Var;
    }

    public final void a() {
        ConcurrentHashMap concurrentHashMap = this.c;
        Iterator it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            o1b o1bVar = (o1b) ((Map.Entry) it.next()).getValue();
            o1bVar.g = null;
            o1bVar.h = null;
            o1bVar.i = null;
            o1bVar.j = null;
            o1bVar.k = null;
            o1bVar.l = null;
            o1bVar.m = null;
            o1bVar.n = null;
            o1bVar.o = false;
            o1bVar.p = false;
            o1bVar.q = false;
        }
        concurrentHashMap.clear();
    }

    public final void b(i22 i22Var, vo8 vo8Var) {
        o1b o1bVarA = ((p1b) this.b.getValue()).a(null, vo8Var);
        this.c.put(Long.valueOf(vo8Var.b), o1bVarA);
        o1bVarA.h(i22Var);
    }

    public final o1b c(vo8 vo8Var) {
        return (o1b) this.c.computeIfAbsent(Long.valueOf(vo8Var.b), new di(14, new ka(this, 26, vo8Var)));
    }

    public final void d() {
        Iterator it = this.c.entrySet().iterator();
        while (it.hasNext()) {
            o1b o1bVar = (o1b) ((Map.Entry) it.next()).getValue();
            o1bVar.g = null;
            o1bVar.h = null;
            o1bVar.i = null;
            o1bVar.j = null;
            o1bVar.k = null;
            o1bVar.l = null;
            o1bVar.m = null;
            o1bVar.n = null;
            o1bVar.o = false;
            o1bVar.p = false;
            o1bVar.q = false;
            i22 i22Var = o1bVar.f;
            if (i22Var != null) {
                o1bVar.h(i22Var);
            }
        }
    }

    public final void e(vo8 vo8Var) {
        String str;
        o1b o1bVarC = c(vo8Var);
        o1bVarC.d();
        if (o1bVarC.m == null) {
            w6a w6aVar = o1bVarC.a;
            long j = o1bVarC.d.o;
            Locale localeU = w6aVar.c.u();
            synchronized (xs7.o) {
                if (xs7.n == null) {
                    xs7.n = new SimpleDateFormat("LLLL yyyy", localeU);
                }
                str = xs7.n.format(Long.valueOf(j));
            }
            o1bVarC.m = str;
        }
    }
}

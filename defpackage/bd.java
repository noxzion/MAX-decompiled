package defpackage;

import android.os.Build;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class bd {
    public final t97 a;
    public final t97 b;
    public final t97 c;

    public bd(t97 t97Var, t97 t97Var2, t97 t97Var3) {
        this.a = t97Var3;
        this.b = t97Var;
        this.c = t97Var2;
    }

    public final in7 a() {
        return (in7) this.b.getValue();
    }

    public final void b(String str, Map map) {
        if (a().c()) {
            return;
        }
        a07 a07Var = new a07();
        a07Var.a = System.currentTimeMillis();
        a07Var.c = "PUSH";
        a07Var.o = str;
        a07Var.c(ju7.W(map));
        j(a07Var.d());
    }

    public final void c(jo7 jo7Var, f03 f03Var, rf4 rf4Var) {
        ym8 ym8Var;
        if (!a().c() && ((fb6) ((tf4) rf4Var).g).a()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            lqc lqcVar = (lqc) f03Var;
            long j = lqcVar.g.getLong("app.last.firebase_push_time", 0L);
            if (j == 0) {
                lqcVar.k("app.last.firebase_push_time", Long.valueOf(jCurrentTimeMillis));
                return;
            }
            if (jCurrentTimeMillis - j < 86400000) {
                return;
            }
            boolean z = false;
            for (j22 j22Var : jo7Var.o) {
                if (j22Var.A0 != 0 && (ym8Var = j22Var.x0) != null) {
                    long j2 = ym8Var.b;
                    if (j2 > j && j2 < jCurrentTimeMillis - (86400000 / 2)) {
                        z = true;
                    }
                }
            }
            if (z) {
                String str = Build.MANUFACTURER;
                if (str == null || str.length() == 0) {
                    str = "UNKNOWN";
                }
                g("FIREBASE_PUSH_SKIPPED", str);
            }
        }
    }

    public final void d(int i, String str) {
        if (a().c()) {
            return;
        }
        Integer numValueOf = Integer.valueOf(i);
        HashMap map = new HashMap();
        map.put("value", numValueOf);
        if (r1g.p("ACTION") || r1g.p(str)) {
            throw new IllegalArgumentException("type or event can't be empty");
        }
        if (map.size() > 10) {
            throw new IllegalArgumentException("params can't be greater than limit = 10");
        }
        j(new ln7(System.currentTimeMillis(), 0L, 0L, "ACTION", str, map));
    }

    public final void e(long j, String str, String str2) {
        if (a().c()) {
            return;
        }
        a07 a07Var = new a07();
        a07Var.c = "ACTION";
        a07Var.o = str;
        a07Var.b(Long.valueOf(j), "duration");
        if (str2 != null) {
            a07Var.b(str2, "value");
        }
        j(a07Var.d());
    }

    public final void f(String str) {
        if (a().c()) {
            return;
        }
        if (r1g.p("ACTION") || r1g.p(str)) {
            throw new IllegalArgumentException("type or event can't be empty");
        }
        j(new ln7(System.currentTimeMillis(), 0L, 0L, "ACTION", str, null));
    }

    public final void g(String str, String str2) {
        if (a().c()) {
            return;
        }
        HashMap map = new HashMap();
        map.put("value", str2);
        if (r1g.p("ACTION") || r1g.p(str)) {
            throw new IllegalArgumentException("type or event can't be empty");
        }
        if (map.size() > 10) {
            throw new IllegalArgumentException("params can't be greater than limit = 10");
        }
        j(new ln7(System.currentTimeMillis(), 0L, 0L, "ACTION", str, map));
    }

    public final void h(String str, HashMap map) {
        if (a().c()) {
            return;
        }
        a07 a07Var = new a07();
        a07Var.c = "ACTION";
        a07Var.o = str;
        a07Var.c(map);
        j(a07Var.d());
    }

    public final void i(long j, String str) {
        if (a().c()) {
            return;
        }
        Long lValueOf = Long.valueOf(j);
        HashMap map = new HashMap();
        map.put("duration", lValueOf);
        if (r1g.p("ACTION") || r1g.p(str)) {
            throw new IllegalArgumentException("type or event can't be empty");
        }
        if (map.size() > 10) {
            throw new IllegalArgumentException("params can't be greater than limit = 10");
        }
        j(new ln7(System.currentTimeMillis(), 0L, 0L, "ACTION", str, map));
    }

    public final boolean j(ln7 ln7Var) {
        if (a().c()) {
            return false;
        }
        long j = ln7Var.b;
        if (j == 0) {
            a07 a07Var = new a07();
            a07Var.a = ln7Var.a;
            a07Var.b = j;
            a07Var.c = ln7Var.c;
            a07Var.o = ln7Var.d;
            a07Var.X = ln7Var.f;
            a07Var.c(ln7Var.e);
            a07Var.b = ((lqc) ((f03) this.a.getValue())).s();
            ln7Var = a07Var.d();
        }
        in7 in7VarA = a();
        if (in7VarA.c()) {
            return true;
        }
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "LogController", "store " + ln7Var, null);
        }
        mw mwVar = in7VarA.Z;
        if (((AtomicBoolean) mwVar.k).get()) {
            hcd hcdVar = (hcd) mwVar.j;
            if (((Number) ((e1e) hcdVar.i()).getValue()).intValue() != 0) {
                hcdVar.g(ln7Var);
                return true;
            }
        }
        ((CopyOnWriteArrayList) mwVar.m).add(ln7Var);
        return true;
    }

    public final Object k(ln7 ln7Var, Continuation continuation) {
        Object objF;
        boolean zC = a().c();
        jue jueVar = jue.a;
        return (!zC && j(ln7Var) && (objF = a().f(true, continuation)) == pu3.a) ? objF : jueVar;
    }

    public final void l(long j, String str) {
        if (a().c() || str.length() == 0) {
            return;
        }
        Long lValueOf = Long.valueOf(j);
        HashMap map = new HashMap();
        map.put("duration", lValueOf);
        if (r1g.p("SCREEN") || r1g.p(str)) {
            throw new IllegalArgumentException("type or event can't be empty");
        }
        if (map.size() > 10) {
            throw new IllegalArgumentException("params can't be greater than limit = 10");
        }
        j(new ln7(System.currentTimeMillis(), 0L, 0L, "SCREEN", str, map));
    }
}

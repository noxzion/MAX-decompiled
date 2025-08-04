package defpackage;

import java.util.Map;

/* loaded from: classes2.dex */
public final class nr9 {
    public static final /* synthetic */ k77[] c = {new khb(nr9.class, "exceptionHandler", "getExceptionHandler()Lru/ok/tamtam/ExceptionHandler;", 0), wn6.e(m7c.a, nr9.class, "analytics", "getAnalytics()Lru/ok/tamtam/stats/Analytics;", 0)};
    public static final String d = nr9.class.getName();
    public final nj4 a;
    public final nj4 b;

    public nr9(nj4 nj4Var, nj4 nj4Var2) {
        this.a = nj4Var2;
        this.b = nj4Var;
    }

    public static void a(Map map, oa5 oa5Var) {
        map.put("trid", Long.valueOf(oa5Var.a));
        String str = oa5Var.h;
        if (str != null) {
            map.put("eKey", str);
        }
        Long l = oa5Var.g;
        if (l != null) {
            map.put("ttime", l);
            map.put("dtime", Long.valueOf(oa5Var.j - l.longValue()));
            map.put("fcmdtime", Long.valueOf(oa5Var.i - l.longValue()));
        }
        Long l2 = oa5Var.e;
        if (l2 != null) {
            map.put("suid", l2);
        }
    }

    public final bd b() {
        k77 k77Var = c[1];
        return (bd) this.b.get();
    }

    public final g15 c() {
        k77 k77Var = c[0];
        return (g15) this.a.get();
    }
}

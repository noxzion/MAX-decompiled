package defpackage;

import java.util.LinkedHashMap;

/* loaded from: classes2.dex */
public final class iq1 {
    public final t97 a;
    public final t97 b;
    public final t97 c;

    public iq1(t97 t97Var, t97 t97Var2, t97 t97Var3) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    public static void c(iq1 iq1Var, String str, String str2, String str3, Integer num, String str4, String str5, boolean z, int i) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            num = null;
        }
        if ((i & 16) != 0) {
            str4 = null;
        }
        if ((i & 32) != 0) {
            str5 = null;
        }
        ?? r10 = z;
        if ((i & 64) != 0) {
            r10 = 0;
        }
        bd bdVar = (bd) iq1Var.b.getValue();
        ht7 ht7Var = new ht7();
        Integer numD = ((xg9) iq1Var.c.getValue()).d();
        if (numD != null) {
            ht7Var.put("screen", Integer.valueOf(numD.intValue()));
        }
        if (str2 != null) {
            ht7Var.put("call_id", str2);
        }
        if (str3 != null) {
            ht7Var.put("event_label_str", str3);
        }
        if (num != null) {
            ht7Var.put("event_label_int", Integer.valueOf(num.intValue()));
        }
        if (str4 != null) {
            ht7Var.put("custom_feedback", str4);
        }
        if (str5 != null) {
            ht7Var.put("error_type", str5);
        }
        ht7Var.put("is_group", Integer.valueOf((int) r10));
        ht7 ht7VarB = ht7Var.b();
        a07 a07Var = new a07();
        a07Var.c = "CALL";
        t97 t97Var = iq1Var.a;
        a07Var.b = ((lqc) ((f03) t97Var.getValue())).s();
        a07Var.X = ((i03) ((f03) t97Var.getValue())).D();
        a07Var.o = str;
        a07Var.a = System.currentTimeMillis();
        a07Var.c(ht7VarB);
        bdVar.j(a07Var.d());
    }

    public final void a(long j, LinkedHashMap linkedHashMap) {
        ht7 ht7Var = new ht7();
        Integer numD = ((xg9) this.c.getValue()).d();
        if (numD != null) {
            ht7Var.put("screen", Integer.valueOf(numD.intValue()));
        }
        ht7Var.put("user_id2", Long.valueOf(j));
        ht7Var.putAll(linkedHashMap);
        b("ADMIN_CALL_SETTINGS_TO_USER", ht7Var.b());
    }

    public final void b(String str, ht7 ht7Var) {
        bd bdVar = (bd) this.b.getValue();
        a07 a07Var = new a07();
        a07Var.c = "CALL";
        t97 t97Var = this.a;
        a07Var.b = ((lqc) ((f03) t97Var.getValue())).s();
        a07Var.X = ((i03) ((f03) t97Var.getValue())).D();
        a07Var.o = str;
        a07Var.a = System.currentTimeMillis();
        a07Var.c(ht7Var);
        bdVar.j(a07Var.d());
    }

    public final void d(int i, int i2) {
        String str;
        int i3 = 1;
        if (i2 != 1) {
            i3 = 2;
            if (i2 != 2) {
                throw null;
            }
        }
        Integer numValueOf = Integer.valueOf(i3);
        if (i == 1) {
            str = "COPY_LINK";
        } else if (i == 2) {
            str = "INSIDE_SHARE";
        } else {
            if (i != 3) {
                throw null;
            }
            str = "OUTSIDE_SHARE";
        }
        c(this, "SHARE_CALL_LINK", null, str, numValueOf, null, null, true, 50);
    }

    public final void e(hq1 hq1Var, boolean z) {
        c(this, "START_CALL", null, hq1Var.a(), Integer.valueOf(z ? 2 : 1), null, null, hq1Var instanceof fq1, 50);
    }
}

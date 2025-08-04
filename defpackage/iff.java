package defpackage;

/* loaded from: classes2.dex */
public final class iff {
    public final t97 a;
    public final t97 b;

    public iff(t97 t97Var, t97 t97Var2) {
        this.a = t97Var;
        this.b = t97Var2;
    }

    public final void a(int i, long j, String str, bff bffVar, u12 u12Var, String str2) {
        String str3;
        bd bdVar = (bd) this.a.getValue();
        ht7 ht7Var = new ht7();
        t97 t97Var = this.b;
        ht7Var.put("sessionId", Long.valueOf(((i03) ((f03) t97Var.getValue())).D()));
        ht7Var.put("botId", Long.valueOf(j));
        ht7Var.put("webAppName", str);
        ht7Var.put("entryPoint", Integer.valueOf(bffVar.b));
        ht7Var.put("sourceType", Integer.valueOf(u12Var.a));
        Long lA = u12Var.a();
        if (lA != null) {
            ht7Var.put("sourceId", Long.valueOf(lA.longValue()));
        }
        if (str2 != null) {
            ht7Var.put("label", str2);
        }
        ht7 ht7VarB = ht7Var.b();
        a07 a07Var = new a07();
        a07Var.c = "WEBAPP_ACTION";
        a07Var.b = ((lqc) ((f03) t97Var.getValue())).s();
        if (i == 1) {
            str3 = "OPEN";
        } else if (i == 2) {
            str3 = "CLOSE";
        } else {
            if (i != 3) {
                throw null;
            }
            str3 = "REFRESH";
        }
        a07Var.o = str3;
        a07Var.a = System.currentTimeMillis();
        a07Var.c(ht7VarB);
        bdVar.j(a07Var.d());
    }
}

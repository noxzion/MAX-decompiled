package defpackage;

/* loaded from: classes2.dex */
public final class tif {
    public final t97 a;
    public final t97 b;

    public tif(t97 t97Var, t97 t97Var2) {
        this.a = t97Var;
        this.b = t97Var2;
    }

    public static void a(tif tifVar, String str, long j, String str2, boolean z, int i, Integer num, Integer num2, int i2) {
        if ((i2 & 16) != 0) {
            i = 0;
        }
        if ((i2 & 32) != 0) {
            num = null;
        }
        if ((i2 & 64) != 0) {
            num2 = null;
        }
        bd bdVar = (bd) tifVar.a.getValue();
        ht7 ht7Var = new ht7();
        t97 t97Var = tifVar.b;
        ht7Var.put("sessionId", Long.valueOf(((i03) ((f03) t97Var.getValue())).D()));
        ht7Var.put("botId", Long.valueOf(j));
        ht7Var.put("webAppName", str2);
        ht7Var.put("success", Integer.valueOf(z ? 1 : 0));
        ht7Var.put("type", Integer.valueOf(i));
        if (num != null) {
            ht7Var.put("method", num);
        }
        if (num2 != null) {
            ht7Var.put("code", num2);
        }
        ht7 ht7VarB = ht7Var.b();
        a07 a07Var = new a07();
        a07Var.c = "WEBAPP_BRIDGE";
        a07Var.b = ((lqc) ((f03) t97Var.getValue())).s();
        a07Var.a = System.currentTimeMillis();
        a07Var.o = str;
        a07Var.c(ht7VarB);
        bdVar.j(a07Var.d());
    }
}

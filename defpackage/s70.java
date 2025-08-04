package defpackage;

/* loaded from: classes.dex */
public final class s70 implements is9 {
    public static final s70 a = new s70();
    public static final cc5 b = cc5.a("requestTimeMs");
    public static final cc5 c = cc5.a("requestUptimeMs");
    public static final cc5 d = cc5.a("clientInfo");
    public static final cc5 e = cc5.a("logSource");
    public static final cc5 f = cc5.a("logSourceName");
    public static final cc5 g = cc5.a("logEvent");
    public static final cc5 h = cc5.a("qosTier");

    @Override // defpackage.gx4
    public final void a(Object obj, Object obj2) {
        js9 js9Var = (js9) obj2;
        x90 x90Var = (x90) ((vn7) obj);
        js9Var.e(b, x90Var.a);
        js9Var.e(c, x90Var.b);
        js9Var.a(d, x90Var.c);
        js9Var.a(e, x90Var.d);
        js9Var.a(f, x90Var.e);
        js9Var.a(g, x90Var.f);
        js9Var.a(h, x90Var.g);
    }
}

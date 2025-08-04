package defpackage;

/* loaded from: classes.dex */
public final class r70 implements is9 {
    public static final r70 a = new r70();
    public static final cc5 b = cc5.a("eventTimeMs");
    public static final cc5 c = cc5.a("eventCode");
    public static final cc5 d = cc5.a("eventUptimeMs");
    public static final cc5 e = cc5.a("sourceExtension");
    public static final cc5 f = cc5.a("sourceExtensionJsonProto3");
    public static final cc5 g = cc5.a("timezoneOffsetSeconds");
    public static final cc5 h = cc5.a("networkConnectionInfo");

    @Override // defpackage.gx4
    public final void a(Object obj, Object obj2) {
        js9 js9Var = (js9) obj2;
        w90 w90Var = (w90) ((pn7) obj);
        js9Var.e(b, w90Var.a);
        js9Var.a(c, w90Var.b);
        js9Var.e(d, w90Var.c);
        js9Var.a(e, w90Var.d);
        js9Var.a(f, w90Var.e);
        js9Var.e(g, w90Var.f);
        js9Var.a(h, w90Var.g);
    }
}

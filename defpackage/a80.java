package defpackage;

import org.apache.commons.logging.LogFactory;

/* loaded from: classes.dex */
public final class a80 implements is9 {
    public static final a80 a = new a80();
    public static final cc5 b = new cc5("projectNumber", hr1.p(hr1.n(shb.class, new mx(1))));
    public static final cc5 c = new cc5("messageId", hr1.p(hr1.n(shb.class, new mx(2))));
    public static final cc5 d = new cc5("instanceId", hr1.p(hr1.n(shb.class, new mx(3))));
    public static final cc5 e = new cc5("messageType", hr1.p(hr1.n(shb.class, new mx(4))));
    public static final cc5 f = new cc5("sdkPlatform", hr1.p(hr1.n(shb.class, new mx(5))));
    public static final cc5 g = new cc5("packageName", hr1.p(hr1.n(shb.class, new mx(6))));
    public static final cc5 h = new cc5("collapseKey", hr1.p(hr1.n(shb.class, new mx(7))));
    public static final cc5 i = new cc5(LogFactory.PRIORITY_KEY, hr1.p(hr1.n(shb.class, new mx(8))));
    public static final cc5 j = new cc5("ttl", hr1.p(hr1.n(shb.class, new mx(9))));
    public static final cc5 k = new cc5("topic", hr1.p(hr1.n(shb.class, new mx(10))));
    public static final cc5 l = new cc5("bulkId", hr1.p(hr1.n(shb.class, new mx(11))));
    public static final cc5 m = new cc5("event", hr1.p(hr1.n(shb.class, new mx(12))));
    public static final cc5 n = new cc5("analyticsLabel", hr1.p(hr1.n(shb.class, new mx(13))));
    public static final cc5 o = new cc5("campaignId", hr1.p(hr1.n(shb.class, new mx(14))));
    public static final cc5 p = new cc5("composerLabel", hr1.p(hr1.n(shb.class, new mx(15))));

    @Override // defpackage.gx4
    public final void a(Object obj, Object obj2) {
        t29 t29Var = (t29) obj;
        js9 js9Var = (js9) obj2;
        js9Var.e(b, t29Var.a);
        js9Var.a(c, t29Var.b);
        js9Var.a(d, t29Var.c);
        js9Var.a(e, t29Var.d);
        js9Var.a(f, t29Var.e);
        js9Var.a(g, t29Var.f);
        js9Var.a(h, t29Var.g);
        js9Var.d(i, 0);
        js9Var.d(j, t29Var.h);
        js9Var.a(k, t29Var.i);
        js9Var.e(l, 0L);
        js9Var.a(m, t29Var.j);
        js9Var.a(n, t29Var.k);
        js9Var.e(o, 0L);
        js9Var.a(p, t29Var.l);
    }
}

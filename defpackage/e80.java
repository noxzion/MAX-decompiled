package defpackage;

/* loaded from: classes.dex */
public final class e80 implements is9 {
    public static final e80 a = new e80();
    public static final cc5 b = new cc5("currentCacheSizeBytes", hr1.p(hr1.n(shb.class, new mx(1))));
    public static final cc5 c = new cc5("maxCacheSizeBytes", hr1.p(hr1.n(shb.class, new mx(2))));

    @Override // defpackage.gx4
    public final void a(Object obj, Object obj2) {
        bzd bzdVar = (bzd) obj;
        js9 js9Var = (js9) obj2;
        js9Var.e(b, bzdVar.a);
        js9Var.e(c, bzdVar.b);
    }
}

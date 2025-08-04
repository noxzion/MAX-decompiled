package defpackage;

/* loaded from: classes.dex */
public final class vo0 implements l77 {
    public static final vo0 a = new vo0();
    public static final s3b b = new s3b("kotlin.Boolean", q3b.f);

    @Override // defpackage.l77
    public final Object a(b9 b9Var) {
        return Boolean.valueOf(b9Var.n());
    }

    @Override // defpackage.l77
    public final void b(ur3 ur3Var, Object obj) {
        ur3Var.d(((Boolean) obj).booleanValue());
    }

    @Override // defpackage.l77
    public final syc d() {
        return b;
    }
}
